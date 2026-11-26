public class MethodsExample {
    static void main(String[] args) {
        MethodsExample.addition();
        addition();
        addition();
        addition(10, 20);
        addition(100, 200);
        addition(150, 300);
        int sum = addition(30, 20, 1000);
        System.out.println(sum);
   MethodsExample me=new MethodsExample();

        me.multiplication(20,30);
    }

    // method without arguments and without return statements
    static void addition() {
        int n1 = 10;
        int n2 = 20;
        System.out.println(n1 + n2);

    }

    //method with arguments
    static void addition(int num1, int num2) {
        System.out.println(num1 + num2);
    }

    // method with return statement

    static int addition(int one, int two, int three) {
        int sum = one + two + three;
        return sum;
    }
 //instance type of method
    void multiplication(int a,int b){

        System.out.println(a*b);
    }

}
/*  SDLC (Software Development Life cycle)
 1. Requirement Gathering
 2. Planning
 3. System Design
 4. Development
 5. Testing
 6. Deployment
 7. customer feed back (additional feature / bugs fix)


   4. Development


   user story --> code writing --> code push into github

Repository
 | --> branches(main)
 | -->  feature/us01-user-registration
 |        pr(Pull Request)
       Title : US 01 : User Registration

 */