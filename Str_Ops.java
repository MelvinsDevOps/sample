public class Str_Ops {
    public static void main(String[] args) {
        String name = "melvin";
        int ck=1;
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) == 'a' || name.charAt(i) == 'e' || name.charAt(i) == 'i' || name.charAt(i) == 'o'
                    || name.charAt(i) == 'u') {
                System.out.println("Contains Vowels");
                ck=0;
                break;
            }
        }
        if(ck==1){
            System.out.println("no Vowels");
        }
    }
}
 