public class Ejecutable{
    public static void main(String args[]){
        try{
            MatrizColor mc = new MatrizColor(8,8);
            
            GUIPincel gp = new GUIPincel(mc);
            gp.setVisible(true);

        }
        catch(Exception e){
            System.out.println("Erroraaaa: "+e.getMessage());
                        System.out.println("Erroraaaa ssss: " +e.getStackTrace());
                    //    System.out.println("Erroraaaa ssss: " e.getCause() );

        }
    }
}