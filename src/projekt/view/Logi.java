package projekt.view;
import java.io.IOException;
import java.io.OutputStream;

public class Logi extends OutputStream {
    private final Okno okno;
    public Logi(Okno okno) {
        this.okno = okno;
    }

    @Override
    public void write(int b) throws IOException {
        okno.addLog(String.valueOf((char) b));
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        okno.addLog(new String(b, off, len));
    }
}

