package servlet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CartDao;
import dao.OrderDao;
import dao.UserDao;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.Book;
import pojo.Cart;
import pojo.Order;
import pojo.User;
import pojo.UserPara;

/**
 * Servlet implementation class UserQueryListServlet
 */
@WebServlet("/orderAdd")
public class OrderAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public OrderAddServlet() {
      
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response)   {
		JSONObject jout= new JSONObject();
		PrintWriter out=null ;
		try {
			out = response.getWriter();
			request.setCharacterEncoding("UTF-8");
			StringBuilder stringBuilder = new StringBuilder();
	        String line;
	        BufferedReader reader = request.getReader();
	        while ((line = reader.readLine()) != null) {
	            stringBuilder.append(line).append('\n');
	        }
	        String jsonStr = stringBuilder.toString();
	     
	        JSONObject jo= JSONObject.fromObject(jsonStr);
	        
	        OrderDao dao= new OrderDao();
	        Order order= new Order();
	        order.setUid(1); //以后需要修改用户id
	        order.setBid(jo.getInt("bid"));
	        order.setReceiver(jo.getString("receiver"));
	        order.setPhone(jo.getString("phone"));
	        order.setAddress(jo.getString("address"));
	        order.setQuantity(jo.getInt("quantity"));
	        order.setPrice(jo.getDouble("price"));
	        order.setAmount(jo.getDouble("amount"));
	        
			dao.insertOne(order);
			
	    	jout.put("msg", "200");
	    	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			jout.put("msg", e.getMessage());
		}
				   
		response.setContentType("text/html;charset=utf-8");
	    out.print(jout.toString());	    
	    out.flush();
	    out.close();
		
	}

}
