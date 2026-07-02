package pkg2.bucleforeach;
public class BucleForEach {
    public static void main(String[] args) {
        String[] nombres={"Alejandro", "Maria", "Luisa","Juan","Narcisa","Luis","ROBERTO","FLOR","JESSICA"};
        /*for(int i=0;i<nombres.length;i++){
            System.out.println(nombres[i]);
        }*/
        //For each:
        for(String i:nombres){
            System.out.println("Nombres: "+i);
        }
    }    
}
