<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>메뉴 등록</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/menu-register.css">
</head>
<body>
	<c:if test="${msg == 'register_duplicate'}">
		<script>
        alert("이미 등록된 메뉴 이름입니다.");
    </script>
	</c:if>

	<c:if test="${msg == 'register_fail'}">
		<script>
        alert("메뉴 등록에 실패했습니다.");
    </script>
	</c:if>
	<script type="text/javascript">
	function togglePrice(checkbox, optionValueNo) {

	    const priceInput =
	        document.getElementById('extraPrice_' + optionValueNo);

	    if (checkbox.checked) {
	        priceInput.disabled = false;
	    } else {
	        priceInput.disabled = true;
	        priceInput.value = '';
	    }
	}
	</script>

	<main class="register-container">
        <header class="register-header">
            <h2>메뉴 등록</h2>
            <p>메뉴 정보와 제공할 옵션을 설정해 주세요.</p>
        </header>

		<form class="register-form"
			action="${pageContext.request.contextPath}/menu/registerConfirm"
			method="post" enctype="multipart/form-data">

			<div class="form-field">
				<label class="form-label" for="menuImageFile">메뉴 이미지</label> <input
					class="form-control" id="menuImageFile" type="file"
					name="menuImageFile" accept="image/*"> <small
					class="form-hint">메뉴 목록에 표시할 이미지를 선택하세요.</small>
			</div>

			<div class="form-field">
				<label class="form-label" for="menuName">메뉴 이름</label> <input
					class="form-control" id="menuName" type="text" name="menuName"
					maxlength="50" required>
			</div>

			<div class="form-field">
				<label class="form-label" for="menuPrice">기본 가격 (원)</label> <input
					class="form-control" id="menuPrice" type="number" name="menuPrice"
					min="0" required>
			</div>

			<div class="form-field">
				<label class="form-label" for="menuInfo">메뉴 설명</label>
				<textarea class="form-control" id="menuInfo" name="menuInfo"
					maxlength="300"></textarea>
			</div>

			<div class="form-field">
				<label class="form-label" for="menuCategoryNo">카테고리</label> <select
					class="form-control" id="menuCategoryNo" name="menuCategoryNo">
					<c:forEach var="menuCategoryVo" items="${menuCategoryVos}">
						<option value="${menuCategoryVo.menuCategoryNo}">
							<c:out value="${menuCategoryVo.menuCategoryName}" />
						</option>
					</c:forEach>
				</select>
			</div>

			<section class="option-section">
				<h3 class="option-section-title">메뉴 옵션</h3>
				<p class="option-section-desc">제공할 옵션을 선택하고 추가 금액을 입력하세요.</p>

				<c:forEach var="optionValueVo" items="${optionValueVos}"
					varStatus="status">
					<c:if
						test="${status.first || optionValueVo.optionType != optionValueVos[status.index - 1].optionType}">
						<h4 class="option-group-title">
							<c:out value="${optionValueVo.optionType}" />
						</h4>
					</c:if>
					<div class="option-row">
						<label class="option-check"> <input type="checkbox"
							name="optionValueNo" value="${optionValueVo.optionValueNo}"
							onchange="togglePrice(this, ${optionValueVo.optionValueNo})">
							<span class="option-name"><c:out
									value="${optionValueVo.optionValue}" /></span>
						</label> <input class="option-price" type="number"
							id="extraPrice_${optionValueVo.optionValueNo}"
							name="extraPrice_${optionValueVo.optionValueNo}"
							placeholder="추가금액 (원)" min="0" disabled>
					</div>
				</c:forEach>
			</section>

			<div class="register-actions">
				<input class="register-submit" type="submit" value="메뉴 등록">
				<a class="register-back"
					href="${pageContext.request.contextPath}/menu/list"> 돌아가기 </a>
			</div>
		</form>
	</main>


</body>
</html>