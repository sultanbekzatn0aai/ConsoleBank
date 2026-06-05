import java.io.*;
public class Storage {

    private String filename;
    public Storage(String filename){
        this.filename = filename;
    }

    public void save(Bank bank) throws Exception {
        FileOutputStream fos = new FileOutputStream(filename);
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(bank);
        oos.close();

        System.out.println("Данные сохранены в файл: " + filename);
    }

        public Bank load() throws Exception{
            FileInputStream fis = new FileInputStream(filename);
            ObjectInputStream ois = new ObjectInputStream(fis);

            Bank bank = (Bank) ois.readObject();
            ois.close();

            System.out.println("Данные загружены из файла: " + filename);
            return bank;
        }

        public boolean fileExists(){
            File file = new File(filename);
            return file.exists();
        }
}
