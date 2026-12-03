<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<jsp:useBean id="now" class="java.util.Date" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>주문 관리</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/order-management.css">
</head>
<script type="text/javascript">

function checkOrderStatus() {

    // 주문 상태를 선택하는 모든 select 요소를 가져옴
    const selects = document.querySelectorAll(
        'select[name="orderStatus"]'
    );

    // 기존 상태와 다른 주문의 개수
    let changedCount = 0;

    // 모든 select 요소를 하나씩 검사
    selects.forEach(function(select) {

        // 현재 select의 부모(td)에서 주문번호 input 요소를 가져옴
        const orderNoInput = select.parentElement.querySelector(
            'input[name="orderNo"]'
        );

        // 현재 선택된 상태와 기존 상태가 같은 경우
        if (select.value === select.dataset.original) {

            // 변경되지 않은 주문은 form 전송에서 제외
            orderNoInput.disabled = true;
            select.disabled = true;

        } else {

            // 변경된 주문의 개수를 증가
            changedCount++;
        }

    });
    
 	// 변경된 주문이 하나도 없는 경우
    if (changedCount === 0) {

        // 모든 select 요소를 하나씩 검사
        selects.forEach(function(select) {

            // 비활성화했던 select를 다시 활성화
            select.disabled = false;

            // 현재 select의 부모(td)에서 주문번호 input 요소를 가져옴
            const orderNoInput = select.parentElement.querySelector(
                'input[name="orderNo"]'
            );

            // 비활성화했던 주문번호 input을 다시 활성화
            orderNoInput.disabled = false;
        });

        // 변경된 주문이 없다는 안내 메시지 출력
        alert("변경된 주문이 없습니다.");

        // form 제출을 취소하여 Controller로 데이터가 전송되지 않도록 함
        return false;
    }

    // 변경된 주문이 있으므로 form 제출을 진행
    return true;
}
</script>
<body>
	<main class="admin-order-container">
		<header class="page-heading">
			<h1>주문 관리</h1>
			<p>주문 내역을 확인하고 주문 진행 상태를 변경할 수 있습니다.</p>
		</header>

		<section class="order-panel">
			<form action="${pageContext.request.contextPath}/admin/updateStatus"
				onsubmit="return checkOrderStatus()" method="post">
				<div class="order-toolbar">
					<div>
						<h2>주문 내역</h2>
						<p>최신 주문부터 표시됩니다.</p>
					</div>
					<button type="submit" class="update-status-btn">주문 상태 변경</button>
				</div>

				<div class="table-scroll">
					<table class="order-table">
						<thead>
							<tr>
								<th scope="col">주문 번호</th>
								<th scope="col">주문 시간</th>
								<th scope="col">총 결제 금액</th>
								<th scope="col">주문 상태</th>
							</tr>
						</thead>
						<tbody>
							<fmt:formatDate value="${now}" pattern="yyyy-MM-dd" var="today" />
							<c:forEach var="order" items="${adminOrderList}">
								<fmt:formatDate value="${order.orderTime}" pattern="yyyy-MM-dd"
									var="orderDate" />
								<tr>
									<td class="order-no">${order.orderNo}</td>
									<td class="order-time"><c:choose>
											<c:when test="${orderDate eq today}">
												<fmt:formatDate value="${order.orderTime}" pattern="HH:mm" />
											</c:when>
											<c:otherwise>
												<fmt:formatDate value="${order.orderTime}"
													pattern="yyyy-MM-dd HH:mm" />
											</c:otherwise>
										</c:choose></td>
									<td class="order-price"><fmt:formatNumber
											value="${order.totalPrice}" pattern="#,###" />원</td>
									<td><input type="hidden" name="orderNo"
										value="${order.orderNo}"> <select
										class="status-select" name="orderStatus"
										data-original="${order.orderStatus}"
										aria-label="주문 ${order.orderNo} 상태">
											<option value="주문 접수 완료"
												<c:if test="${order.orderStatus eq '주문 접수 완료'}">selected</c:if>>주문
												접수 완료</option>
											<option value="조리 중"
												<c:if test="${order.orderStatus eq '조리 중'}">selected</c:if>>조리
												중</option>
											<option value="조리 완료"
												<c:if test="${order.orderStatus eq '조리 완료'}">selected</c:if>>조리
												완료</option>
									</select></td>
								</tr>
							</c:forEach>
							<c:if test="${empty adminOrderList}">
								<tr>
									<td colspan="4" class="empty-orders">등록된 주문이 없습니다.</td>
								</tr>
							</c:if>
						</tbody>
					</table>
				</div>
			</form>
		</section>

		<!-- 주문 목록 페이지네이션 -->
		<nav class="pagination" aria-label="주문 목록 페이지">
			<c:if test="${currentPage > 1}">
				<a
					href="${pageContext.request.contextPath}/admin/orderManagement?page=${currentPage - 1}">이전</a>
			</c:if>
			<c:forEach var="pageNo" begin="1" end="${totalPage}">
				<a
					href="${pageContext.request.contextPath}/admin/orderManagement?page=${pageNo}"
					class="${currentPage == pageNo ? 'active' : ''}">${pageNo}</a>
			</c:forEach>
			<c:if test="${currentPage < totalPage}">
				<a
					href="${pageContext.request.contextPath}/admin/orderManagement?page=${currentPage + 1}">다음</a>
			</c:if>
		</nav>

		<a class="back-link"
			href="${pageContext.request.contextPath}/admin/stats">돌아가기</a>
	</main>
</body>
</html>