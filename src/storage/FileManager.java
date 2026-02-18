package storage;

import model.Account;

import java.io.*;
import java.util.*;

public class FileManager {

    private static final String FILE_PATH = "data/bank.txt";

    public static void saveAccounts(List<Account> accounts) throws IOException {

        File file = new File(FILE_PATH);
        file.getParentFile().mkdirs(); // create folder if not exists

        BufferedWriter writer = new BufferedWriter(new FileWriter(file));

        for (Account acc : accounts) {
            writer.write(acc.toFileString());
            writer.newLine();
        }

        writer.close();
    }

    public static List<Account> loadAccounts() throws IOException {

        List<Account> accounts = new ArrayList<>();

        File file = new File(FILE_PATH);
        if (!file.exists()) return accounts;

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length < 16) continue;  // skip corrupted lines

            Account acc = new Account(
                    Integer.parseInt(data[0]),  // accountNumber
                    data[1],                   // name
                    data[2],                   // dob
                    data[3],                   // gender
                    data[4],                   // mobile
                    data[5],                   // email
                    data[6],                   // address
                    data[7],                   // aadhaar
                    data[8],                   // pan
                    data[9],                   // accountType
                    Double.parseDouble(data[10]), // balance
                    data[11],                  // username
                    data[12],                  // passwordHash
                    data[13],                  // pin
                    data[14],                  // question
                    data[15]                   // answer
            );

            accounts.add(acc);
        }

        reader.close();
        return accounts;
    }
}
