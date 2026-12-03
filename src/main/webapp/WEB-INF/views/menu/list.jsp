<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/menu.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/option-modal.css">
<meta charset="UTF-8">
<title>메뉴 화면</title>
</head>
<body>
	<c:if test="${msg == 'update_success'}">
		<script>
        alert("메뉴가 수정되었습니다.");
    </script>
	</c:if>
	<c:if test="${msg == 'delete_success'}">
		<script>
        alert("메뉴가 삭제되었습니다.");
    </script>
	</c:if>
	<c:if test="${msg == 'register_success'}">
		<script>
        alert("메뉴가 등록되었습니다.");
    </script>
	</c:if>
	<c:if test="${msg == 'cart_empty'}">
		<script>
        alert("장바구니가 비어있습니다.");
    </script>
	</c:if>
	<div class="category-tabs">
		<div class="category-buttons">

			<!-- 전체 메뉴 -->
			<a href="${pageContext.request.contextPath}/menu/list"
				class="${empty param.menuCategoryNo ? 'active' : ''}"> 전체 </a>

			<!-- 카테고리별 메뉴 -->
			<c:forEach var="categoryList" items="${menuCategoryVos}">

				<a
					href="${pageContext.request.contextPath}/menu/list?menuCategoryNo=${categoryList.menuCategoryNo}"
					class="${param.menuCategoryNo eq categoryList.menuCategoryNo ? 'active' : ''}">
					${categoryList.menuCategoryName} </a>

			</c:forEach>

		</div>
	</div>
	<c:if test="${sessionScope.viewMode eq 'user'}">
		<a href="${pageContext.request.contextPath}/cart/list"
			class="cart-button"> &#x1F6D2; 장바구니 보기 </a>
	</c:if>
	<c:if test="${sessionScope.viewMode eq 'admin'}">
		<div class="admin-register-area">
			<a class="admin-register-btn"
				href="${pageContext.request.contextPath}/menu/register"> 메뉴 등록 </a>
			<a class="admin-register-btn"
				href="${pageContext.request.contextPath}/"> 메인 화면 </a>
		</div>
	</c:if>

	<div class="menu-grid">
		<c:forEach var="menuVo" items="${menuVos}" varStatus="status">

			<div class="menu-card">
				<img
					src="${pageContext.request.contextPath}/upload/${menuVo.menuImage}">
				<h3>${menuVo.menuName}</h3>
				<p class="menu-price">
					<fmt:formatNumber value="${menuVo.menuPrice}" pattern="#,###" />
					원
				</p>
				<p class="menu-info">${menuVo.menuInfo}</p>
				<c:if test="${sessionScope.viewMode eq 'admin'}">

					<div class="admin-menu-actions">

						<a class="admin-edit-btn"
							href="${pageContext.request.contextPath}/menu/update?menuNo=${menuVo.menuNo}">
							수정 </a>

						<form
							action="${pageContext.request.contextPath}/menu/delete?menuNo=${menuVo.menuNo}"
							method="post" onsubmit="return confirm('정말 삭제하시겠습니까?');">

							<button type="submit" class="delete-btn">삭제</button>

						</form>

					</div>
				</c:if>
				<c:if test="${sessionScope.viewMode eq 'user'}">
					<button type="button"
						onclick="openOptionModal(${menuVo.menuNo},${menuVo.menuPrice},'${menuVo.menuName}')">장바구니
						담기</button>
				</c:if>
			</div>
		</c:forEach>
	</div>
	<div id="optionModal" class="modal">

		<div class="modal-content">

			<h3>
				<span id="menuName"></span>
			</h3>
			<span id="menuPrice"></span>

			<h3>옵션 선택</h3>


			<div id="optionList"></div>

			<p>
				총 결제금액 : <span id="totalPrice"></span>
			</p>

			<button type="button" onclick="addCart()">장바구니 담기</button>
			<button type="button" onclick="closeOptionModal()">취소</button>


		</div>

	</div>
	<script>
		let selectedMenuNo = null;
		// 메뉴번호, 기본가격, 메뉴명을 전달받아 옵션 선택 모달을 여는 함수
		function openOptionModal(menuNo, menuPrice, menuName) {
			
			selectedMenuNo = menuNo;
			
			// 모달의 총가격을 기본 메뉴가격으로 초기화
			document.getElementById('totalPrice').textContent = menuPrice.toLocaleString() + '원';
			
			// 모달에 메뉴명 표시
			document.getElementById('menuName').textContent=menuName;
			
			// 모달에 기본 메뉴가격 표시
			document.getElementById('menuPrice').textContent = menuPrice.toLocaleString() + '원';
			
			// 옵션 목록을 표시할 HTML 요소를 가져옴
			const optionList = document.getElementById('optionList');
			
			// 이전에 표시했던 옵션 목록을 비움
			optionList.innerHTML = '';
			
			// 서버에 메뉴번호를 전달하여 해당 메뉴의 옵션 목록을 조회
			fetch(
				    '${pageContext.request.contextPath}/cart/optionSelect?menuNo=' + menuNo
				)
				.then(response => response.json())  // 서버 응답을 JSON 데이터로 변환
				.then(data => {

		
			// 이전 옵션 종류를 저장하는 변수
            // 같은 종류의 제목이 중복 출력되는 것을 방지
		    let previousType = '';
		
				
			 // 조회된 옵션을 하나씩 반복
		    data.forEach(option => {
			
		    	// 현재 옵션 종류가 이전 옵션 종류와 다른 경우
		        if (previousType !== option.optionType) {
		        	
		        	// 옵션 종류를 표시할 h4 요소 생성
		            const typeTitle = document.createElement('h4');
		
		        	// h4 요소에 옵션 종류 입력 (예: 사이즈, 사리추가)
		            typeTitle.textContent = option.optionType;
		
		      	    // 생성한 h4 요소를 옵션 목록에 추가
		            optionList.appendChild(typeTitle);
			
		            // 현재 옵션 종류를 저장하여 다음 반복에서 비교
		            previousType = option.optionType;
		        }
		
		    	// 개별 옵션을 담을 div 요소 생성
		        const optionRow = document.createElement('div');
		
		        // 옵션 선택에 사용할 input 요소 생성
		        // 옵션 종류에 따라 입력 방식 구분
				// 사이즈는 하나만 선택할 수 있도록 radio 사용
				// 나머지 추가 옵션은 중복 선택이 가능하도록 checkbox 사용
				const input = document.createElement('input');
				
				if (option.optionType === '사이즈') {
				    input.type = 'radio';
				} else {
				    input.type = 'checkbox';
				}
				
				// 옵션 번호를 서버에 전달하기 위한 공통 name 설정
				// 같은 name을 가진 radio는 하나의 그룹으로 묶임
				input.name = 'optionValueNo';
				
				// 선택한 옵션의 번호
				input.value = option.optionValueNo;
				
				// 옵션별 추가 금액을 HTML 요소의 data 속성에 저장
				input.dataset.extraPrice = option.extraPrice;
		        
		  	    // checkbox의 체크 상태가 변경되면 실행되는 이벤트 등록
		        input.addEventListener('change', function() {
		            calculateModalTotal(menuPrice); // 선택된 옵션을 기준으로 총가격 다시 계산
		        });
		
		
		        const optionName = document.createElement('span');  // 옵션명을 표시할 span 요소 생성
		
		        optionName.textContent = option.optionValue; // span 요소에 옵션명 입력
		
		
		        const optionPrice = document.createElement('span'); // 옵션 추가금액을 표시할 span 요소 생성
		
		        optionPrice.textContent =
		            ' +' + Number(option.extraPrice).toLocaleString() + '원'; // 추가금액을 숫자로 변환하고 천 단위 구분기호를 붙여 표시
		
		
		        optionRow.appendChild(input);    // 개별 옵션 div에 checkbox 추가
		        optionRow.appendChild(optionName);  // 개별 옵션 div에 옵션명 추가
		        optionRow.appendChild(optionPrice); // 개별 옵션 div에 추가금액 추가
		
		        optionList.appendChild(optionRow);  // 완성된 개별 옵션 div를 옵션 목록에 추가
		
		    });
		
		});
			
			
			const modal = document.getElementById('optionModal'); // 옵션 모달 요소를 가져옴
			modal.style.display = 'flex'; // display를 flex로 변경하여 모달 표시
		
		}
		
		function closeOptionModal() {
			
			const modal = document.getElementById('optionModal');
		    modal.style.display = 'none';
	
		}
		
		function calculateModalTotal(menuPrice) {

		    let totalPrice = menuPrice;

		    const checkedOptions = document.querySelectorAll(
		    	    '#optionList input[name="optionValueNo"]:checked'
		    	);

		    checkedOptions.forEach(checkbox => {

		        totalPrice += Number(
		            checkbox.dataset.extraPrice
		        );

		    });

		    document.getElementById('totalPrice').textContent =
		        totalPrice.toLocaleString() + '원';
		}
		
		function addCart() {

		    const checkValues = [];

		    const checkedOptions =
		        document.querySelectorAll(
		        	'#optionList input[name="optionValueNo"]:checked'
		        );

		    checkedOptions.forEach(checkbox => {
		        checkValues.push(checkbox.value);
		    });
		    
		    const menuNo = selectedMenuNo;

		    console.log(menuNo);

		    console.log(checkValues);
		    
		    fetch('${pageContext.request.contextPath}/cart/add', {
		        method: 'POST',
		        headers: {
		            'Content-Type': 'application/x-www-form-urlencoded'
		        },
		        body:
		            'menuNo=' + menuNo +
		            '&optionValueNo=' + checkValues.join('&optionValueNo=')
		    }).then(response => response.text())
		    .then(data => {

		        console.log(data);

		        if (data === 'success') {
		            alert('장바구니에 담았습니다.');
		            closeOptionModal();
		        }

		    })
		    .catch(error => {
		        console.error(error);
		    });
		}
		
		
	</script>


	
	<div class="pagination">
		<c:forEach var="i" begin="1" end="${totalPage}">
			<c:choose>
				<c:when test="${empty menuCategoryNo}">
					<a href="${pageContext.request.contextPath}/menu/list?page=${i}"
						class="${i eq currentPage ? 'active' : ''}"> ${i} </a>
				</c:when>

				<c:otherwise>
					<a
						href="${pageContext.request.contextPath}/menu/list?menuCategoryNo=${menuCategoryNo}&page=${i}"
						class="${i eq currentPage ? 'active' : ''}"> ${i} </a>
				</c:otherwise>
			</c:choose>
		</c:forEach>
	</div>
</body>
</html>