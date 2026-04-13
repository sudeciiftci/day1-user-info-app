
public class example {
    public static void main(String[] args) {

        String name = "Sude";
        int age = 22;
        double height = 1.55;

        System.out.println("Hello "+ name+" your age is "+age+" your tall is "+height);

        if(age < 18){
            System.out.println("You are underage");
            System.out.println("You should focus on your education");
        }
        else if(age <= 25){
            System.out.println("You are young");
            System.out.println("You are building your career");
        }
        else{
            System.out.println("You are an adult");
            System.out.println("You are shaping your life");
        }

    }
}
