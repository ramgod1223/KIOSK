package com.kiosk.order;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.kiosk.cart.CartService;
import com.kiosk.cart.CartVo;

@Controller
@RequestMapping("/order")
public class OrderController {
	
	@Autowired OrderService orderService;
	
	@Autowired CartService cartService;
	
	@PostMapping("/register") 
	/*사용자의 주문 내역을 저장하여 관리자가 볼 수 있게하는 함수*/
	public String orderRegister(HttpSession session, 
								RedirectAttributes redirectAttributes) {
		
		System.out.println("[OrderController] orderRegister()");
		
		String nextPage = "redirect:/order/complete";
		
		List<CartVo> cartList =(List<CartVo>) session.getAttribute("cartList");
		
		if (cartList == null || cartList.isEmpty()) {
			redirectAttributes.addFlashAttribute("msg", "cart_empty");
			return "redirect:/menu/list";
		}
		
		int totalPrice = cartService.calculateTotalPrice(cartList);
		
		int orderNo = orderService.orderRegister(cartList, totalPrice);
			
		
		
		/*
		 for(CartVo item : cartList) {
			int detailNo = orderService.orderDetailRegister(item, orderNo);
			if(item.getSelectedOptions().size()!=0) {
				for(int i=0; i<item.getSelectedOptions().size(); i++) {
					orderService.orderOptionRegister(item.getSelectedOptions().get(i), detailNo);
				}
			}
		}*/
		
		// 주문 성공 후 장바구니 초기화
		session.removeAttribute("cartList");
		redirectAttributes.addFlashAttribute("orderNo", orderNo);
		
		return nextPage;
		
	}
	
	@GetMapping("/complete")
	public String orderComplete(HttpSession session, Model model,
			@ModelAttribute("orderNo") Integer orderNo) {
		
		System.out.println("[OrderController] orderComplete()");
		
		String nextPage = "order/complete";
		
		if (orderNo == null) {
	        return "redirect:/menu/list";
	    }

	    List<OrderReceiptVo> receiptList =
	            orderService.selectOrderList(orderNo);

	    model.addAttribute("receiptList", receiptList);
		
		
		return nextPage;
	}

}
