/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.model.registration;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pe.utils.DbUtils;

/**
 *
 * @author SE193645
 */
public class RegistrationDAO implements Serializable {

    public boolean checkLogin(String username, String password)
            throws SQLException, ClassNotFoundException {
        boolean result = false;
        Connection con = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        //1. Model sẽ tải thực hiện kết nối database

        try {
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "Select username "
                        + "From Registration "
                        + "Where username=? " //ở vị trí số 1
                        + "And password=?"; // ở vị trí số 2
                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, username);
                stm.setString(2, password);
                //4. Execute Query
                rs = stm.executeQuery();
                //5. Xử lí kết quả <=> 16
                if (rs.next()) {
                    result = true;
                }
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
            if (rs != null) {
                rs.close();
            }
        }
        return result;
    }

    public boolean deleteAccount(String username)
            throws SQLException, ClassNotFoundException {
        boolean result = false;
        Connection con = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        //1. Model sẽ tải thực hiện kết nối database

        try {
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "DELETE FROM Registration "
                        + "WHERE username = ?";
                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, username);
                //4. Execute Query
                int effectedRows = stm.executeUpdate();
                //5. Xử lí kết quả <=> 16
                if (effectedRows > 0) {
                    result = true;
                }
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
            if (rs != null) {
                rs.close();
            }
        }
        return result;
    }
    private List<RegistrationDTO> accounts;

    public List<RegistrationDTO> getAccounts() {
        return accounts;
    }

    public void searchLastname(String searchValue)
            throws SQLException, ClassNotFoundException {
        Connection con = null;
        PreparedStatement stm = null;
        ResultSet rs = null;

        try {
            //1. Model sẽ tải thực hiện kết nối database
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "Select username, password, lastname, isAdmin "
                        + "From Registration "
                        + "Where lastname LIKE ?";
                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, "%" + searchValue + "%");
                //4. Execute Query
                rs = stm.executeQuery();
                //5. Xử lí kết quả <=> 16
                while (rs.next()) {
                    //5.1 Model sẽ gets data từ Result Set
                    String username = rs.getString("username");
                    String password = rs.getString("password");
                    String fullName = rs.getString("lastname");
                    boolean role = rs.getBoolean("isAdmin");
                    //5.2 Model sẽ sets data vào DTO Object
                    RegistrationDTO dto = new RegistrationDTO(username, password, fullName, role);
                    if (this.accounts == null) {
                        this.accounts = new ArrayList<>();
                    }//account is unvailable
                    this.accounts.add(dto);
                }//end traverse each rows of table
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
            if (rs != null) {
                rs.close();
            }
        }
    }

    public boolean createAccount(RegistrationDTO account) throws ClassNotFoundException, SQLException {

        boolean result = false;
        Connection con = null;
        PreparedStatement stm = null;

        try {
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "INSERT INTO Registration(username, password, lastname, isAdmin) VALUES(?, ?, ?, ?)";
                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, account.getUsername());
                stm.setString(2, account.getPassword());
                stm.setString(3, account.getFullName());
                stm.setBoolean(4, account.isRole());

                //4. Execute Query
                int effectedRows = stm.executeUpdate();
                if (effectedRows > 0) {
                    result = true;
                }
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
        }
        return result;
    }
}
