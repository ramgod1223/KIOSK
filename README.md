
# KIOSK PROJECT

Java Spring MVC 기반 키오스크 주문 관리 시스템

## 01. 프로젝트 개요

음식점에서 사용할 수 있는 키오스크 주문 및 관리자 시스템을 구현한 개인 프로젝트입니다.

Spring 환경 설정부터 데이터베이스 설계, 백엔드 로직 구현, 사용자 인터페이스 및 CSS 구현까지 전체 개발 과정을 수행했습니다.

## 02. 개발 환경

| 구분 | 사용 기술 |
| --- | --- |
| Language | Java 11 |
| Framework | Spring MVC 5.2.9 |
| Database | MariaDB |
| Frontend | HTML, CSS, JavaScript, JSP, JSTL |
| Database Access | JdbcTemplate |
| Server | Apache Tomcat 9 |
| Build Tool | Maven |
| IDE | Spring Tool Suite 3 |
| Version Control | Git, GitHub |

## 03. 주요 기능

### 메뉴 관리
- 메뉴 등록, 수정, 삭제
- 카테고리 등록 및 분류
- 메뉴 이미지 업로드

### 옵션 관리
- 메뉴별 옵션 설정
- 옵션별 추가 금액 설정

### 장바구니
- HttpSession을 활용한 장바구니 관리
- 메뉴 및 선택 옵션 비교
- 메뉴 수량 변경 및 삭제
- AJAX(fetch)를 활용한 수량 및 금액 갱신

### 주문 처리
- 주문 기본 정보, 상세 정보, 옵션 정보 저장
- 트랜잭션을 활용한 데이터 정합성 유지
- 주문 완료 및 영수증 화면 제공

### 관리자 기능
- 주문 내역 관리
- 주문 상태 관리
- 주문 및 매출 통계

## 04. 데이터베이스 설계

총 7개의 테이블로 구성했습니다.

| 테이블명 | 설명 |
| --- | --- |
| tbl_menu | 메뉴 정보 |
| tbl_menu_category | 메뉴 카테고리 정보 |
| tbl_option_value | 옵션 종류 및 상세값 |
| tbl_menu_option_value | 메뉴별 옵션 및 추가 금액 |
| tbl_order | 주문 기본 정보 |
| tbl_order_detail | 주문 상세 정보 |
| tbl_order_option | 주문 당시 선택 옵션 정보 |

- 중간 테이블을 활용한 메뉴와 옵션의 N:M 관계 구현
- 주문 기본 정보, 상세 정보, 옵션 정보의 1:N 관계 구성
- 메뉴 및 옵션 변경에도 기존 주문 내역을 유지할 수 있도록 주문 당시의 정보 저장

## 05. 주요 기술 및 구현 방식

- Spring MVC 기반 Controller, Service, DAO 계층 분리
- HttpSession을 활용한 장바구니 데이터 관리
- Fetch API를 활용한 비동기 통신
- JavaScript를 활용한 동적 DOM 제어
- @Transactional을 활용한 주문 저장 처리
- Properties 파일을 활용한 DB 접속 정보 분리
- UUID를 활용한 이미지 파일명 중복 방지

## 06. 프로젝트 실행 방법

실행 환경 설정 및 데이터베이스 초기화 관련 문서 추가 예정입니다.

## 07. 향후 개선 사항

- 관리자 로그인 및 접근 권한 관리
- 주문 및 매출 통계 기능 고도화
- 사용자 인터페이스 개선
- 예외 처리 및 입력값 검증 강화
- 기능별 테스트 코드 작성
