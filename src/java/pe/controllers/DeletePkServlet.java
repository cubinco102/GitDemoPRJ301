/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pe.controllers;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.model.registration.RegistrationDAO;

/**
 *
 * @author SE193645
 */
@WebServlet(name = "DeletePkServlet", urlPatterns = {"/DeletePkServlet"})
public class DeletePkServlet extends HttpServlet {

    private final String ERROR_PAGE = "error.html";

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
        //1. Controller get all user's information
        String username = request.getParameter("pk");
        String searchValue = request.getParameter("lastSearchValue");
        String url = ERROR_PAGE;
        try {
            //2. Controller calls methods of Model
            //2.1 Controller initializes DAO object
            RegistrationDAO dao = new RegistrationDAO();
            //2.2 Controller calls methods of DAO object
            boolean result = dao.deleteAccount(username);
            //3. Controller processes result
            if (result) {
                if (searchValue == null) {
                    searchValue = "";
                }
                //refresh: call previous function again
                //--> nhắc lại chức năng trước đó
                //==> add request parameters into url (how many? ---> equals input control
                url = "MainController"
                        + "?action=Search"
                        + "&txtSearchValue=" + searchValue;//call Search funtion --> only one input control
            }//action delete is sucessfull
        } catch (SQLException ex) {
            log("DeletePkServlet _ SQL: " + ex.getMessage());
        } catch (ClassNotFoundException ex) {
            log("DeletePkServlet _ Class Not Found " + ex.getMessage());
        } finally {
            // Với Delete, PHẢI dùng sendRedirect (Mô hình PRG: Post/Redirect/Get)
            // để người dùng bấm F5 không bị xóa lại data cũ
            response.sendRedirect(url);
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
