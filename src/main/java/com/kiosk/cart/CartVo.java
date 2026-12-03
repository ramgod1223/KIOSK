package com.kiosk.cart;

import java.util.List;

import com.kiosk.option.MenuOptionValueVo;

public class CartVo {
	
	private int menuNo;
    private String menuName;
    private int menuPrice;
    private int quantity;
    private int optionValueNo;
    private List<MenuOptionValueVo> selectedOptions;
    
	public int getMenuNo() {
		return menuNo;
	}
	public void setMenuNo(int menuNo) {
		this.menuNo = menuNo;
	}
	public String getMenuName() {
		return menuName;
	}
	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}
	public int getMenuPrice() {
		return menuPrice;
	}
	public void setMenuPrice(int menuPrice) {
		this.menuPrice = menuPrice;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getOptionValueNo() {
		return optionValueNo;
	}
	public void setOptionValueNo(int optionValueNo) {
		this.optionValueNo = optionValueNo;
	}
	public List<MenuOptionValueVo> getSelectedOptions() {
		return selectedOptions;
	}
	public void setSelectedOptions(List<MenuOptionValueVo> selectedOptions) {
		this.selectedOptions = selectedOptions;
	}
    
    

}
