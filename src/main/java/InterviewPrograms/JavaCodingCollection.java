package InterviewPrograms;
import java.util.*;

public class JavaCodingCollection {
    public static void main(String[] args) {
        printPattern();
    }

    public static String run(String s)
    {//Replacing duplicate char with its count
        Map<Character,Integer> map = new HashMap<Character,Integer>();
        for(char c:s.toCharArray())
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        StringBuilder sb = new StringBuilder();
        for(char c:s.toCharArray())
        {
            int count = map.get(c);
            if(count>1)
            {
                sb.append(count);
            }else{
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static void printPattern()
    {
        //*****
        //***
        //*
        //***
        //****
        int n=5;//max start in first/last line
        //Upper half
        for(int i=n;i>=1;i=i-2)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        //Lower half
        for(int i=3;i<=n;i=i+2)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}