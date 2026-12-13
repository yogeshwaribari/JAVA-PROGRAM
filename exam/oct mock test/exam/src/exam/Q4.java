package exam;
import java.util.*;
public class Q4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner xyz = new Scanner(System.in);
		        System.out.print("Enter size");
		        int n = xyz.nextInt();

		        String a[] = new String[n];

		        System.out.println("Enter words ");
		        for (int i=0;i<n;i++) {
		            a[i] = xyz.next();
		        }

		        Map<String, ArrayList<String>> map = new HashMap<>();
		        for (int i=0;i<n;i++) {
		            char[] ch = a[i].toCharArray();
		            
		            for (int j=0;j<ch.length;j++) {
		                for (int k=j+1;k<ch.length;k++) {

		                    if (ch[j]>ch[k]) {
		                        char temp=ch[j];
		                        ch[j]=ch[k];
		                        ch[k]=temp;
		                    }
		                }
		            }
		            String key=new String(ch);
		            if (!map.containsKey(key)) {
		                map.put(key, new ArrayList<String>());
		            }

		            map.get(key).add(a[i]);
		        }

		        System.out.println(map.values());

 }
}



