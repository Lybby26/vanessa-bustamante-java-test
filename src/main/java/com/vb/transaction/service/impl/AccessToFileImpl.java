package com.vb.transaction.service.impl;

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

import com.vb.transaction.model.Transaction;
import com.vb.transaction.service.AccessToFile;
import com.vb.transaction.utils.TransactionUtils;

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
			if (values.length > 0) {
				// records.add(Arrays.asList(values));
				trans = new Transaction();
				trans.setTransaction_id(values[0]);
				trans.setUser_id(values.length >= 2 ? values[1] : "");
				trans.setDate(values.length >= 3 && !values[2].isEmpty() ? LocalDate.parse(values[2]) : null);
				trans.setDescription(values.length >= 4 ? values[3] : "");
				trans.setAmount(values.length >= 5 && !values[4].isEmpty()? new BigDecimal(values[4]) : new BigDecimal(0));

				transRec.add(trans);
			}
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

			String randomLine = allFile.get(randomNumber);

			String[] rLine = randomLine.split(",");
			if (rLine.length > 0) {

			// records.add(Arrays.asList(values));
			tr = new Transaction();
			tr.setTransaction_id(rLine[0]);
			tr.setUser_id(rLine.length >= 2 ?rLine[1]:"");
			tr.setDate(rLine.length >= 3 && !rLine[2].isEmpty()?LocalDate.parse(rLine[2]):null);
			tr.setDescription(rLine.length >= 4 ?rLine[3]:"");
			tr.setAmount(rLine.length >= 5 && !rLine[4].isEmpty()?new BigDecimal(rLine[4]): new BigDecimal(0));
			}
		}

		return tr;
	}


}
