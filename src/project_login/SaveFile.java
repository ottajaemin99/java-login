package project_login;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;

public class SaveFile {

	public void SaveFile(ArrayList<String> alldata) {


		String fileNm = "C:\\Users\\USER\\Desktop\\database\\account.txt";

		try {

			File file = new File(fileNm);
			FileWriter fileWrite = new FileWriter(file, false);

			for(int i=0;i< alldata.size();i++) {
				fileWrite.write(alldata.get(i)+"\n");
			}

			

			fileWrite.flush();

			fileWrite.close();

		} catch (Exception e) {

			e.printStackTrace();

		}

	}

}