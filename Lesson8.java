public class Lesson8 {
    public static void main (String[] args) {
        //1 
        int z = 23, x = -109;
        double c = 2345.19, v = 157.03;
        boolean a = false, s = true;
        boolean gus = (x > 0) && (c == v);
        System.out.println(!gus);
        //2
        System.out.println(a || s);
        //3
        System.out.println(((-1 * x) > 0) && !a);
        //4
        boolean r = z == x;
        System.out.println(r || false);
        //5
        System.out.println(z != x);

        // 6
        // first column
        // false  true false false
        // second column true false true true

        //7
         boolean p = true;   
        boolean q = false;  
        boolean b;
        b = p && q;
        System.out.println(b);

        //8
        boolean w;
        int y = 10; 
        w = (x > 0) || (y == z);


        //9 true and false

        //10 
        int aa = 5, bb = 7;   
        boolean kDog = (aa != bb);
        System.out.println(kDog);

        //11
        kDog = !(a == b);
        //12
        boolean result = (5 > 2) && (3 < 10); 
        System.out.println(result); 
        //13
        boolean rresult = (5 > 10) || (3 < 10);
        System.out.println(rresult); // true
        //14
        System.out.println((true && false) || ((true && true) || false)); // true
        //15
        //true
        //16
        System.out.println(true || true && false); //true
        //17
        System.out.println(false || true && false);//false
        //18
        //false








        

    }
}