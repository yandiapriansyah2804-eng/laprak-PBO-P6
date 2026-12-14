package pertemuan6;

public class VariasiArray {
    public static void main(String[] args) {
       
        int[] arr1 = new int[3];
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;

        
        int[] arr2 = {40, 50, 60};

        // 3. Pakai kata kunci new dengan nilai awal
        int[] arr3 = new int[]{70, 80, 90};

        System.out.println(arr1[0] + ", " + arr2[1] + ", " + arr3[2]);
    }
}
