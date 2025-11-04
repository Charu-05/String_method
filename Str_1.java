package Strings;

public class Str_1 {
    
    public static void main(String[] args) {
      String s="Charumathi";
      System.out.println(s.length()); 
      System.out.println(s.charAt(8)); 
      System.out.println(s.substring(5));
      String s1="  java";
      System.out.println(s1.trim());
      System.out.println(s.contains("mathi"));
      System.out.println(s.startsWith("Charu"));
      System.out.println(s.endsWith("mathi"));
      System.out.println(s.indexOf("m"));
      System.out.println(s.lastIndexOf("a"));
      String a1="I love Python";
      System.out.println(a1.replace("Python", "Java"));
      char a='t';
      String a2="Apple, Orange, Mango";
      System.out.println(a2.length());
      String[] fruits=a2.split(",");
      for(int i=0;i<fruits.length;i++){
        System.out.println(fruits[i]);
      }
      String f="Charu";
      String g="Developer";
      String h=f.concat(g);
      System.out.println(h);

    
      for (int i=0;i<s.length();i++){
        char b=s.charAt(i);
        if(a==b){
        System.out.println(i);
    }
         
      }
    }
    
}
