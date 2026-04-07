
public class MyTest {

    public static void main(String[] args) {
        int[] num = { 1, 0, 3, 2, 7, 9, 5, 99 };
        int myTmpVal = 0;
        int myTmpPos = 1;
        for (int i = myTmpPos; i < num.length; i++) {
            if (myTmpVal < num[i]) {
                myTmpVal = num[i];
                myTmpPos = i;     
            } else {
            }
            if(myTmpVal>0)
                System.out.print(myTmpVal+" ");  
        }    
        //result 3 3 7 7 9 9 99
    }
}



