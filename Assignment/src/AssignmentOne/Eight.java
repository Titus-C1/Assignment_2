package AssignmentOne;

public class Eight {
    static void main(String[] args) {
        String name="Titus";
        name.concat("Nice");
        System.out.println(name);

        StringBuffer sb=new StringBuffer("titus");
        sb.append("Good");
        System.out.println(sb);

        StringBuilder sbf=new StringBuilder("titus");
        sbf.append("Better");
        System.out.println(sbf);
    }
}
