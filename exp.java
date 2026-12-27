class exp
{
   
  public static void main(String[]args)
{

int a=10;
int b=5;

System.out.println("addition:"+(a+b));
System.out.println("sub:"+(a-b));
System.out.println("multiply:"+(a*b));
System.out.println("div:"+(a/b));
System.out.println("mod:"+(a%b));

int x=15;
System.out.println("++x:"+(++x));
System.out.println("--x:"+(--x));
System.out.println("-x"+(-x));

int ans=a+b*2;
System.out.println("precedence:"+ ans);


System.out.println("a==b"+(a==b));
System.out.println("a!=b:"+(a!=b));
System.out.println("a>b"+(a>b));
System.out.println("a<b:"+(a<b));
System.out.println("a>=b:"+(a>=b));
System.out.println("a<=b:"+(a<=b));

int sum=a+b;
int multiply=a*b;
System.out.println("sum ex"+sum);
System.out.println("multipiy:"+multiply);



}
}