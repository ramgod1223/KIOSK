package com.kiosk.option;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;


@Repository
public class OptionDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	public List<OptionValueVo> selectOptions() {

		System.out.println("[OptionDao] selectOptions()");

		String sql = "SELECT * "
				+ "FROM tbl_option_value "
				+ "ORDER BY option_value_no, option_type;";

		return jdbcTemplate.query(sql, new RowMapper<OptionValueVo>() {

			@Override
			public OptionValueVo mapRow(ResultSet rs, int rowNum) throws SQLException {

				OptionValueVo optionValueVo = new OptionValueVo();
				
				optionValueVo.setOptionValueNo(rs.getInt("option_value_no"));
				optionValueVo.setOptionType(rs.getString("option_type"));
				optionValueVo.setOptionValue(rs.getString("option_value"));

				return optionValueVo;
			}

		});
		}

	public int menuOptionRegisterConfirm(
	        List<MenuOptionValueVo> menuOptionValueVos) {

	    System.out.println("[OptionDao] menuOptionRegisterConfirm()");

	    int result = 1;

	    for (MenuOptionValueVo menuOptionValueVo : menuOptionValueVos) {

	        String sql =
	            "INSERT INTO tbl_menu_option_value "
	            + "(menu_no, option_value_no, extra_price) "
	            + "VALUES (?, ?, ?)";


	            result = jdbcTemplate.update(
	                    sql,
	                    menuOptionValueVo.getMenuNo(),
	                    menuOptionValueVo.getOptionValueNo(),
	                    menuOptionValueVo.getExtraPrice()
	            );

	           
	    }

	    return result;
	}
}

