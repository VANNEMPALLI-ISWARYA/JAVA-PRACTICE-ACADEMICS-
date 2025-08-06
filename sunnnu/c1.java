public class c1 {
    private double celsius;

    public void setTemperature(double celsius) {
        this.celsius = celsius;
    }

    public double getFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public static void main(String[] args) {
        c1 temp = new c1();
        temp.setTemperature(25.0);
        System.out.println(temp.getFahrenheit());
    }

}

class mythread extends Thread{
    void run(){
        for(int i=0;i<7;i++){
            
        }
    }
    
    public static void main(String[] args){
        Thread t1=new Thread();
        THread t2=new Thread();
        
    }
}
