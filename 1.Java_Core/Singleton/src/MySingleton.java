public class MySingleton {


    private MySingleton(){

    }

    private static MySingleton INSTANCE = new MySingleton();

    public static MySingleton getInstance(){
        return INSTANCE;
    }

    public void m1(){
        System.out.println("Hehehe");
    }
}
