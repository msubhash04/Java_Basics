package practice;

public class MethodOverloadingConcept {

    public static void main(String[] args) {
        MethodOverloadingConcept m1 = new MethodOverloadingConcept();
        int test = m1.test(2, 4);
        System.out.println(test);
        m1.test(2,4,6);
    }

    public int test(int a, int b){
        return a+b;
    }

    private void test(int a, int b, int c){
        System.out.println(a+b+c);
    }

//    public void test(int a, int b){
//        System.out.println("A  is "+a+"  The B is "+b);
//    }

}
