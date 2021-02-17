package com.test.transaction.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.test.transaction.model.Transaction;

public class AccessToFile {
	

	public static List<Transaction> readFile() throws FileNotFoundException, IOException {
		
		List<Transaction> transRec = new ArrayList<>();
		Transaction trans = null;
		
		try (BufferedReader br = new BufferedReader(new FileReader("transaction.dat"))) {
		    String line;
		    while ((line = br.readLine()) != null) {
		    	
		        String[] values = line.split(",");
		       // records.add(Arrays.asList(values));
		        trans = new Transaction();
		        trans.setTransaction_id(values[0]);
		        trans.setUser_id(values[1]);
		        trans.setDate( LocalDate.parse(values[2]));
		        trans.setDescription(values[3]); 
		        trans.setAmount(new BigDecimal(values[4]));
		        
		        transRec.add(trans);
		    }
		}
		
		return transRec;
	}
	
	public static String storeToFile(Transaction trans) {
	try {
		   
		String content = trans.getTransaction_id() + "," + trans.getUser_id() + "," + trans.getDate()
		+ ","+trans.getDescription() + ","+ trans.getAmount() +System.getProperty("line.separator");

		String userDirectory = System.getProperty("user.dir");
		System.out.println("userDirectory# " +userDirectory);

		File newFile = new File(userDirectory + File.separator + "transaction.dat");

        if (!newFile.exists()) {
        	newFile.createNewFile();
        }
        
        FileWriter fw = new FileWriter(newFile.getAbsoluteFile(), true);
        fw.append(content);
        fw.close();

        return "done";

    } catch (IOException e) {
    	System.out.println(e.getMessage());
        return e.getMessage();
    }

}


}
