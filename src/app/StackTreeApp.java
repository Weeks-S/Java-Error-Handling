package app;

public class StackTreeApp {
    public static void main(String[] args) {
        try {
            sampleError();
        } catch (Throwable e) {
            e.printStackTrace();
        }
        System.out.println("Program Still Working!");
    }

    public static void sampleError() {
        try{
            String[] name = {"Lui", "Rusdi", "Lopi"};
            System.out.println(name[5]);
        } catch (Throwable e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
