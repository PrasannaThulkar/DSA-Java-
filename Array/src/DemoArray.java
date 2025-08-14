import java.util.Scanner;

class ArraysExample{
    void arraySearch(int x){
        int [] ser = {4,67,87,93,1,4,16};
        int ans = -1;
        for(int i = 0 ; i < ser.length ; i++){
            if(ser[i]==x){
                ans = i;
                break;
            }
        }
        if(ans==-1)
            System.out.println("Element not present in the given array !");
        else
            System.out.print("Found the element : "+x+". It's location is : "+ans);
    }
    void maxOfArray(){
        int [] oipo = {12,7,4,5,8,9};
        int ans = 0 ;
        for(int i = 0 ; i < oipo.length ; i++){
            if(oipo[i] > ans)
                ans = oipo[i];
        }
        System.out.println("Max : "+ans);
    }
    void SumOfArrays(){
        int [] arrq = {4,7,8,9};
        int count = 0 ;
        for(int i = 0 ; i < arrq.length ; i++){
            count += arrq[i];
        }
        System.out.println("The sum of all the elements in the array is : "+count);
    }
    void multiArrays(){
        int [][] arr ={{56,45,87},{21,233,32},{78,90,99}};
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j < arr[i].length ; j++){
                System.out.println(arr[i][j]);
            }
        }
    }
    void ArrExample(){
        int [] ages = new int[5];
        double [] weights = new double[7];
        String [] names = {"Astha", "Neha", "Prasanna" , "Anisha"};
        ages[0] = 12;
        ages[1] = 42;
        ages[2] = 67;
        for(int i = 0 ; i < 3 ; i++){
            System.out.println(ages[i]);
        }
        weights[0] = 34.9;
        weights[1] = 89.65;
        weights[5] = 45.12;
        for(double weigth : weights){
            System.out.println(weigth);
        }
//        System.out.println(ages.length);
//        System.out.println(weights.length);
//        System.out.println(names.length);
    }
}

public class DemoArray {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        ArraysExample obj = new ArraysExample();
//      obj.multiArrays();
//      obj.ArrExample();
//      obj.SumOfArrays();
//      obj.maxOfArray();
        System.out.print("Enter the value you want to search in the array : ");
        int x = sc.nextInt();
        obj.arraySearch(x);
    }
}
