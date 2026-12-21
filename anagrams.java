public class Anagrams{
    public static void main(String [] args){
        String a="Dormitory";
        String b="Dirtyroom";
        int count=0;
        for(int i=0;i<a.length();i++){
            for(int j=0;j<b.length();j++){
                if(a.charAt(i)==b.charAt(j)){
                    count++;
                    break;
                }
            }
        }
        if(count==a.length()){
            System.out.println("Anagrams");
        }
        else{
            System.out.println("Not Anagrams");
        }
    }
}