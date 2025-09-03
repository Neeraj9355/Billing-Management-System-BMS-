package Database;

import getterSetter.ItemsGetterSetter;
import getterSetter.RegisterGetterSetter;
import java.io.FileInputStream;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Neeraj Sharma
 */

public class DbOperations {
        static boolean status = false;
    public static ResultSet login(RegisterGetterSetter login){
        ResultSet rs = null;
        try {
            Connection conn = Database.DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("Select * From register where email=? and password=?");
            ps.setString(1, login.getEmail());
            ps.setString(2, login.getPassword());
            
            rs = ps.executeQuery();
        }catch (SQLException ex) {
//            JOptionPane.showMessageDialog(rootPane, "Database Error: " + ex.getMessage(), "Connection Failed", JOptionPane.ERROR_MESSAGE);
            System.err.println("SQL Exception: " + ex.getMessage());
//            ex.printStackTrace();
        }
        return rs;
    }  
    public static boolean registerEmployee(RegisterGetterSetter reg){
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
                conn=DbConnection.getConnection();
                ps = conn.prepareStatement("INSERT INTO register VALUES(?,?,?,?,?,?)");
                ps.setString(1,reg.getName());
                ps.setString(2,reg.getEmail());
                ps.setString(3,reg.getPassword());
                ps.setString(4,reg.getGender());
                ps.setString(5,reg.getPhoneNo());
                ps.setString(6,reg.getModule());
                
                int i = ps.executeUpdate();
                if(i>0){
                    status = true;
                }else{
                    status = false;
                }
            } catch (SQLException ex) {
//                JOptionPane.showMessageDialog(rootPane, "Database Error: " + ex.getMessage(), "Connection Failed", JOptionPane.ERROR_MESSAGE);
                System.err.println("SQL Exception: " + ex.getMessage());
//            ex.printStackTrace();
            }finally{
                try {
                    if(ps!=null){
                        ps.close();
                    }if(conn!=null){
                        conn.close();
                    }
                } catch (SQLException ex) {
                    System.err.println("Error closing database resources: " + ex.getMessage());
//                    ex.printStackTrace();
                }
            }
        return status;
    }
    public static ResultSet showAllEmpData() throws SQLException{
        ResultSet rs = null;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM register WHERE module='Employee'");
            rs = ps.executeQuery();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return rs;
    }
    public static ResultSet getSelectedEmployee(String selectedEmail){
        ResultSet rs = null;
        try {
            Connection conn = DbConnection.getConnection();
            
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM register WHERE email=?");
            ps.setString(1,selectedEmail);
            
            rs = ps.executeQuery();
            
        } catch (SQLException e) {
            System.out.println(e);
        }
        return rs;
    }
    public static int UpdateEmpDetails(RegisterGetterSetter reg){
        int i = 0;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE register SET name=?,password=?,gender=?,phone_no=? where email=?");
            ps.setString(1, reg.getName());
            ps.setString(2, reg.getPassword());
            ps.setString(3, reg.getGender());
            ps.setString(4, reg.getPhoneNo());
            ps.setString(5, reg.getEmail());
            
            i = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e); 
       }
        return i;
    }
    public static int deleteEmpDetails(String email){
        int i = 0;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM register where email=?");
            ps.setString(1, email);
            
            i = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e); 
       }
        return i;
    }
    public static boolean insertImageDetails(ItemsGetterSetter items,FileInputStream fis){
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO items VALUES(?,?,?,?,?,?)");
            ps.setString(1, items.getItemId());
            ps.setString(2,items.getItemName());
            ps.setString(3, items.getItemPrice());
            ps.setString(4, items.getItemCategory());
            ps.setString(5,items.getItemDescription());
            ps.setBinaryStream(6, fis);
            
            int i = ps.executeUpdate();
            if(i>0){
                status = true;
            }else{
                status = false;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return status;
    }
    public static ResultSet showItemDetails(){
        ResultSet rs = null;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM items");
            rs = ps.executeQuery();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return rs;
    }
    public static ResultSet getItemDetails(String selectedID){
        ResultSet rs = null;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM items where item_id=?");
            ps.setString(1,selectedID);
            rs=ps.executeQuery();
            
        } catch (SQLException e) {
            System.out.println(e);
        }
        return rs;
    }
    public static int UpdateItemDetailsWithImage(ItemsGetterSetter items,FileInputStream fis){
        int i = 0;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE items SET item_name=?,item_price=?,item_category=?,item_desc=?,item_img=? where item_id=?");
            ps.setString(1, items.getItemName());
            ps.setString(2, items.getItemPrice());
            ps.setString(3, items.getItemCategory());
            ps.setString(4, items.getItemDescription());
            ps.setBinaryStream(5,fis);
            ps.setString(6, items.getItemId());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return i;
    }
    public static int UpdateItemDetailsWithoutImage(ItemsGetterSetter items){
        int i = 0;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE items SET item_name=?,item_price=?,item_category=?,item_desc=? where item_id=?");
            ps.setString(1, items.getItemName());
            ps.setString(2, items.getItemPrice());
            ps.setString(3, items.getItemCategory());
            ps.setString(4, items.getItemDescription());
            ps.setString(5, items.getItemId());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return i;
    }
    public static int DeleteItemDetails(String itemId){
        int i = 0;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE from items where item_id=?");
            ps.setString(1, itemId);
            
            i = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return i;
    }
    public static boolean getOldPassword(String oldPassword,String email){
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM register WHERE password=? AND email=?");
            ps.setString(1, oldPassword);
            ps.setString(2,email);
            
            ResultSet rs = ps.executeQuery();   
            if(rs.next()){
                status = true;
            }else{
                status = false;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return status;
    }
    public static boolean changeNewPassword(String confirmPassword,String email){
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE register SET password=? where email=? ");
            ps.setString(1, confirmPassword);
            ps.setString(2, email);
            
            int i = ps.executeUpdate();
            if(i>0){
                status = true;
            }else{
                status = false;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return status;
    }
    
    public static boolean updateMyProfile(RegisterGetterSetter reg){
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE register SET name=? ,gender=?,phone_no=? where email=?");
            ps.setString(1,reg.getName());
            ps.setString(2,reg.getGender());
            ps.setString(3,reg.getPhoneNo());
            ps.setString(4,reg.getEmail());
            
            int i = ps.executeUpdate();
            if(i>0){
                status = true;
            }else{
                status = false;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return status;
    }
    public static boolean insertCustomerDetails(String... details){
        String name = details[0];
        String email = details[1];
        String password = details[2];
        String gender = details[3];
        String phoneNo = details[4];
        String module = details[5];
        
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT into register VALUES(?,?,?,?,?,?) ");
            ps.setString(1,name);
            ps.setString(2, email);
            ps.setString(3,password);
            ps.setString(4, gender);
            ps.setString(5,phoneNo);
            ps.setString(6,module);
            
            int i = ps.executeUpdate();
            if(i>0){
                status = true;
            }else{
                status = false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return status;
    }
    
    public static ResultSet checkCustomerExists(String phoneNumber){
        ResultSet rs = null;
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM register where phone_no=?");
            ps.setString(1,phoneNumber);
            
            rs = ps.executeQuery();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
    public static boolean customerBillingDetails(String customerPhno,String items,String date,String time,String empEmail){
        try {
            Connection conn = DbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO customer_shopping VALUES(?,?,?,?,?)");
            ps.setString(1, customerPhno);
            ps.setString(2, items);
            ps.setString(3, date);
            ps.setString(4, time);
            ps.setString(5, empEmail);
            
            int i = ps.executeUpdate();
            if(i>0){
                status = true;
            }else{
                status = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
    public static ResultSet getCustomerShoppingDetails(String customerPhno){
        ResultSet rs = null;
        try{
           Connection conn = DbConnection.getConnection();
           PreparedStatement ps = conn.prepareStatement("SELECT * FROM customer_shopping WHERE customer_phno=?");
           ps.setString(1,customerPhno);
           
           rs = ps.executeQuery();
        }catch(Exception e){
            e.printStackTrace();
        }
        return rs;
    }
}
