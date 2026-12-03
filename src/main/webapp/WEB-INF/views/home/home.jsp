<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>KIOSK | 주문 시작</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/home.css">
</head>
<body>
	<main class="home-layout">
		<section class="home-card">
			<p class="home-eyebrow">WELCOME TO KIOSK</p>
			<h1 class="home-title">
				맛있는 한 끼,<br>
				<span>지금 주문하세요!</span>
			</h1>
			<p class="home-description">
				원하시는 메뉴와 옵션을 선택하고<br> 간편하게 주문을 시작해 보세요.
			</p>

			<%-- 기존 고객 메뉴 이동 경로 유지 --%>
			<a class="home-order-link"
				href="${pageContext.request.contextPath}/menu/enterUser"> 주문
				시작하기
			</a>

			<div class="home-admin-area">
				<p class="home-admin-label">매장 관리자를 위한 메뉴</p>
				<%-- 기존 관리자 메뉴 이동 경로 유지 --%>
				<a href="${pageContext.request.contextPath}/menu/enterAdmin"
					class="admin-btn"> 관리자 모드 
				</a>
				
				 <a href="${pageContext.request.contextPath}/admin/stats"
			       class="admin-btn">
			        관리자 통계
			    </a>
			</div>
		</section>
	</main>
</body>
</html>
