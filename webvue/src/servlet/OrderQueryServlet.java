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

import dao.OrderDao;
import dao.UserDao;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.Book;
import pojo.Order;
import pojo.OrderPara;
import pojo.User;

@WebServlet("/orderQuery")
public class OrderQueryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public OrderQueryServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		PrintWriter out;
		try {
			
			request.setCharacterEncoding("UTF-8");
			ServletContext config = this.getServletContext();
			int pageSize=Integer.parseInt(config.getInitParameter("pageSize"));
			
			StringBuilder stringBuilder = new StringBuilder();
	        String line;
	        BufferedReader reader = request.getReader();
	        while ((line = reader.readLine()) != null) {
	            stringBuilder.append(line).append('\n');
	        }
	        String jsonStr = stringBuilder.toString();
	        
	        System.out.println(jsonStr);
	       
	        JSONObject jo= JSONObject.fromObject(jsonStr);
	        
	        OrderPara para=(OrderPara)JSONObject.toBean(jo, OrderPara.class);
			
	        OrderDao dao = new OrderDao();
			List<Order> list = null;
			list = dao.getQueryPageList(pageSize, para);
			int count=dao.getQueryRecordCount(para);
			int page=0;
			if(count%pageSize==0) 
				page=count/pageSize;
			else
				page=count/pageSize+1;
			
			response.setContentType("text/html;charset=utf-8");
			out = response.getWriter();
			JSONArray ja = JSONArray.fromObject(list);
			JSONObject jout = new JSONObject();
			
			jout.put("orders", ja);
			jout.put("total", page); //
			out.print(jout.toString());
			out.flush();
			out.close();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
