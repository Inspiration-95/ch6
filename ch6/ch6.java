public class ch6{
    
    public static void main(String[] args){
        String msg = "I have a pointer, I have a null";
        System.out.println(ppap(msg));
        System.out.println(isPalindrome("A man, a plan, a canal: Panama."));
        System.out.println(convertToBinary(20));
        System.out.println(pigLatin("I love starcraft"));
    }
    
    public static String ppap (String str){
        String obj1=str.substring(9,str.indexOf(","));
        String obj2=str.substring(str.indexOf(",")+11,str.length());
        return "Uh! "+obj2+" "+obj1;
    }
    
    public static boolean isPalindrome(String str){
        boolean isP=true;
        String nonLetters = ",.:;()[]{}!?@#$%^&* ";
        String word="";
        for (int i=0;i<str.length();i++){
            if (nonLetters.indexOf(str.substring(i,i+1))==-1){
                word+=str.substring(i,i+1);
            }
        }
        word = word.toLowerCase();
        for (int i=0;i<word.length()/2;i++){
            if (!word.substring(i,i+1).equals(word.substring(word.length()-i-1,word.length()-i))){
                isP=false;
            }
        }
        return isP;
    }
    
    public static String convertToBinary (int num){
        String a="";
        int n = num;
        while (n>0){
            a=n%2+a;
            n/=2;
        }
        return a;
    }
    
    public static String pigLatin (String msg){
        String w="";
        String s="";
        int ns=0;
        while (!(ns==msg.length())){
            for (int i=ns+1;i<=msg.length();i++){
                if (i==msg.length()){
                    s=msg.substring(ns+2,i)+msg.substring(ns+1,ns+2);
                    ns=i;
                    w+=(s+"ay ");
                    break;
                }else if(msg.substring(i,i+1).equals(" ")){
                    if (i-ns==1 || i-ns==2){
                        w+=msg.substring(ns,i)+" ";
                        ns=i;
                    }else{
                        s=msg.substring(ns+2,i)+msg.substring(ns+1,ns+2);
                        ns=i;
                        w+=(s+"ay ");
                    }
                }
            }
        }
        return w;
    }
}