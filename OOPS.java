public class OOPS {
    public static void main(String[] args) {
        Pen p1=new Pen();
        p1.changeColor("pink");
        System.out.println(p1.color);
        p1.changetip(8);
        System.out.println(p1.tip);
         p1.changetip(2);
        System.out.println(p1.tip);
    }
    
}
class Pen{
    String color;
    int tip;
    void changeColor(String newcolor){
        color=newcolor;
    }
    void changetip(int newtip){
        tip=newtip;
    }
}