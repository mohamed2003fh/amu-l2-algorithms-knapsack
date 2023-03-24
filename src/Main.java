import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Instance instance = new Reader("src/instances/sac0.txt").read();
    }
}