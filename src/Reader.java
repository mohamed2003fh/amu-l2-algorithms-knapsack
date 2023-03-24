import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Reader {
    String fileName;

    public Reader(String fileName) {
        this.fileName = fileName;
    }

    public Instance read() throws FileNotFoundException {
        Scanner scanner = new Scanner(new File(fileName));
        double bound = scanner.nextInt();
        List<Item> items = new ArrayList<>();
        double weight,value;
        while(scanner.hasNext()){
            weight = scanner.nextDouble();
            value = scanner.nextDouble();
            items.add(new Item(weight,value));
        }
        return new Instance(bound,items);
    }
}
