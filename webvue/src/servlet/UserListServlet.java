package servlet;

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

import dao.UserDao;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.User;

@WebServlet("/userList")
public class UserListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
    public UserListServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		UserDao dao= new UserDao();
		List<User> list=null;
		try {
			list=dao.getAll2();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	/*	
		JSONArray ja = JSONArray.fromObject(list);
		response.setContentType("text/html;charset=utf-8");
	    PrintWriter out = response.getWriter();
	    out.print(ja.toString());
	*/
		ServletContext config = this.getServletContext();
		int pageSize=Integer.parseInt(config.getInitParameter("pageSize"));
		response.setContentType("text/html;charset=utf-8");
	    PrintWriter out = response.getWriter();
	    JSONArray ja = JSONArray.fromObject(list);
	    JSONObject jo= new JSONObject();
	    jo.put("users", ja);
	    jo.put("total", ja.size()/pageSize); //
	    out.print(jo.toString());
	    out.flush();
	    out.close();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
