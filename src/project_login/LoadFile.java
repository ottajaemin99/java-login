package project_login;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class LoadFile {
	public void LoadFile(ArrayList<String> alldata) {

		File note = new File("C:\\Users\\USER\\Desktop\\database\\account.txt");
		try {
			BufferedReader br = new BufferedReader(new FileReader(note));
			String str = br.readLine();
			while (str != null) {
				alldata.add(str);
				str = br.readLine();
			}
			//alldata.remove(alldata.size()-1);

			br.close();
		} catch (NullPointerException e) { // null이 있을 경우
			e.getStackTrace();
		} catch (FileNotFoundException e) { // 파일을 찾을 수 없는 경우
			e.getStackTrace();
		} catch (IOException e) { // 파일 읽기 중 에러가 발생한 경우
			e.getStackTrace();
		}
		
		System.out.println("repair:"+alldata.size()); 

		for (int i = 0; i < alldata.size(); i++) { // 저장된 Array의 크기만큼 루프
			System.out.println("repair:"+alldata.get(i)); // 순서대로 출력
		}
	}
}
