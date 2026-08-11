import java.IOexception;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class buffered_reader{
    public static void main(String[] args) {
        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader myobj_reader=new buffered_reader(in);
    }
}