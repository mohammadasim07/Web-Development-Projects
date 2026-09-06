


public class name{
    public static void main(String[] args){
        int a=  3;
        try {
            int c = 10/3;
            if(a == 3){
            throw new IllegalAccessError("name is wrong");
            }
        } catch (IllegalAccessError  | ArithmeticException e) {
            System.out.println(e.getMessage()+e.getMessage());
        }
    }
}