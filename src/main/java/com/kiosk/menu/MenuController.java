package com.kiosk.menu;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.kiosk.fileUpload.UploadFileService;
import com.kiosk.option.MenuOptionValueVo;
import com.kiosk.option.OptionService;
import com.kiosk.option.OptionValueVo;

@Controller
@RequestMapping("/menu")
public class MenuController {
	
	@Autowired
	MenuService menuService;
	
	@Autowired
	OptionService optionService;
	
	@Autowired 
	UploadFileService uploadFileService;
	
	/*사용자 계정으로 메뉴 목록 조회*/
	@GetMapping("/enterUser")
	public String enterUser(HttpSession session) {

	    session.setAttribute("viewMode", "user");

	    return "redirect:/menu/list";
	}
	
	/*관리자 계정으로 메뉴 목록 조회*/
	@GetMapping("/enterAdmin")
	public String enterAdmin(HttpSession session) {

	    session.setAttribute("viewMode", "admin");

	    return "redirect:/menu/list";
	}
	
	/*메뉴 목록*/
	@GetMapping("/list")
	public String menuList(Model model,
			@RequestParam(value="menuCategoryNo", required=false) Integer menuCategoryNo,
			 @RequestParam(value = "page", defaultValue = "1") int page) {
		
		System.out.println("[MenuController] menuList()");
		
		if (page < 1) {
		    page = 1;
		}
		
		int pageSize = 9;
		int offset = (page-1) * pageSize;
		int totalMenuCount = 0;
		
		List<MenuVo> menuVos = new ArrayList<>();
		List<MenuVo> menuCategoryVos = new ArrayList<>();
		
		if(menuCategoryNo == null) {
		    // 전체 메뉴 조회
			menuVos = menuService.selectMenus(pageSize, offset);
			totalMenuCount = menuService.selectTotalMenuCount();
		} else {
			menuVos = menuService.selectMenusByCategory(menuCategoryNo, pageSize, offset);
			totalMenuCount = menuService.selectTotalMenuCount(menuCategoryNo);
		}
		
		int totalPage = (int) Math.ceil((double) totalMenuCount / pageSize);
		
		
		menuCategoryVos = menuService.selectMenuCategories();
		
		model.addAttribute("menuVos", menuVos);
		model.addAttribute("menuCategoryVos", menuCategoryVos);
		model.addAttribute("totalPage", totalPage);
		model.addAttribute("menuCategoryNo", menuCategoryNo);
		model.addAttribute("currentPage", page);
		
		String nextPage = "menu/list";
		
		return nextPage;
	}
	
	/*메뉴 등록 화면*/
	@GetMapping("/register")
	public String menuRegister(Model model) {
		
		System.out.println("[MenuController] menuRegister()");
		
		List<MenuVo> menuCategoryVos = new ArrayList<>();
		List<OptionValueVo> optionValueVos = new ArrayList<>();
		
		menuCategoryVos = menuService.selectMenuCategories();
		optionValueVos = optionService.selectOptions();
		
		model.addAttribute("menuCategoryVos", menuCategoryVos);
		model.addAttribute("optionValueVos", optionValueVos);
			
		String nextPage = "menu/register";
		
		return nextPage;
	}
	
	
	
	/*메뉴 등록 확인*/
	@PostMapping("/registerConfirm")
	public String menuRegisterConfirm (MenuVo menuVo,
			@RequestParam(value="optionValueNo", required=false) List<Integer> optionValueNos ,
			@RequestParam("menuImageFile") MultipartFile menuImageFile,
	        RedirectAttributes redirectAttributes,
	        HttpServletRequest request) {
		
		System.out.println("[MenuController] menuRegisterConfirm()");
		
		
		/*선택된 사이드 옵션 값*/
		List<MenuOptionValueVo> menuOptionValueVos = new ArrayList<MenuOptionValueVo>();
 		if(optionValueNos != null) {
			for(int optionValueNo : optionValueNos) {
				String paramName = "extraPrice_" + optionValueNo;
				
				String extraPrice = request.getParameter(paramName);
				
				MenuOptionValueVo menuOptionValueVo = new MenuOptionValueVo();
				menuOptionValueVo.setOptionValueNo(optionValueNo);
				menuOptionValueVo.setExtraPrice(Integer.parseInt(extraPrice));
				
				menuOptionValueVos.add(menuOptionValueVo);
			}
		}
		
		
		
		
		 /*
         * 1. 업로드 서비스를 호출한다.
         * 2. 파일이 정상적으로 저장되면 저장된 파일명이 반환된다.
         * 3. 파일을 선택하지 않았거나 저장에 실패하면 null이 반환된다.
         */
        String savedFileName = uploadFileService.upload(menuImageFile);

        //DB에 저장할 이미지 파일명을 MenuVo에 넣는다.
         
        menuVo.setMenuImage(savedFileName);

        
        //메뉴명, 가격, 설명, 카테고리 번호,이미지 파일명을 DB에 저장한다.
         
	    
        int result = menuService.menuRegisterConfirm(menuVo, menuOptionValueVos);

        if (result > 1) {
            redirectAttributes.addFlashAttribute("msg", "register_success");
            return "redirect:/menu/list";

        } else if (result == 0) {
            redirectAttributes.addFlashAttribute("msg", "register_duplicate");
            return "redirect:/menu/register";

        } else {
            redirectAttributes.addFlashAttribute("msg", "register_fail");
            return "redirect:/menu/register";
        }
	}
	
	
	/*메뉴 수정 화면*/
	@GetMapping("/update")
	public String menuUpdate(@RequestParam("menuNo") int menuNo, MenuVo menuVo, Model model) {
		
		System.out.println("[MenuController] menuUpdate()");
		
		menuVo = menuService.menuUpdate(menuNo);
		
		List<MenuVo> menuCategoryVos = new ArrayList<>();
		menuCategoryVos = menuService.selectMenuCategories();
		
		model.addAttribute("menuVo", menuVo);
		model.addAttribute("menuCategoryVos", menuCategoryVos);
		
		String nextPage = "menu/update";
		return nextPage;
	}
	
	/*메뉴 수정 확인*/
	@PostMapping("/updateConfirm")
	public String menuUpdate(MenuVo menuVo, RedirectAttributes redirectAttributes) {
		
		System.out.println("[MenuController] menuUpdate()");
	    int result = menuService.menuUpdateConfirm(menuVo);
	    
	    if(result > 0) {
	        redirectAttributes.addFlashAttribute("msg", "update_success");
	    }
		String nextPage = "redirect:/menu/list";
		return nextPage;
	}
	
	@PostMapping("/delete")
	public String menuDelte(@RequestParam("menuNo") int menuNo, RedirectAttributes redirectAttributes) {
		
		System.out.println("[MenuController] menuDelte()");
		System.out.println("MenuNo : "+ menuNo);
		
		int result = menuService.menuDelete(menuNo);
		
		if(result > 0) {
	        redirectAttributes.addFlashAttribute("msg", "delete_success");
	    }
		
		String nextPage = "redirect:/menu/list";
		return nextPage;
	}

}
