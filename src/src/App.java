import java.util.*;
public class App {
    static class T {
        double fee; String ts;
        T(double f,String t){fee=f;ts=t;}
    }
    public static void main(String[] args){
        ArrayList<T> a=new ArrayList<>();
        a.add(new T(10.5,"10:00"));
        a.add(new T(25.0,"09:30"));
        a.add(new T(5.0,"10:15"));

        for(int i=0;i<a.size()-1;i++)
            for(int j=0;j<a.size()-i-1;j++)
                if(a.get(j).fee>a.get(j+1).fee){
                    T t=a.get(j);a.set(j,a.get(j+1));a.set(j+1,t);
                }

        for(T t:a) System.out.print(t.fee+" ");

        for(int i=1;i<a.size();i++){
            T key=a.get(i);int j=i-1;
            while(j>=0 && a.get(j).fee>key.fee){
                a.set(j+1,a.get(j));j--;
            }
            a.set(j+1,key);
        }

        System.out.println();
        for(T t:a) System.out.print(t.fee+" ");
    }
}