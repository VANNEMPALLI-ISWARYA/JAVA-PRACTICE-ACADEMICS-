public class Pro {    
public static int fibonacci(int n){        
int fib;        
if(n>2){            
fib=fibonacci(n-1)+fibonacci(n-2);            
return fib;        
}else if(n==2){           
 fib=1;            
return fib;        
}else{            
fib=0;            
return fib;        
}    
}    
public static void main(String[] args){       
 int n=6;        
for(int i=1;i<=n;i++){            
System.out.print(fibonacci(i));        
}    
}
}