package com.kiosk.order;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.kiosk.cart.CartVo;
import com.kiosk.option.MenuOptionValueVo;

@Repository
public class OrderDao {
	
	@Autowired 
	JdbcTemplate jdbcTemplate;
	
	public int orderRegister(int totalPrice) {
		
		System.out.println("[OrderDao] orderRegister()");
		
		String sql = "INSERT"
				+ " INTO"
				+ " tbl_order"
				+ " (total_price)"
				+ " VALUE (?);";
		KeyHolder keyHolder = new GeneratedKeyHolder();
		
		jdbcTemplate.update(connection -> {

		    PreparedStatement ps = connection.prepareStatement(
		            sql,
		            Statement.RETURN_GENERATED_KEYS
		    );

		    ps.setInt(1, totalPrice);

		    return ps;

		}, keyHolder);
		
		return keyHolder.getKey().intValue();
		
	}

	public int orderDetailRegister(CartVo item, int orderNo) {
		
		System.out.println("[OrderDao] orderDetailRegister()");
		
		String sql = "INSERT INTO "
				+ "tbl_order_detail "
				+ "(order_no, menu_no, menu_name, menu_price, quantity) "
				+ "VALUE(?, ?, ?, ?, ?);";
		KeyHolder keyHolder = new GeneratedKeyHolder();
		
		jdbcTemplate.update(connection -> {

		    PreparedStatement ps = connection.prepareStatement(
		            sql,
		            Statement.RETURN_GENERATED_KEYS
		    );

		    ps.setInt(1, orderNo);
		    ps.setInt(2, item.getMenuNo());
		    ps.setString(3, item.getMenuName());
		    ps.setInt(4, item.getMenuPrice());
		    ps.setInt(5, item.getQuantity());

		    return ps;

		}, keyHolder);
		
		return keyHolder.getKey().intValue();
		
	}

	public int orderOptionRegister(
	        MenuOptionValueVo option, int detailNo) {

	    String sql = "INSERT INTO "
	            + "tbl_order_option "
	            + "(detail_no, option_value_no, option_type, option_value, extra_price) "
	            + "VALUE (?, ?, ?, ?, ?)";

	    return jdbcTemplate.update(
	            sql,
	            detailNo,
	            option.getOptionValueNo(),
	            option.getOptionType(),
	            option.getOptionValue(),
	            option.getExtraPrice()
	    );
	}
	
	public List<OrderReceiptVo> selectOrderList(int orderNo) {
		
		String sql = "SELECT "
				+ "a.order_no, a.order_time, a.total_price, "
				+ "b.detail_no, b.menu_no, b.menu_name, b.menu_price, b.quantity, "
				+ "c.option_value_no, c.option_type, c.option_value, c.extra_price "
				+ "FROM tbl_order a "
				+ "JOIN tbl_order_detail b "
				+ "ON a.order_no = b.order_no "
				+ "LEFT JOIN tbl_order_option c "
				+ "ON b.detail_no = c.detail_no "
				+ "WHERE a.order_no = ? "
				+ "ORDER BY b.detail_no, c.option_value_no;";
		
		return (List<OrderReceiptVo>) jdbcTemplate.query(sql,
				new RowMapper<OrderReceiptVo>() {

            @Override
            public OrderReceiptVo mapRow(ResultSet rs, int rowNum) throws SQLException {

            	OrderReceiptVo orderReceiptVo = new OrderReceiptVo();
            	
            	orderReceiptVo.setOrderNo(rs.getInt("order_no"));
            	orderReceiptVo.setOrderTime(rs.getTimestamp("order_time"));
            	orderReceiptVo.setTotalPrice(rs.getInt("total_price"));
            	orderReceiptVo.setDetailNo(rs.getInt("detail_no"));
            	orderReceiptVo.setMenuNo(rs.getInt("menu_no"));
            	orderReceiptVo.setMenuName(rs.getString("menu_name"));
            	orderReceiptVo.setMenuPrice(rs.getInt("menu_price"));
            	orderReceiptVo.setQuantity(rs.getInt("quantity"));
            	orderReceiptVo.setOptionValueNo(rs.getInt("option_value_no"));
            	orderReceiptVo.setOptionType(rs.getString("option_type"));
            	orderReceiptVo.setOptionValue(rs.getString("option_value"));
            	orderReceiptVo.setExtraPrice(rs.getInt("extra_price"));
            	

                return orderReceiptVo;
            }

        },orderNo);
	}
	
}
