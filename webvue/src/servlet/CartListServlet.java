package servlet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CartDao;
import dao.UserDao;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.Cart;
import pojo.User;
import pojo.UserPara;

@WebServlet("/cartList")
public class CartListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
    public CartListServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		CartDao dao= new CartDao();
		
		StringBuilder stringBuilder = new StringBuilder();
        String line;
        BufferedReader reader = request.getReader();
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line).append('\n');
        }
        String jsonStr = stringBuilder.toString();
        JSONObject jo= JSONObject.fromObject(jsonStr);
        
        
        int uid=Integer.parseInt(jo.getString("uid")); 
        System.out.println("uid: "+uid);
		int pageNo=jo.getInt("currentPage");
        
		ServletContext config = this.getServletContext();
		int pageSize=Integer.parseInt(config.getInitParameter("pageSize"));
		
		List<Cart> list=null;
		int count=0;
		try {
			//list=dao.getQueryPageList(pageSize, pageNo, 1);
			list=dao.getQueryPageList(pageSize,pageNo,uid);
			count=dao.getQueryRecordCount(uid);
			//count=dao.getQueryRecordCount(1);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int page=0;
		if(count%pageSize==0) 
			page=count/pageSize;
		else
			page=count/pageSize+1;
		
		
		response.setContentType("text/html;charset=utf-8");
	    PrintWriter out = response.getWriter();
	    JSONArray ja = JSONArray.fromObject(list);
	    System.out.println(ja.toString());
	    JSONObject jout= new JSONObject();
	    jout.put("cart", ja);
	    jout.put("total", page); //
	    out.print(jout.toString());
	    out.flush();
	    out.close();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
