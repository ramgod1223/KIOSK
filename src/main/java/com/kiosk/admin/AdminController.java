package com.kiosk.admin;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kiosk.order.OrderVo;

@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	AdminService adminService;
	
	@GetMapping("/stats")
	public String adminStats() {
	    return "admin/stats";
	}
	
	@GetMapping("/orderManagement")
	public String orderManagement(
	        Model model,
	        HttpSession session,
	        @RequestParam(value = "page", defaultValue = "1") int page) {

	    System.out.println("[AdminController] orderManagement()");

	    // 잘못된 페이지 번호 방지
	    if (page < 1) {
	        page = 1;
	    }

	    // 페이지당 주문 10건
	    int pageSize = 10;

	    // 전체 주문 건수
	    int totalOrderCount = adminService.selectTotalOrderCount();

	    // 전체 페이지 수
	    int totalPage = (int) Math.ceil(
	            (double) totalOrderCount / pageSize);

	    // 마지막 페이지를 초과하는 요청 방지
	    if (totalPage > 0 && page > totalPage) {
	        page = totalPage;
	    }

	    // 조회 시작 위치
	    int offset = (page - 1) * pageSize;

	    // 현재 페이지 주문 조회
	    List<OrderVo> adminOrderList =
	            adminService.adminOrderList(pageSize, offset);

	    // JSP에 데이터 전달
	    model.addAttribute("adminOrderList", adminOrderList);
	    model.addAttribute("currentPage", page);
	    model.addAttribute("totalPage", totalPage);

	    return "admin/orderManagement";
	}
	
	@PostMapping("/updateStatus")
	public String updateStatus(
			@RequestParam("orderNo") List<Integer> orderNos,
			@RequestParam("orderStatus") List<String> orderStatus) {
		
		System.out.println("[AdminController] updateStatus()");
		
		adminService.updateStatus(orderNos, orderStatus);
		
		String nextPage = "redirect:/admin/orderManagement";
		
		return nextPage;
	}

}
