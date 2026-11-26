package DAO;

import Model.Compte;
import Model.proprietaire;
import config.Connexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CompteDAO {


    public ArrayList<Compte> getComptes(){
        ArrayList<Compte> comptes = new ArrayList<>();
        String sql= "select numero,solde,id_proprietaire from compte";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql) ){
            ResultSet rs = ps.executeQuery();
            while (rs.next()){

                String numero = rs.getString("numero");
                double solde = rs.getDouble("solde");
                int id_proprietaire= rs.getInt("id_proprietaire");
                Compte c = new Compte(numero,solde,id_proprietaire);
                comptes.add(c);
            }
        }catch (SQLException ex){
            System .out.println(" Erreur:"+ex.getMessage());
        }
        return comptes;
    }
    public Compte rechercherProprietaire(int id){
        String sql= "select ,nom,prenom,adresse from Proprietaire where id = ?";

        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                String numero = rs.getString("numero");
                Double solde= rs.getDouble("solde");
                int id_prprietaire = rs.getInt("proprietaire_id");
                Compte p = new Compte(numero,solde,id_prprietaire);
                return p;
            }

        }catch (SQLException ex){
            System .out.println(" Erreur:"+ex.getMessage());
        }
        return null;

    }
    public void ajouter(Compte c){
        String SQL ="INSERT INTO Compte(numero, solde,id_proprietaire) VALUE(?,?,?)";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(SQL);){
            ps.setString(1,c.getNumero());
            ps.setDouble(2,c.getSolde());
            ps.setInt(3,c.getId_proprietaire());
            ps.executeUpdate();
        } catch (SQLException ex){
            System.out.println("erreur: " +ex.getMessage());
        }
    }
        public void modifier(String numero, double solde){
            String sql ="UPDATE compte SET solde =? WHERE numero=?";
            try (Connection cn = Connexion.ouvrir();
                 PreparedStatement ps = cn.prepareStatement(sql);){
                ps.setDouble(1,solde);
                ps.setString(2,numero);
                ps.executeUpdate();
                System.out.println("le solde a ete modifié avec sucsé");

            } catch (SQLException ex){
                System.out.println("erreur: " +ex.getMessage());
            }
//public void supprimer(String numero){
//    String sql ="DELETE FROM Compte WHERE numero = ?";
//    try (Connection cn = Connexion.ouvrir();
//         PreparedStatement ps = cn.prepareStatement(sql) ){
//        ps.setString(1,numero);
//        ps.executeUpdate();
//    } catch (SQLException ex){
//        System.out.println("erreur: " +ex.getMessage());
    }
}
