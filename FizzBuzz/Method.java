package Object.FizzBuzz;

public class Method {
    public void fizzBuzz(int n){
        if(n%3==0 && n%5!=0){
            System.out.println("Fizz");
        }else if(n%3!=0 && n%5==0){
            System.out.println("Buzz");
        }else if(n%3==0 && n%5==0){
            System.out.println("FizzBuzz");
        }else {
            System.out.println("not divisible by 3 or 5");
        }
    }
}
