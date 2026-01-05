class baseclass
{

          class inner
          {
                    String name;
                    
                    void hello()
                    {
                              System.out.println("Hello how are you..!!");
                    }
          }
          inner i1 = new inner();
}



public class inner_class
{
          public static void main(String[] args) {
                    baseclass b=new baseclass();
                    b.i1.hello();
                    b.i1.name="Mahek";
                    System.out.println(b.i1.name);
                    baseclass.inner i=b.new inner();  
                    i.hello();
                    System.out.println(i.name="Kajal");
          }
}