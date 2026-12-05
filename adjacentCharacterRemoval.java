
class Main{
    public static String resultingString(String s){
      char[] stack=new char[s.length()];
           int top=-1;
        
           for(int i=0; i<s.length(); i++){
              char ch=s.charAt(i);
            
              if(top>=0){
                   char prev=stack[top];
                
                   if(Math.abs(ch-prev)==1|| Math.abs(ch-prev)==25){
                       top--;
                       continue;
                   }
               }
            
               stack[++top]=ch;
            }
        
           return new String(stack, 0, top+1);
    }
    
    public static void main(String ar[]){
        System.out.println("Resulting String: "+resultingString("astz"));
        System.out.println("Resulting String: "+resultingString("abc"));
        System.out.println("Resulting String: "+resultingString("adcb"));
        System.out.println("Resulting String: "+resultingString("adbc"));
    }
}
