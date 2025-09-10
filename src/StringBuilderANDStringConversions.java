

public class StringBuilderANDStringConversions {
    public static void main(String[] args) {
        //10. append(String str)
        //11. insert(int pos, String str)
        //12. delete(int start, int end)
        //13. reverse() -> Reversed StringBuilder
        //14. toString() -> String

        //String to Numeric (primitive)
        //15. <Numeric> num = <Numeric>.ParseNumeric(String str)
        int i = Integer.parseInt("123");
        System.out.println(i);

        double d = Double.parseDouble("123.123");
        System.out.println(d);

        float f = Float.parseFloat("123.123f");
        System.out.println(f);

        boolean b = Boolean.parseBoolean("true");
        System.out.println(b);

        //Doubts: They start like this dn and end with ? You gotta answer the doubts too
        //d1. How to check for type like in python type()?

        //String to Numeric (Boxed)
        //16. <Numeric> num = <Numeric>.ParseNumeric(String str)
        Integer I = Integer.valueOf("123");
        System.out.println(I);

        Double D = Double.valueOf("123.123");
        System.out.println(D);

        Float F = Float.valueOf("123.123f");
        System.out.println(F);

        Boolean B = Boolean.valueOf("true");
        System.out.println(B);

        //Numeric to String (Primitive and Boxed)
        //16. String s = <Numeric>.toString(String str)
        String si = Integer.toString(i);
        System.out.println(si);

        String sd = Double.toString(d);
        System.out.println(sd);

        String sf = Float.toString(f);
        System.out.println(sf);

        String sb = Boolean.toString(b);
        System.out.println(sb);

        //Numeric to String (Only for Boxed, Not preferred but exists)
        //17. String s = N.toString(String str)
        String sI = I.toString(i);
        System.out.println(si);

        String sD = D.toString(d);
        System.out.println(sd);

        String sF = F.toString(f);
        System.out.println(sf);

        String sB = B.toString(b);
        System.out.println(sb);

        //StringBuilder to String
        //18. String s = sb.toString();

        //String to StringBuilder
        //19. StringBuilder s = new StringBuilder(String s);
        //20. StringBuilder s = sb.append(s)


        //Drill
        //Reverse "DragonBall" and Print it
        reverseDragonBall("DragonBall");
    }

    static void reverseDragonBall(String s){
        StringBuilder sb = new StringBuilder(s);
        s = sb.reverse().toString();
        System.out.println(s);
    }
}
