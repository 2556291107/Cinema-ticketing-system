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

import dao.BookDao;
import dao.UserDao;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.Book;
import pojo.BookPara;
import pojo.User;
import pojo.UserPara;

/**
 * Servlet implementation class UserQueryListServlet
 */
@WebServlet("/buyBookQuery")
public class BuyBookQueryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BuyBookQueryServlet() {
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
        
        BookPara para= new BookPara();
        para.setBclass(jo.getString("bclass"));
        para.setBname(jo.getString("bname"));
        para.setAuthor(jo.getString("author"));
        
        para.setPageno(jo.getInt("currentPage")); 
        
        List<Book> list=null;
        BookDao dao= new BookDao();
		int count=0;
        try {
			list=dao.getQueryPageList(pageSize, para);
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
	    jout.put("books", ja);
	    jout.put("total", page); //
	    out.print(jout.toString());
	    out.flush();
	    out.close();
	  
	}

}
