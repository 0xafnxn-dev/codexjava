public class TestProgram
{
    public static void main(String[] args)
    {
        System.out.println("Hello, World!");
        SecondTestProgram.main(args);
    }
}


class SecondTestProgram
{
    public static void main(String[] args) 
    {
        System.out.println("Second method Executed");
        
    }
}
