package com.kiosk.cart;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kiosk.menu.MenuDao;
import com.kiosk.option.MenuOptionValueVo;

@Service
public class CartService {

	@Autowired
	MenuDao menuDao;
	
	@Autowired
	CartDao cartDao;
	
	public CartVo cartAdd(int menuNo) {
		
		return menuDao.selectAMenu(menuNo);
		
		
	}

	public int calculateTotalPrice(List<CartVo> cartList) {
		
		System.out.println("[CartService] calculateTotalPrice()");

		int result = 0;

		for (CartVo item : cartList) {
			for (int i = 0; i < item.getSelectedOptions().size(); i++) {
				result += (item.getSelectedOptions().get(i).getExtraPrice() * item.getQuantity());
			}
			result += (item.getQuantity() * item.getMenuPrice());
		}
		return result;
	}

	public List<MenuOptionValueVo> optionSelect(int menuNo) {
		return cartDao.optionSelect(menuNo);
	}

	public List<MenuOptionValueVo> selectedOptions(int menuNo, List<Integer> optionValueNos) {
		return cartDao.selectedOptions(menuNo, optionValueNos);
	}


}
