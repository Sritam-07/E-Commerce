import java.sql.*;

class Product {
    void show_product_details(Connection connection){
        String sql = "{CALL show_all_Details()}";
        try{
            CallableStatement csmt = connection.prepareCall(sql);
            ResultSet rs = csmt.executeQuery();
            System.out.println("ALL ORDER DETAILS");
            System.out.printf("C_ID", "C_NAME", "CITY", "PHONE", "ORDER_ID", "PRODUCT_NAME", "PRICE", "PRODUCT_ID");

            while (rs.next()) {
                        int c_id = rs.getInt("C_ID");
                        String C_name = rs.getString("C_NAME");
                        String city = rs.getString("CITY");
                        String phno = rs.getString("C_PHNO");
                        int o_id = rs.getInt("ORDER_ID");
                        String p_name = rs.getString("P_NAME");
                        double price = rs.getDouble("PRICE");
                        int p_id = rs.getInt("PRODUCT_ID");
                System.out.println(c_id+" "+C_name+" "+city+" "+phno+" "+o_id+" "+p_name+" "+price+ " " +p_id+" ");
            }

            rs.close();
            csmt.close();

        } catch (SQLException e) {
            System.out.println("DEBUG: SQL Exception occurred!");
            e.printStackTrace();
        }
    }
}