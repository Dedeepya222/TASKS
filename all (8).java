class PaymentGateWay{
void process(){
System.out.println("Cash");}
}
class UPI extends PaymentGateWay{
void process(){
System.out.println("Through UPI");
}
}
class Card extends PaymentGateWay{
void process(){
System.out.println("through Card");}
}
class hi{
public static void main(String[]args){
PaymentGateWay tID= new Card();
tID.process();
}
}