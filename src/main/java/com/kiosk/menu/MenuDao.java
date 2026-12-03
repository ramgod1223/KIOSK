package com.kiosk.menu;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import com.kiosk.cart.CartVo;

@Repository
public class MenuDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	private final RowMapper<MenuVo> menuRowMapper = new RowMapper<MenuVo>() {

	    @Override
	    public MenuVo mapRow(ResultSet rs, int rowNum) throws SQLException {

	        MenuVo menuVo = new MenuVo();

	        menuVo.setMenuNo(rs.getInt("menu_no"));
	        menuVo.setMenuName(rs.getString("menu_name"));
	        menuVo.setMenuPrice(rs.getInt("menu_price"));
	        menuVo.setMenuInfo(rs.getString("menu_info"));
	        menuVo.setMenuCategoryNo(rs.getInt("menu_category_no"));
	        menuVo.setMenuImage(rs.getString("menu_image"));
	        menuVo.setMenuCategoryName(rs.getString("menu_category_name"));

	        return menuVo;
	    }
	};
	
	public CartVo selectAMenu(int menuNo) {
		
		System.out.println("[MenuDao] selectAMenu()");
		
		String sql = "SELECT "
				+ "menu_no,"
				+ "menu_name,"
				+ " menu_price "
				+ "FROM tbl_menu WHERE menu_no = ?";
		
		 return jdbcTemplate.queryForObject(
		            sql,
		            new RowMapper<CartVo>() {

		                @Override
		                public CartVo mapRow(ResultSet rs, int rowNum) throws SQLException {

		                	CartVo cartVo = new CartVo();
		                	
		                	cartVo.setMenuNo(rs.getInt("menu_no"));
		                	cartVo.setMenuName(rs.getString("menu_name"));
		                	cartVo.setMenuPrice(rs.getInt("menu_price"));
		                	cartVo.setQuantity(1);

		                    return cartVo;
		                }

		            },
		            menuNo);
				
	};
	
	public List<MenuVo> selectMenus(int pageSize, int offset) {
		
		System.out.println("[MenuDao] selectMenus()");

		String sql = "SELECT "
				+ "a.menu_no,  "
				+ "a.menu_name, "
				+ "a.menu_price, "
				+ "a.menu_info, "
				+ "a.menu_category_no, "
				+ "a.menu_image, "
				+ "b.menu_category_name "
				+ "FROM tbl_menu a JOIN tbl_menu_category b "
				+ "ON a.menu_category_no = b.menu_category_no "
				+ "LIMIT ? OFFSET ?;";

        return jdbcTemplate.query(sql, menuRowMapper, pageSize, offset);
	}
	
	public List<MenuVo> selectMenusByCategory(Integer menuCategoryNo, int pageSize, int offset) {
		
		System.out.println("[MenuDao] selectMenusByCategory()");

		String sql = "SELECT "
				+ "a.menu_no,  "
				+ "a.menu_name, "
				+ "a.menu_price, "
				+ "a.menu_info, "
				+ "a.menu_category_no, "
				+ "a.menu_image, "
				+ "b.menu_category_name "
				+ "FROM tbl_menu a JOIN tbl_menu_category b "
				+ "ON a.menu_category_no = b.menu_category_no "
				+ "WHERE a.menu_category_no = ? "
				+ "LIMIT ? OFFSET ?;";
		
		return jdbcTemplate.query(sql, menuRowMapper, menuCategoryNo, pageSize, offset);
	}
	
	public List<MenuVo> selectMenuCategories() {
		
		System.out.println("[MenuDao] selectMenuCategories()");
		
		String sql = "SELECT * FROM tbl_menu_category;";
		
		return jdbcTemplate.query(sql, new RowMapper<MenuVo>() {

            @Override
            public MenuVo mapRow(ResultSet rs, int rowNum)
                    throws SQLException {

                MenuVo menuVo = new MenuVo();
                
                menuVo.setMenuCategoryNo(rs.getInt("menu_category_no"));
                menuVo.setMenuCategoryName(rs.getString("menu_category_name"));

                return menuVo;
            }

        });
	}
	
	public int menuRegisterConfirm(MenuVo menuVo) {

	    String sql = "INSERT INTO tbl_menu "
	            + "(menu_name, menu_price, menu_info, menu_category_no, menu_image) "
	            + "VALUES (?, ?, ?, ?, ?)";

	    KeyHolder keyHolder = new GeneratedKeyHolder();

	    int result = jdbcTemplate.update(connection -> {

	        PreparedStatement ps =
	                connection.prepareStatement(
	                        sql,
	                        Statement.RETURN_GENERATED_KEYS
	                );

	        ps.setString(1, menuVo.getMenuName());
	        ps.setInt(2, menuVo.getMenuPrice());
	        ps.setString(3, menuVo.getMenuInfo());
	        ps.setInt(4, menuVo.getMenuCategoryNo());
	        ps.setString(5, menuVo.getMenuImage());

	        return ps;

	    }, keyHolder);

	    if (result > 0) {

	        int menuNo = keyHolder.getKey().intValue();

	        return menuNo;
	    }

	    return -1;
	}

	/*public int menuRegisterConfirm(MenuVo menuVo) { 
		
		System.out.println("[MenuDao] menuRegisterConfirm()");
		
		int result = -1;

		String sql = "INSERT INTO tbl_menu (menu_name, menu_price, menu_info, menu_category_no, menu_image) "
				+ "VALUES ("
				+ "?, "
				+ "?, "
				+ "?, "
				+ "?, "
				+ "?);";
		
		try {
				result = jdbcTemplate.update(
			    sql,
			    menuVo.getMenuName(),
			    menuVo.getMenuPrice(),
			    menuVo.getMenuInfo(),
			    menuVo.getMenuCategoryNo(),
				menuVo.getMenuImage());
			} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}*/
	

	public int selectMenuCountByName(String menuName) {
		System.out.println("[MenuDao] selectMenuCountByName()");

	    String sql =
	        "SELECT COUNT(*) " +
	        "FROM tbl_menu " +
	        "WHERE menu_name = ?";

	    return jdbcTemplate.queryForObject(
	        sql,
	        Integer.class,
	        menuName
	    );
	}
	
	public MenuVo menuUpdate(int menuNo) {
		System.out.println("[MenuDao] menuUpdate()");
		
		 String sql =
		            "SELECT * FROM tbl_menu "
		          + "WHERE menu_no = ?";

		    return jdbcTemplate.queryForObject(
		            sql,
		            new RowMapper<MenuVo>() {

		                @Override
		                public MenuVo mapRow(ResultSet rs, int rowNum) throws SQLException {

		                    MenuVo menuVo = new MenuVo();

		                    menuVo.setMenuNo(rs.getInt("menu_no"));
		                    menuVo.setMenuName(rs.getString("menu_name"));
		                    menuVo.setMenuPrice(rs.getInt("menu_price"));
		                    menuVo.setMenuInfo(rs.getString("menu_info"));
		                    menuVo.setMenuCategoryNo(rs.getInt("menu_category_no"));

		                    return menuVo;
		                }

		            },
		            menuNo);

		
	}

	public int menuUpdateConfirm(MenuVo menuVo) {
		System.out.println("[MenuDao] menuUpdateConfirm()");
		
		String sql =
	            "UPDATE tbl_menu "
	          + "SET menu_name = ?, "
	          + "menu_price = ?, "
	          + "menu_info = ?, "
	          + "menu_category_no = ? "
	          + "WHERE menu_no = ?";

	    int result = 0;

	    try {

	        result = jdbcTemplate.update(
	                sql,
	                menuVo.getMenuName(),
	                menuVo.getMenuPrice(),
	                menuVo.getMenuInfo(),
	                menuVo.getMenuCategoryNo(),
	                menuVo.getMenuNo());

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	
	}
	
	/*메뉴에 설정된 옵션들을 삭제*/
	public int deleteMenuOptions(int menuNo) {
		
		System.out.println("[MenuDao] deleteMenuOptions()");

	    String sql = "DELETE FROM tbl_menu_option_value WHERE menu_no = ?";

	    return jdbcTemplate.update(sql, menuNo);
	}

	public int menuDelete(int menuNo) {
		
		System.out.println("[MenuDao] menuDelete()");

	    String sql = "DELETE FROM tbl_menu WHERE menu_no = ?";

	    int result = -1;

	    try {
	        result = jdbcTemplate.update(sql, menuNo);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	}

	public int selectTotalMenuCount() {
		
		String sql = "SELECT COUNT(*) FROM tbl_menu;";
		
		int totalCount = jdbcTemplate.queryForObject(
			    sql,
			    Integer.class
			);
			
			return totalCount;
	}

	public int selectTotalMenuCount(Integer menuCategoryNo) {
		
		String sql = "SELECT COUNT(*) FROM tbl_menu "
		           + "WHERE menu_category_no = ?";

		int totalCount = jdbcTemplate.queryForObject(
		    sql,
		    Integer.class,
		    menuCategoryNo
		);
		
		return totalCount;
	}

	



}
