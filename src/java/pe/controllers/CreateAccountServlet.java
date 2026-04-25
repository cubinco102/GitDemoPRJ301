/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pe.controllers;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.model.registration.RegistrationCreateError;
import pe.model.registration.RegistrationDAO;
import pe.model.registration.RegistrationDTO;

/**
 *
 * @author SE193645
 */
@WebServlet(name = "CreateAccountServlet", urlPatterns = {"/CreateAccountServlet"})
public class CreateAccountServlet extends HttpServlet {

    private static final String ERROR_PAGE = "createNewAccount.jsp";
    private static final String LOGIN_PAGE = "login.html";

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR_PAGE;

        // 1. Controller get all user's information
        String username = request.getParameter("txtUsername");
        String password = request.getParameter("txtPassword");
        String confirm = request.getParameter("txtConfirm");
        String fullName = request.getParameter("txtFullName");

        if (username == null) {
            username = "";
        }
        if (password == null) {
            password = "";
        }
        if (confirm == null) {
            confirm = "";
        }
        if (fullName == null) {
            fullName = "";
        }

        RegistrationCreateError errors = new RegistrationCreateError();
        boolean foundErr = false;
        try {
            // 2. controller handles all user's errors
            if (username.trim().length() < 6 || username.trim().length() > 20) {
                foundErr = true;
                errors.setUsernameLengthError("Username is required typing from 6 to 20 character");
            }
            if (password.trim().length() < 6 || password.trim().length() > 30) {
                foundErr = true;
                errors.setPasswordLengthError("Password is required typing from 6 to 30 character");
            } else if (!confirm.trim().equals(password.trim())) {
                foundErr = true;
                errors.setConfirmLengthErr("Confirm must match password");
            }

            if (fullName.trim().length() < 2 || fullName.trim().length() > 50) {
                foundErr = true;
                errors.setLastnameLengthError("FullName is required typing from 2 to 50 character");
            }
            if (foundErr) {
                // store err to atribute of request scope
                request.setAttribute("CREATE_ERRORS", errors);
                // show
            } else {
                // 3. controller call methods of model
                // 3.1 controller initializes a DAO Object
                RegistrationDAO dao = new RegistrationDAO();

                // 3.2 controller call methods of DAO Object
                RegistrationDTO account = new RegistrationDTO(username, password, fullName, false);
                boolean result = dao.createAccount(account);

                // 4. controller process result 
                if (result) {
                    url = LOGIN_PAGE;
                }
            }

        } catch (SQLException ex) {
            log("CreateAccountServlet _ SQL: " + ex.getMessage());
            String errMsg = ex.getMessage().toLowerCase();
            if (errMsg.contains("duplicate") || errMsg.contains("primary key")) {
                errors.setUsernameIsExisted(username + " is EXISTED");
                request.setAttribute("CREATE_ERRORS", errors);
            }

        } catch (ClassNotFoundException ex) {
            log("CreateAccountServlet _ Class Not Found " + ex.getMessage());
        } finally {
            RequestDispatcher rd = request.getRequestDispatcher(url);
            rd.forward(request, response);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
        
