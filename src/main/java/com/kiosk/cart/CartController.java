package com.kiosk.cart;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.kiosk.option.MenuOptionValueVo;

@Controller
@RequestMapping("/cart")
public class CartController {
	
	@Autowired CartService cartService;
	
	/*장바구니 화면*/
	@GetMapping("/list")
	public String menuList(Model model, HttpSession session) {
		
		System.out.println("[CartController] menuList()");
		
		
		String nextPage = "menu/cartList";
		
		return nextPage;
	}
		
		
	@PostMapping("/add")
	@ResponseBody
	public String cartAdd(
	        int menuNo,
	        @RequestParam(value = "optionValueNo", required = false)
	        List<Integer> optionValueNos, HttpSession session) {
		System.out.println("[CartController] cartAdd()");

	    /*장바구니 담기 모달창에서 선택된 옵션*/
	    List<MenuOptionValueVo> selectedOptions =
	    		cartService.selectedOptions(menuNo, optionValueNos);
	    
	    
	    CartVo cartVo = cartService.cartAdd(menuNo); //해당 메뉴의 메뉴번호, 이름, 가격 조회
	    cartVo.setSelectedOptions(selectedOptions);  //모달창에서 선택된 옵션 저장 
	    

	    /*cartList 가져오기*/
	    List<CartVo> cartList = (List<CartVo>) session.getAttribute("cartList");

	    if (cartList == null) {
	        cartList = new ArrayList<CartVo>();
	    }
	    
	    
	    boolean isDuplicate  = false; //장바구니에 같은 메뉴 혹은 같은 옵션의 상품이 존재하는지

	    
	    /*장바구니 비교*/
		for (CartVo item : cartList) {

			List<MenuOptionValueVo> oldOptions = item.getSelectedOptions();

			List<MenuOptionValueVo> newOptions = cartVo.getSelectedOptions();

			boolean sameOptions = true; // 모달에서 선택된 옵션이 같은지 아닌지 확인하기 위함

			if (item.getMenuNo() == cartVo.getMenuNo()) {

				// 옵션의 개수가 같은지 확인
				if (oldOptions.size() == newOptions.size()) {

					for (int i = 0; i < oldOptions.size(); i++) {
						//각 옵션 번호를 비교하여 동일한 옵션 구성인지 확인
						if (oldOptions.get(i).getOptionValueNo() != newOptions.get(i).getOptionValueNo()) {
							sameOptions = false;
							break;
						}
					}

					//동일한 메뉴와 옵션 구성이면 새 항목을 생성하지 않고 수량 증가
					if (sameOptions) {
						item.setQuantity(item.getQuantity() + 1);
						isDuplicate  = true;
						break;
					}
				}
			}
		}
		
		/*장바구니 비교 완료*/
		if (!isDuplicate ) {
			cartList.add(cartVo);
		}

		session.setAttribute("cartList", cartList);

		return "success";
	}
	
	/*장바구니 수량 증가*/
	/*장바구니 옵션별 상품 구분 및 수량 증감 기능 구현*/
	@PostMapping("/increase")
	@ResponseBody
	public String cartIncrease(int menuNo, HttpSession session,
			@RequestParam(value = "optionValueNo", required = false)
			List<Integer> optionValueNos) {
		
		System.out.println("[CartController] cartIncrease()");

	    List<CartVo> cartList =
	        (List<CartVo>) session.getAttribute("cartList");

	    int quantity = 0;
	    
	    if(cartList == null) {
	    	return "fail,0";
	    }
	    
		for (CartVo item : cartList) {
			boolean sameOptions = true;
			if (item.getMenuNo() == menuNo) {
				if (item.getSelectedOptions().size() == optionValueNos.size()) {
					for (int i = 0; i < item.getSelectedOptions().size(); i++) {
						if (item.getSelectedOptions().get(i).getOptionValueNo() != optionValueNos.get(i)) {
							sameOptions = false;
							break;
						}
						/*장바구니에 담길 떄 선택된 옵션값들을 해당 cartVo객체에 저장*/
						item.getSelectedOptions().get(i).setOptionValueNo(optionValueNos.get(i));

					}
					if (sameOptions) {
						item.setQuantity(item.getQuantity() + 1);
						quantity = item.getQuantity();
						break;
					}
				}

			}
	        
	    }
	    
	    
	    
	    
	    int totalPrice = cartService.calculateTotalPrice(cartList);
	    
	    return quantity + "," + totalPrice;
	    
	    /* 장바구니에 옵션 없이 수량만 증가했었을때
		for (CartVo item : cartList) {
			if (item.getMenuNo() == menuNo) {
				item.setQuantity(item.getQuantity() + 1);
				quantity = item.getQuantity();
				break;
			}
		}   
		*/
	}
	
	/*장바구니 수량 감소*/
	@PostMapping("/decrease")
	@ResponseBody
	public String cartDecrease(int menuNo, HttpSession session,
			@RequestParam(value = "optionValueNo", required = false)
			List<Integer> optionValueNos) {
		
		System.out.println("[CartController] cartDecrease()");

		List<CartVo> cartList =
		        (List<CartVo>) session.getAttribute("cartList");
		
		int quantity = 0;
		
		if(cartList == null) {
	    	return "fail,0";
	    }
		
		for (CartVo item : cartList) {
			boolean sameOptions = true;
			if (item.getMenuNo() == menuNo) {
				if (item.getSelectedOptions().size() == optionValueNos.size()) {
					for (int i = 0; i < item.getSelectedOptions().size(); i++) {
						if (item.getSelectedOptions().get(i).getOptionValueNo() != optionValueNos.get(i)) {
							sameOptions = false;
							break;
						}
						/*장바구니에 담길 떄 선택된 옵션값들을 해당 cartVo객체에 저장*/
						item.getSelectedOptions().get(i).setOptionValueNo(optionValueNos.get(i));

					}
					if (sameOptions) {
					    item.setQuantity(item.getQuantity() - 1);
					    quantity = item.getQuantity();

					    if (quantity <= 0) {
					        cartList.remove(item);
					    }

					    break;
					}
				}

			}
	        
	    }
		
		
		int totalPrice = cartService.calculateTotalPrice(cartList);
		
		return quantity + "," + totalPrice;
			
	}
	
	/*장바구니 목록 삭제*/
	@PostMapping("/delete")
	@ResponseBody
	public String cartDelete(int menuNo, HttpSession session) {
		
		System.out.println("[CartController] cartDelete()");

	    List<CartVo> cartList =
	        (List<CartVo>) session.getAttribute("cartList");
	    
	    if(cartList == null) {
	    	return "fail,0";
	    }

	    for(int i=0; i<cartList.size(); i++) {
	    	if(cartList.get(i).getMenuNo() == menuNo) {
	    		cartList.remove(i);
	    		break;
	    	}
	    }
	    
	    int totalPrice = cartService.calculateTotalPrice(cartList);
	    

	    return "success" + "," + totalPrice;
	}
	
	/*장바구니 초기화*/
	@PostMapping("/clear")
	public String cartClear(HttpSession session) {

	    System.out.println("[CartController] cartClear()");

	    session.removeAttribute("cartList");

	    return "redirect:/cart/list";
	}
	
	/*장바구니 담기 옵션 조회*/;
	@GetMapping("/optionSelect")
	@ResponseBody
	public List<MenuOptionValueVo> optionSelect(int menuNo) {
		
		 System.out.println("[CartController] optionSelect()");
		    System.out.println("menuNo = " + menuNo);

		    List<MenuOptionValueVo> list =
		        cartService.optionSelect(menuNo);

		
	    return cartService.optionSelect(menuNo);
	}
}
