package com.test.transaction.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.test.transaction.model.Transaction;

//@Service("accessToFile")
@Repository
public class AccessToFileImpl implements AccessToFile{
	private static final String fileName = "transaction.dat";
	private static final Logger LOGGER = LoggerFactory.getLogger(AccessToFile.class);
	
public  List<Transaction> readFile() throws FileNotFoundException, IOException {
		
		List<Transaction> transRec = new ArrayList<>();
		Transaction trans = null;
		
		try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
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
	
	public  String storeTransactionToFile(Transaction trans) {
		String result= "";
	try {
		   
		String content = TransactionUtils.getFormattedLine(trans);

		String userDirectory = System.getProperty("user.dir");
		LOGGER.debug("userDirectory: "+userDirectory);

		File newFile = new File(userDirectory + File.separator + fileName);

        if (!newFile.exists()) {
        	newFile.createNewFile();
        }
        
        FileWriter fw = new FileWriter(newFile.getAbsoluteFile(), true);
        fw.append(content);
        fw.close();

       
        result= "Success";

    } catch (IOException e) {
    	LOGGER.error("AccessToFile::storeTransactionToFile: "+ e.getMessage());
        return e.getMessage();
    }
	
	return result;

}
	
	
	public  Transaction readRandomLine() throws IOException {

		Transaction tr = null;

		List<String> allFile = Files.readAllLines(Paths.get(fileName));
		if (allFile != null && !allFile.isEmpty()) {
			int lines = allFile.size();
			int randomNumber = TransactionUtils.getRandomLine(0, lines);

			String randomLine = Files.readAllLines(Paths.get(fileName)).get(randomNumber);

			String[] rLine = randomLine.split(",");

			// records.add(Arrays.asList(values));
			tr = new Transaction();
			tr.setTransaction_id(rLine[0]);
			tr.setUser_id(rLine[1]);
			tr.setDate(LocalDate.parse(rLine[2]));
			tr.setDescription(rLine[3]);
			tr.setAmount(new BigDecimal(rLine[4]));
		}

		return tr;
	}


}
