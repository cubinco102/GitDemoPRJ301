package pe.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.model.registration.RegistrationDAO;

public class LoginServlet extends HttpServlet {

    private final String SEARCH_PAGE = "search.html";
    private final String INVALID_PAGE = "invalid.html";
    private final String LOGIN_PAGE = "login.html"; // Thêm trang login để quay về

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = INVALID_PAGE; // Mặc định nếu sai thì ra trang invalid
        
        //1. Controller sẽ lấy toàn bộ thông tin của người dùng
        String username = request.getParameter("txtUsername");
        String password = request.getParameter("txtPassword");
        
        try {
            // KIỂM TRA RỖNG: Nếu 1 trong 2 ô chưa nhập gì -> Trả thẳng về trang login.html
            if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
                url = LOGIN_PAGE;
            } else {
                //2. Controller call method của Model
                RegistrationDAO dao = new RegistrationDAO();
                boolean result = dao.checkLogin(username, password);
                
                //3. Controller thực hiện xử lí
                if (result) {
                    url = SEARCH_PAGE;
                }
            }
        } catch (SQLException ex) {
            log("LoginServlet _ SQL " + ex.getMessage());
        } catch (ClassNotFoundException ex) {
            log("LoginServlet _ Class Not Found " + ex.getMessage());
        } finally {
            //send to Views
            RequestDispatcher rd = request.getRequestDispatcher(url);
            rd.forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}