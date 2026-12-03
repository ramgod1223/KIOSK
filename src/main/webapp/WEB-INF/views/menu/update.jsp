<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>메뉴 수정</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/menu-update.css">
</head>
<body>
<main class="update-container">
    <header class="update-header">
        <h2>메뉴 수정</h2>
        <p>메뉴 정보를 변경한 후 수정 버튼을 눌러주세요.</p>
    </header>

    <form class="update-form" action="${pageContext.request.contextPath}/menu/updateConfirm" method="post">
        <div class="update-field">
            <label for="menuName">메뉴 이름</label>
            <input id="menuName" type="text" value="${menuVo.menuName}" name="menuName" maxlength="50" required>
        </div>

        <div class="update-field">
            <label for="menuPrice">가격</label>
            <input id="menuPrice" type="number" value="${menuVo.menuPrice}" name="menuPrice" min="0" required>
        </div>

        <div class="update-field">
            <label for="menuInfo">메뉴 설명</label>
            <textarea id="menuInfo" name="menuInfo" maxlength="300">${menuVo.menuInfo}</textarea>
        </div>

        <div class="update-field">
            <label for="menuCategoryNo">카테고리</label>
            <select id="menuCategoryNo" name="menuCategoryNo">
                <c:forEach var="menuCategoryVo" items="${menuCategoryVos}">
                    <option value="${menuCategoryVo.menuCategoryNo}"
                        <c:if test="${menuCategoryVo.menuCategoryNo == menuVo.menuCategoryNo}">selected</c:if>>
                        ${menuCategoryVo.menuCategoryName}
                    </option>
                </c:forEach>
            </select>
        </div>

        <input type="hidden" name="menuNo" value="${menuVo.menuNo}">

        <div class="update-actions">
            <input class="update-submit" type="submit" value="수정하기">
            <a class="update-cancel" href="${pageContext.request.contextPath}/menu/list">취소</a>
        </div>
    </form>
</main>
</body>
</html>
