package DAO;


import config.Connexion;
import Model.proprietaire;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class proprietaireDAO {
    public ArrayList<proprietaire>getProprietaire(){
            ArrayList<proprietaire> proprietaire=new ArrayList<>();
     String sql= "select id, nom, prenom, adresse FROM proprietaire";

     try (Connection cn = Connexion.ouvrir();
          PreparedStatement ps = cn.prepareStatement(sql);){
         ResultSet rs = ps.executeQuery();
         while (rs.next()){
             int id = rs.getInt("id");
             String nom = rs.getString("nom");
             String prenom = rs.getString("prenom");
             String adresse = rs.getString("adresse");
             proprietaire p = new proprietaire(id,nom,prenom,adresse);
             proprietaire.add(p);
         }

     }catch (SQLException ex){
         System .out.println(" Erreur:"+ex.getMessage());
     }
     return proprietaire;
    }


    public proprietaire rechercherProprietaire(int id){
        String sql= "select id ,nom,prenom,adresse from proprietaire where id = ?";

        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                int idp = rs.getInt("id");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String adresse = rs.getString("adresse");
                proprietaire p = new proprietaire(id,nom,prenom,adresse);
                return p;
            }

        }catch (SQLException ex){
            System .out.println(" Erreur:"+ex.getMessage());
        }
        return null;
    }
public void ajouter(proprietaire p){
String SQL ="INSERT INTO proprietaire(nom, prenom,adresse) VALUE(?,?,?)";
try (Connection cn = Connexion.ouvrir();
     PreparedStatement ps = cn.prepareStatement(SQL);){
ps.setString(1,p.getNom());
    ps.setString(2,p.getPrenom());
    ps.setString(3,p.getAdresse());
    ps.executeUpdate();
} catch (SQLException ex){
    System.out.println("erreur: " +ex.getMessage());
    }
}
//
    public void modifier(proprietaire p){
        String SQL ="UPDATE proprietaire SET nom =? ,prenom =?,adresse =? WHERE id=?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(SQL);){
            ps.setString(1,p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdresse());
            ps.setInt(4,p.getId());
            ps.executeUpdate();
        } catch (SQLException ex){
            System.out.println("erreur: " +ex.getMessage());
        }
//       public void supprimer(proprietaire p){
//        String sql ="DELETE FROM proprietaire WHERE id = ?";
//        try (Connection cn = Connexion.ouvrir();
//             PreparedStatement ps = cn.prepareStatement(sql) ){
//            ps.setInt(1,p.getId());
//            ps.executeUpdate();
//        } catch (SQLException ex){
//            System.out.println("erreur: " +ex.getMessage());
//        }
//    }
 }
}
