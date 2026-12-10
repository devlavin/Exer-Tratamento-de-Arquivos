package writerbuff;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriterDoc {

	public static void main(String[] args) {
		
		String[] lines = new String[] {"Oi, tudo bem?", "Como você está?", "Saudades de você"};
		
		String path = "c:\\teste\\exemplo.txt";
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))){
			
			for (String line : lines) {
				bw.write(line);
				bw.newLine();
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
