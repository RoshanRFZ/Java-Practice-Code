public class NormalTry {

    public void joinWord(String[] name){
           for(int i = 0;i<name.length;i++){
                   System.out.println(name[i]);
           }
    }
    public static void main(String []args){
        NormalTry Nt = new NormalTry();
          String[] names={"iron man","thor","captain americ"};
          Nt.joinWord(names);
    }
}
