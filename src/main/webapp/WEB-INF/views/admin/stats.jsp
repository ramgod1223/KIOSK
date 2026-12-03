<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>관리자 통계 및 주문 관리</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/admin-stats.css">
</head>
<body>
    <main class="admin-hub">
        <h1>관리자 통계 및 주문 관리</h1>
        <p class="subtitle">조회할 관리 항목을 선택해 주세요.</p>
        <div class="admin-hub-grid">
            <%-- href를 실제 주문 목록 Controller 경로로 변경하세요. --%>
            <a class="admin-hub-card" href="${pageContext.request.contextPath}/admin/orderManagement">
                <h2>주문 내역 관리</h2>
                <p>주문 번호, 주문 시간, 결제 금액과 주문 상태를 확인하고 변경합니다.</p>
            </a>
        </div>
        <a class="admin-hub-back" href="${pageContext.request.contextPath}/">메인 화면으로</a>
    </main>
</body>
</html>
