package projekt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public interface Save {
    void save(PrintWriter writer);
    void load(BufferedReader reader) throws IOException;
}
