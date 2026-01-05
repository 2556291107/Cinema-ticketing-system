package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.BookTypeDao;
import dao.DeptDao;
import dao.UserDao;
import net.sf.json.JSONArray;
import pojo.BookType;
import pojo.Dept;
import pojo.User;

/**
 * Servlet implementation class DeptGetAll
 */
@WebServlet("/bookTypeGet")
public class BookTypeGetAllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BookTypeGetAllServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BookTypeDao dao= new BookTypeDao();
		List<BookType> list=null;
		try {
			list=dao.getAll();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		response.setContentType("text/html;charset=utf-8");
		
		PrintWriter out = response.getWriter();
	    JSONArray ja = JSONArray.fromObject(list);
	    out.print(ja.toString());
	    out.flush();
	    out.close();
	 
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
