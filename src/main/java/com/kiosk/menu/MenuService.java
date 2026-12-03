package com.kiosk.menu;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kiosk.option.MenuOptionValueVo;
import com.kiosk.option.OptionDao;

@Service
public class MenuService {
	
	/*메뉴 등록*/
	public static final int MENU_ALREADY_EXIST = 0;
	public static final int MENU_REGISTER_SUCCESS = 1;
	public static final int MENU_REGISTER_FAIL = -1;
	
	/*메뉴 수정*/
	public static final int MENU_UPDATE_EXIST = 0;
	public static final int MENU_UPDATE_SUCCESS = 1;
	public static final int MENU_UPDATE_FAIL = -1;
	
	@Autowired
	MenuDao menuDao;
	
	@Autowired
	OptionDao optionDao;
	
	public List<MenuVo> selectMenus(int pageSize, int offset){
		
		System.out.println("[MenuService] selectMenus()");
		
		return menuDao.selectMenus(pageSize, offset);
	}
	
	public List<MenuVo> selectMenusByCategory(Integer menuCategoryNo, int pageSize, int offset) {
		
		System.out.println("[MenuService] selectMenusByCategory()");
		
		return menuDao.selectMenusByCategory(menuCategoryNo, pageSize, offset);
	}
	
	
	public List<MenuVo> selectMenuCategories() {
		
		System.out.println("[MenuService] selectMenuCategories()");
		
		return menuDao.selectMenuCategories();
	}

	
	@Transactional
	public int menuRegisterConfirm(
	        MenuVo menuVo,
	        List<MenuOptionValueVo> menuOptionValueVos) {

	    System.out.println("[MenuService] menuRegisterConfirm()");
	    
	    
	    //메뉴 중복 확인
	    int menuCount = menuDao.selectMenuCountByName(menuVo.getMenuName());

	    if (menuCount > 0) {
	        return MENU_ALREADY_EXIST;
	    }

	    //메뉴 INSERT
	    int menuNo = menuDao.menuRegisterConfirm(menuVo);

	    if (menuNo <= 0) {
	        return MENU_REGISTER_FAIL;
	    }

	    //옵션들에 menuNo 설정
	    for (MenuOptionValueVo menuOptionValueVo : menuOptionValueVos) {
	        menuOptionValueVo.setMenuNo(menuNo);
	    }

	    
	    //옵션 INSERT
	    optionDao.menuOptionRegisterConfirm(menuOptionValueVos);

	    return menuNo;
	}

	public MenuVo menuUpdate(int menuNo) {
		
		System.out.println("[MenuService] menuUpdate()");
		
		MenuVo menuUpdateCount = menuDao.menuUpdate(menuNo);
		return menuUpdateCount;
	}

	public int menuUpdateConfirm(MenuVo menuVo) {
		System.out.println("[MenuService] menuUpdateConfirm()");
		
		int menuUpdateCount = menuDao.menuUpdateConfirm(menuVo);
		return menuUpdateCount;
	}

	
	@Transactional
	public int menuDelete(int menuNo) {
		System.out.println("[MenuService] menuDelte()");
		
		 // 1. 해당 메뉴에 연결된 옵션 먼저 삭제
	    menuDao.deleteMenuOptions(menuNo);

	    // 2. 메뉴 삭제
	    int menuDeleteCount = menuDao.menuDelete(menuNo);
		
		return menuDeleteCount;
	}

	public int selectTotalMenuCount() {
		return menuDao.selectTotalMenuCount();
	}

	public int selectTotalMenuCount(Integer menuCategoryNo) {
		return menuDao.selectTotalMenuCount(menuCategoryNo);
	}

	

}
