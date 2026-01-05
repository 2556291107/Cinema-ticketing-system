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

import dao.UserDao;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.User;
import pojo.UserPara;

/**
 * Servlet implementation class UserQueryListServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
      
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
			
		StringBuilder stringBuilder = new StringBuilder();
        String line;
        BufferedReader reader = request.getReader();
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line).append('\n');
        }
        String jsonStr = stringBuilder.toString();
        JSONObject jo= JSONObject.fromObject(jsonStr);
        String phone=jo.getString("phone");
        String  password=jo.getString("password");
      	
        JSONObject jout= new JSONObject();
        UserDao dao= new UserDao();
        User user;
		try {
			user = dao.authlogin(phone, password);
			if(user==null) {
				jout.put("msg", "400");
				System.out.println("login´íÎó");
	        }
			else {
				jout.put("msg", "200");
				jout.put("username",user.getUname());
				jout.put("userid",user.getUid());
				request.getSession().setAttribute("user", user);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			jout.put("msg", "500");
			jout.put("errmsg",e.getMessage());
		}
     	
       	response.setContentType("text/html;charset=utf-8");
	    PrintWriter out = response.getWriter();
	    out.print(jout.toString());	    
	    out.flush();
	    out.close();
	}

}
