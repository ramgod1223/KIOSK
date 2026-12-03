<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>장바구니</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/cart.css">
</head>
<body>
<main class="cart-container">
    <header class="cart-header">
        <h2>장바구니</h2>
    </header>
    <section class="cart-items">
        <c:forEach var="cartVo" items="${cartList}">
            <c:set var="sumOfExtraPrices" value="0" />
            <div class="menuInfo">
                <div class="cart-item-top">
                    <div>
                        <h3 class="cart-item-name"><c:out value="${cartVo.menuName}" /></h3>
                        <p class="cart-item-price">기본 가격: <fmt:formatNumber value="${cartVo.menuPrice}" pattern="#,###" />원</p>
                    </div>
                    <!-- JS의 button.parentElement.remove()가 메뉴 카드 전체를 삭제하도록
                         삭제 버튼은 반드시 .menuInfo의 바로 아래에 둡니다. -->
                    <button class="cart-delete-btn" type="button" onclick="deleteMenu(${cartVo.menuNo}, this)">메뉴 삭제</button>
                </div>
					<div class="cart-options">
						<c:choose>
							<c:when test="${not empty cartVo.selectedOptions}">
								<c:forEach var="option" items="${cartVo.selectedOptions}">
									<div class="cart-option-row">
										<span> <c:out value="${option.optionType}" />: <c:out
												value="${option.optionValue}" /> (+<fmt:formatNumber
												value="${option.extraPrice}" pattern="#,###" />원)
										</span>
									</div>
									<c:set var="sumOfExtraPrices"
										value="${sumOfExtraPrices + option.extraPrice}" />
								</c:forEach>
							</c:when>
							<c:otherwise>
								<p class="cart-option-empty">추가 옵션 없음</p>
							</c:otherwise>
						</c:choose>
					</div>
					<div class="cart-item-bottom">
                    <p class="cart-unit-price">옵션 포함 금액: <strong><fmt:formatNumber value="${cartVo.menuPrice + sumOfExtraPrices}" pattern="#,###" />원</strong></p>
                    <div class="quantity-control">
                        <button type="button" onclick="decreaseQuantity(${cartVo.menuNo}, [
                            <c:forEach var="option" items="${cartVo.selectedOptions}">${option.optionValueNo},</c:forEach>
                        ], this)">−</button>
                        <span class="quantity">${cartVo.quantity}</span>
                        <button type="button" onclick="increaseQuantity(${cartVo.menuNo}, [
                            <c:forEach var="option" items="${cartVo.selectedOptions}">${option.optionValueNo},</c:forEach>
                        ], this)">+</button>
                    </div>
                </div>
                <c:set var="totalPrice" value="${totalPrice + ((cartVo.menuPrice + sumOfExtraPrices) * cartVo.quantity)}" />
            </div>
        </c:forEach>
    </section>
    <section class="cart-summary">
        <div class="cart-total">
            <span>총 결제 금액</span>
            <span class="cart-total-price"><span id="totalPrice"><fmt:formatNumber value="${totalPrice}" pattern="#,###" /></span>원</span>
        </div>
        <div class="cart-actions">
            <form action="${pageContext.request.contextPath}/cart/clear" method="post">
                <button class="cart-clear-btn" type="submit">장바구니 모두 삭제</button>
            </form>
            <a class="back-link" href="${pageContext.request.contextPath}/menu/list">메뉴 목록으로</a>
            <form id="orderForm" action="${pageContext.request.contextPath}/order/register" method="post">
                <button class="cart-pay-btn" type="submit" id="orderButton">결제하기</button>
            </form>
        </div>
    </section>
</main>
	<script>
	function increaseQuantity(menuNo,optionValueNos, button) {

	    fetch('${pageContext.request.contextPath}/cart/increase', {
	        method: 'POST',
	        headers: {
	            'Content-Type': 'application/x-www-form-urlencoded'
	        },
	        body: 'menuNo=' + menuNo +
	        '&optionValueNo=' + optionValueNos.join('&optionValueNo=')
	    })
	    .then(response => response.text())
	    .then(data => {

	        const result = data.split(',');

	        const quantity = result[0];
	        const totalPrice = result[1];

	        const quantitySpan =
	            button.closest('.menuInfo').querySelector('.quantity');

	        quantitySpan.textContent = quantity;

	        document.getElementById('totalPrice').textContent =
	            Number(totalPrice).toLocaleString();
	    });
	}
	
	function decreaseQuantity(menuNo,optionValueNos, button) {

		 fetch('${pageContext.request.contextPath}/cart/decrease', {
		        method: 'POST',
		        headers: {
		            'Content-Type': 'application/x-www-form-urlencoded'
		        },
		        body: 'menuNo=' + menuNo +
		        '&optionValueNo=' + optionValueNos.join('&optionValueNo=')
		    })
	    .then(response => response.text())
	    .then(data => {

	        const result = data.split(',');

	        const quantity = result[0];
	        const totalPrice = result[1];
	        
	        if(Number(quantity) === 0){
	        	
	        	button.closest('.menuInfo').remove();
	        	
		        
	        } else {
	        	
	        	const quantitySpan = button.closest('.menuInfo').querySelector('.quantity');
		        quantitySpan.textContent = quantity;
	        }

	        

	        document.getElementById('totalPrice').textContent =
	            Number(totalPrice).toLocaleString();
	    });
	}
	
	function deleteMenu(menuNo, button) {

	    fetch('${pageContext.request.contextPath}/cart/delete', {
	        method: 'POST',
	        headers: {
	            'Content-Type': 'application/x-www-form-urlencoded'
	        },
	        body: 'menuNo=' + menuNo
	    })
	    .then(response => response.text())
	    .then(data => {
	    	
	    	 const result = data.split(',');

		     const success = result[0];
		     const totalPrice = result[1];
		
	    	  if (success === 'success') {
	              button.closest('.menuInfo').remove();
	              
	              document.getElementById('totalPrice').textContent =
			            Number(totalPrice).toLocaleString();
	          }else {
	        	    alert('장바구니 정보를 찾을 수 없습니다.');
	          }
	    	  
	    	  
	    });
	}
	
	
	const orderForm = document.querySelector('#orderForm');

	orderForm.addEventListener('submit', function() {

	    const orderButton = document.querySelector('#orderButton');
	    orderButton.disabled = true;

	});
	</script>
</body>
</html>
