package com.kiosk.admin;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.kiosk.order.OrderVo;

@Repository
public class AdminDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	// 페이지에 해당하는 주문 목록 조회
	public List<OrderVo> adminOrderList(int pageSize, int offset) {

	    System.out.println("[AdminDao] adminOrderList()");

	    String sql = "SELECT * FROM tbl_order "
	               + "ORDER BY order_no DESC "
	               + "LIMIT ? OFFSET ?";

	    return jdbcTemplate.query(sql, new RowMapper<OrderVo>() {

	        @Override
	        public OrderVo mapRow(ResultSet rs, int rowNum)
	                throws SQLException {

	            OrderVo orderVo = new OrderVo();

	            orderVo.setOrderNo(rs.getInt("order_no"));
	            orderVo.setOrderTime(rs.getTimestamp("order_time"));
	            orderVo.setTotalPrice(rs.getInt("total_price"));
	            orderVo.setOrderStatus(rs.getString("order_status"));

	            return orderVo;
	        }

	    }, pageSize, offset);
	}

	// 전체 주문 건수 조회
	public int selectTotalOrderCount() {

	    String sql = "SELECT COUNT(*) FROM tbl_order";

	    return jdbcTemplate.queryForObject(sql, Integer.class);
	}

	public int[] updateStatus(
	        List<Integer> orderNos,
	        List<String> orderStatus) {

	    String sql =
	        "UPDATE tbl_order SET order_status = ? WHERE order_no = ?";

	    return jdbcTemplate.batchUpdate(
	        sql,
	        new BatchPreparedStatementSetter() {

	            @Override
	            public void setValues(PreparedStatement ps, int i)
	                    throws SQLException {

	                ps.setString(1, orderStatus.get(i));
	                ps.setInt(2, orderNos.get(i));
	            }

	            @Override
	            public int getBatchSize() {
	                return orderNos.size();
	            }
	        }
	    );
	}

}
