import java.util.*;

public class oddnumbers {

    static ArrayList<Integer> oddNumbers(ArrayList<Integer> list){
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0;i<list.size();i++){
            int ele = list.get(i);
            if(ele%2!=0){
                result.add(ele);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0;i<5;i++){
            list.add(scn.nextInt());
        }
        System.out.println(oddNumbers(list));
    }
    
}
