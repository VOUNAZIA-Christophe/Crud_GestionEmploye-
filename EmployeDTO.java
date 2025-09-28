package DTO;

import Configuration.DBConnection;
import Model.Employe;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeDTO {

    public void save(Employe employe){

        Connection con = null;
        try {
            con = DBConnection.getConnect();
            String sql = "insert into employe(nom, genre, age, bloodgroup, contactNo, qualification, doj, adresse, photo) values(?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst;
            pst = con.prepareStatement(sql);
            pst.setString(1, employe.getNom());
            pst.setString(2, employe.getGender());
            pst.setInt(3, employe.getAge());
            pst.setString(4, employe.getGroupBlood());
            pst.setString(5, employe.getContact());
            pst.setString(6, employe.getQualification());
            pst.setDate(7, (Date) employe.getDoj());
            pst.setString(8, employe.getAdresse());
            pst.setBytes(9, employe.getPhoto());


             pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Employé ajouté !! "+employe.getPhoto().length);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Employe employe){
         Connection conn = null;
         try {
             conn = DBConnection.getConnect();
             String sql = "update employe set nom = ?, genre = ?, age = ?, bloodgroup = ?, contactNo = ?, qualification = ?, doj = ?, adresse = ?, photo = ? where id = ?";
             PreparedStatement pst = conn.prepareStatement(sql);
             pst.setString(1, employe.getNom());
             pst.setString(2, employe.getGender());
             pst.setInt(3, employe.getAge());
             pst.setString(4, employe.getGroupBlood());
             pst.setString(5, employe.getContact());
             pst.setString(6, employe.getQualification());
             pst.setDate(7, (Date) employe.getDoj());
             pst.setString(8, employe.getAdresse());
             pst.setBytes(9, (byte[]) employe.getPhoto());
             pst.setInt(10, employe.getId());

             pst.executeUpdate();
             JOptionPane.showMessageDialog(null, "Employé modifié !!");
         } catch (SQLException e) {
             throw new RuntimeException(e);
         }
    }

    public List<Employe> getEmploye(){
        List<Employe> list = new ArrayList<>();

        Connection con = null;
        try {
            con = DBConnection.getConnect();
            String sql = "select * from employe";
            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rslt = pst.executeQuery();

            while (rslt.next()){
                list.add(new Employe(rslt.getInt("id"),
                        rslt.getString("nom"),
                        rslt.getString("genre"),
                        rslt.getInt("age"),
                        rslt.getString("bloodgroup"),
                        rslt.getString("contactNo"),
                        rslt.getString("qualification"),
                        rslt.getDate("doj"),
                        rslt.getString("adresse"),
                        new byte[]{rslt.getByte("photo")}));
            }
        } catch (SQLException e) {
           // throw new RuntimeException(e);
        }
        return list;
    }

    public void delete(Employe employe){
        Connection con = null;
        try {
            con = DBConnection.getConnect();
            String sql = "delete from employe where id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, employe.getId());

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0){
                JOptionPane.showMessageDialog(null, "Employé supprimé !!");
            }else {
                JOptionPane.showMessageDialog(null, "Employé non trouvé !!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur suppression !!");
        }
    }

    public  void clear(Employe employe){
        Connection conn = null;
        try {
            conn = DBConnection.getConnect();
            String sql = "select * from employe";
            PreparedStatement pst = conn.prepareStatement(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    public  void recherche(Employe employe){
//        Connection con = null;
//        try {
//            con = DBConnection.getConnect();
//            String sql = "select * from employe where id = ?";
//            PreparedStatement pst = con.prepareStatement(sql);
//            pst.setInt(1, employe.getId());
//            ResultSet rst = pst.executeQuery();
//            rst.next();
//
//            //int rowsAffected = pst.executeUpdate();
//            JOptionPane.showMessageDialog(null, "Employé trouvé !!");
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Employé non trouvé !!");
//        }
//    }
}
