package exampleproject;

import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;

public class SaveBattleShips {

    public SaveBattleShips() {}

    public String saveToFile(Board board) {
        ObjectOutputStream write = null;
        try {
            write = new ObjectOutputStream (new FileOutputStream("save.txt"));

            board.saveButtonState();
            System.out.println("Board prepped");
            write.writeObject(board);
            System.out.println("File overwritten");

            System.out.println("Saved");
            return "file saved :D";
        } catch (NotSerializableException g) {
            System.out.println("NotSerializableException");

            return g.getMessage();
        }
        catch (IOException f) {
            System.out.println("IOException");
            System.out.println(f.getMessage());
            return f.getMessage();
        }
        catch (Exception e) {
            return e.getMessage();
        } finally {
            if (write != null) {
                try {
                    write.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    public Board readFromFile() {
        Board result = null;
        ObjectInputStream read = null;

        try {
            read = new ObjectInputStream (new FileInputStream("save.txt"));
            result = (Board) read.readObject();
        }
        catch (Exception e) {

        }
        finally {
            if (read != null) {
                try {
                    read.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return result;
    }
}
