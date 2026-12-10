class dividebyzero {
    void division(int n){
        try{
            n=n/0;
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception");
        }
        

    }
    
}
class gfg{
    public static void main(String args[]){
        dividebyzero d = new dividebyzero();
        d.division(10);
    }
}