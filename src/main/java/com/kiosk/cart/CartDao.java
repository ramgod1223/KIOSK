package com.kiosk.cart;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.kiosk.option.MenuOptionValueVo;

@Repository
public class CartDao {
	
	@Autowired 
	JdbcTemplate jdbcTemplate;

	public List<MenuOptionValueVo> optionSelect(int menuNo) {
		
		String sql = "SELECT  "
				+ "b.menu_no, "
				+ "a.option_value_no, "
				+ "a.option_type, "
				+ "a.option_value, "
				+ "b.extra_price "
				+ "FROM tbl_option_value a "
				+ "JOIN tbl_menu_option_value b "
				+ "ON a.option_value_no = b.option_value_no "
				+ "WHERE b.menu_no=? "
				+ "ORDER BY "
				+ "CASE WHEN option_type = '사이즈' THEN 0 "
				+ "ELSE 1 END, "
				+ "option_type, "
				+ "option_value_no;";
		
		 return jdbcTemplate.query(
		            sql,
		            new RowMapper<MenuOptionValueVo>() {

		                @Override
		                public MenuOptionValueVo mapRow(ResultSet rs, int rowNum) throws SQLException {

		                	MenuOptionValueVo menuOptionValueVo = new MenuOptionValueVo();
		                	
		                	menuOptionValueVo.setMenuNo(rs.getInt("menu_no"));
		                	menuOptionValueVo.setOptionValueNo(rs.getInt("option_value_no"));
		                	menuOptionValueVo.setOptionType(rs.getString("option_type"));
		                	menuOptionValueVo.setOptionValue(rs.getString("option_value"));
		                	menuOptionValueVo.setExtraPrice(rs.getInt("extra_price"));

		                    return menuOptionValueVo;
		                }

		            },
		            menuNo);
	}

	public List<MenuOptionValueVo> selectedOptions(
	        int menuNo,
	        List<Integer> optionValueNos) {
		
		if (optionValueNos == null || optionValueNos.isEmpty()) {
		    return new ArrayList<>();
		}

	    // 선택한 옵션 개수만큼 ?, ?, ? 생성
	    String placeholders =
	            String.join(",",
	                    Collections.nCopies(optionValueNos.size(), "?"));

	    String sql = "SELECT "
	            + "b.menu_no, "
	            + "a.option_value_no, "
	            + "a.option_type, "
	            + "a.option_value, "
	            + "b.extra_price "
	            + "FROM tbl_option_value a "
	            + "JOIN tbl_menu_option_value b "
	            + "ON a.option_value_no = b.option_value_no "
	            + "WHERE b.menu_no = ? "
	            + "AND a.option_value_no IN (" + placeholders + ") "
	            + "ORDER BY a.option_type, a.option_value_no";

	    // ?에 넣을 값들을 담는다.
	    List<Object> params = new ArrayList<>();

	    // 첫 번째 ? = menuNo
	    params.add(menuNo);

	    // 그 다음 ?들 = optionValueNos
	    params.addAll(optionValueNos);

	    return jdbcTemplate.query(
	            sql,
	            new RowMapper<MenuOptionValueVo>() {

	                @Override
	                public MenuOptionValueVo mapRow(
	                        ResultSet rs,
	                        int rowNum) throws SQLException {

	                    MenuOptionValueVo vo =
	                            new MenuOptionValueVo();

	                    vo.setMenuNo(
	                            rs.getInt("menu_no"));

	                    vo.setOptionValueNo(
	                            rs.getInt("option_value_no"));

	                    vo.setOptionType(
	                            rs.getString("option_type"));

	                    vo.setOptionValue(
	                            rs.getString("option_value"));

	                    vo.setExtraPrice(
	                            rs.getInt("extra_price"));

	                    return vo;
	                }
	            },
	            params.toArray()
	    );
	}

}
