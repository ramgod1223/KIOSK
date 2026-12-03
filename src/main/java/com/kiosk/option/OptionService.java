package com.kiosk.option;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OptionService {
	
	@Autowired
	OptionDao optionDao;

	public List<OptionValueVo> selectOptions() {
		return optionDao.selectOptions();
	}

	public int menuOptionRegisterConfirm(List<MenuOptionValueVo> menuOptionValueVos) {
		
		
		return optionDao.menuOptionRegisterConfirm(menuOptionValueVos);
		
	}

}
