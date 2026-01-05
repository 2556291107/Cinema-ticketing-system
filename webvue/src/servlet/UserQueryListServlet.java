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
@WebServlet("/userQueryList")
public class UserQueryListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserQueryListServlet() {
        super();
        // TODO Auto-generated constructor stub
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
		ServletContext config = this.getServletContext();
		int pageSize=Integer.parseInt(config.getInitParameter("pageSize"));
		
		StringBuilder stringBuilder = new StringBuilder();
        String line;
        BufferedReader reader = request.getReader();
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line).append('\n');
        }
        String jsonStr = stringBuilder.toString();
        JSONObject jo= JSONObject.fromObject(jsonStr);
        
        UserPara para= new UserPara();
        para.setDid(jo.getString("did"));
        para.setUname(jo.getString("uname"));
        para.setPageno(jo.getInt("currentPage")); 
        
        List<User> list=null;
        UserDao dao= new UserDao();
		int count=0;
        try {
			list=dao.getQueryPageList(pageSize, para);
			for(User u:list) {
				u.setHobbys(u.getHobby().split(","));
			}
			count=dao.getQueryRecordCount(para);
			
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
	    JSONObject jout= new JSONObject();
	    jout.put("users", ja);
	    jout.put("total", page); //
	    out.print(jout.toString());
	    out.flush();
	    out.close();
	  
	}

}
