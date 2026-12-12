class Solution {
    public String mergeAlternately(String word1, String word2) {
        String x="";

        

        

        
            int a=0;
            int b=0;

            while(a<word1.length() && b<word2.length()){
                x=x+word1.charAt(a);
                a++;
                x=x+word2.charAt(b);
                b++;
            }

            if(word1.length()==a){
           for(int i=b;i<word2.length();i++){
            x=x+word2.charAt(i);
           }
        }

        else if (word2.length()==b){
            for(int i=a;i<word1.length();i++){
                x=x+word1.charAt(i);
            }
        }
return x;
        }
        
    }