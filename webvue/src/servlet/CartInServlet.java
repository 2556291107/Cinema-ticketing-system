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
import pojo.Book;
import pojo.Cart;
import pojo.User;
import pojo.UserPara;

/**
 * Servlet implementation class UserQueryListServlet
 */
@WebServlet("/cartIn")
public class CartInServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CartInServlet() {
      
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
        
        Book one=(Book)JSONObject.toBean(jo, Book.class);
        CartDao dao= new CartDao();
        Cart cart= new Cart();
        cart.setUid(1); //以后需要修改用户id
        cart.setBid(one.getBid());
		try {
			dao.insertOne(cart);
     	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
     	JSONObject jout= new JSONObject();
     	jout.put("msg", "ok");
		response.setContentType("text/html;charset=utf-8");
	    PrintWriter out = response.getWriter();
	    out.print(jout.toString());	    
	    out.flush();
	    out.close();
	}

}
