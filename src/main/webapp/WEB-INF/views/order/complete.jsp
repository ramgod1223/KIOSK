<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>주문 완료 | KIOSK</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/order-complete.css">
</head>
<body>
<main class="complete-container">
    <section class="receipt-card">
        <div class="complete-icon" aria-hidden="true">✓</div>
        <h1>주문이 완료되었습니다!</h1>
        <p class="complete-message">주문해 주셔서 감사합니다.</p>

        <c:if test="${not empty receiptList}">
            <div class="receipt-header">
                <h2>주문 영수증</h2>
                <div class="receipt-meta">
                    <div><span>주문번호</span><strong>#${receiptList[0].orderNo}</strong></div>
                    <div><span>주문시간</span><span>${receiptList[0].orderTime}</span></div>
                </div>
            </div>

            <div class="receipt-items">
                <c:set var="previousDetailNo" value="-1" />
                <c:forEach var="receipt" items="${receiptList}">
                    <%-- 같은 주문 상세번호에 속한 옵션은 한 메뉴 아래에 표시 --%>
                    <c:if test="${previousDetailNo ne receipt.detailNo}">
                        <div class="receipt-item">
                            <div class="item-main">
                                <span class="item-name"><c:out value="${receipt.menuName}" /></span>
                                <span class="item-quantity">× ${receipt.quantity}</span>
                                <strong class="item-price"><fmt:formatNumber value="${receipt.menuPrice}" pattern="#,###" />원</strong>
                            </div>
                        </div>
                        <c:set var="previousDetailNo" value="${receipt.detailNo}" />
                    </c:if>
                    <%-- 옵션이 있는 경우에만 표시 --%>
                    <c:if test="${receipt.optionValueNo ne 0}">
                        <div class="receipt-option">
                            <span>+ <c:out value="${receipt.optionValue}" /></span>
                            <span>(+<fmt:formatNumber value="${receipt.extraPrice}" pattern="#,###" />원)</span>
                        </div>
                    </c:if>
                </c:forEach>
            </div>

            <div class="receipt-total">
                <span>총 결제금액</span>
                <strong><fmt:formatNumber value="${receiptList[0].totalPrice}" pattern="#,###" />원</strong>
            </div>
        </c:if>
    </section>

    <a class="back-to-menu" href="${pageContext.request.contextPath}/menu/list">메뉴 목록으로 돌아가기</a>
</main>
</body>
</html>
