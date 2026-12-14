package pertemuan6;
import java.util.Arrays;

public class Soal10ArrayCampuran {
    public static void main(String[] args) {
        Object[] dataCampuran = {19, 0.2, 'C', "Java", true};

        System.out.println(Arrays.toString(dataCampuran));
        for (Object item : dataCampuran) {
            System.out.println(item);
        }
    }
}