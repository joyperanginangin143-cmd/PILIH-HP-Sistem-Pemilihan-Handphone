package basisdata;

public class DAOFactory {
   public enum Sumber { MYSQL }
   private DAOFactory(){}
   public static HandphoneDAO buatHandphoneDAO(Sumber sumber){
       return new HandphoneDAOMySQL();
   }
}