package com.kiosk.order;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kiosk.cart.CartVo;
import com.kiosk.option.MenuOptionValueVo;

@Service
public class OrderService {
	
	@Autowired OrderDao orderDao;
	
	@Transactional
	public int orderRegister(List<CartVo> cartList, int totalPrice) {
		
		System.out.println("[OrderController] orderRegister()");

	    int orderNo = orderDao.orderRegister(totalPrice);

	    for (CartVo item : cartList) {

	        int detailNo =
	            orderDao.orderDetailRegister(item, orderNo);
	        
	        
	        for (MenuOptionValueVo option : item.getSelectedOptions()) {

	            orderDao.orderOptionRegister(option, detailNo);
	        }
	    }

	    return orderNo;
	}

	public List<OrderReceiptVo> selectOrderList(int orderNo) {
		
		System.out.println("[OrderController] selectOrderList()");
		
		return orderDao.selectOrderList(orderNo);
	}

	

}
