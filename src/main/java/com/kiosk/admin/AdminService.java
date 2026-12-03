package com.kiosk.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kiosk.order.OrderVo;

@Service
public class AdminService {
	
	@Autowired
	AdminDao adminDao;

	// 페이지별 주문 목록 조회
	public List<OrderVo> adminOrderList(int pageSize, int offset) {

	    System.out.println("[AdminService] adminOrderList()");

	    return adminDao.adminOrderList(pageSize, offset);
	}

	// 전체 주문 건수 조회
	public int selectTotalOrderCount() {

	    return adminDao.selectTotalOrderCount();
	}
	
	@Transactional
	public void updateStatus(
	        List<Integer> orderNos,
	        List<String> orderStatus) {

	    if (orderNos.size() != orderStatus.size()) {
	        throw new IllegalArgumentException("데이터 개수 불일치");
	    }

	    int[] results = adminDao.updateStatus(orderNos, orderStatus);

	    for (int result : results) {
	        if (result == 0) {
	            throw new IllegalStateException("주문 상태 변경 실패");
	        }
	    }
	}

	/*public int updateStatus(List<Integer> orderNos, List<String> orderStatus) {
	
		System.out.println("[AdminService] updateStatus()");
		
		int result=0;
		
		for(int i=0; i<orderNos.size(); i++) {
			result = adminDao.updateStatus(orderNos.get(i), orderStatus.get(i));
			if(result== 0) {
				return 0;
			}
		}
		return result;
		
	}*/

}
