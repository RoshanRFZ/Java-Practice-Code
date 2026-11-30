public class Car {
         String model;
         int year;

         Car(String model,int year){
               this.model=model;
               this.year=year;
         }
    public static void main(String[] args){
            Car c1 = new Car("Scropio",2020);
            System.out.println(c1.model);
            System.out.println(c1.year);
    }
    
}
