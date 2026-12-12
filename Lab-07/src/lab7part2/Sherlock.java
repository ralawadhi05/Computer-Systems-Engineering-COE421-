package lab7part2;
import java.io.*;
public class Sherlock {
    private String name;
    private int age;
    private String landmark;
    private double latitude;
    private double longitude;

    public Sherlock(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public Sherlock(String name, int age, String landmark, double latitude, double longitude) {
        this.name = name;
        this.age = age;
        this.landmark = landmark;
        this.latitude = latitude;
        this.longitude = longitude;
    }
    public void sleep(byte[] data) throws IOException {
        FileOutputStream fout = new FileOutputStream("SavedFile.txt");
        BufferedOutputStream bout = new BufferedOutputStream(fout);
        bout.write(data);
        bout.flush();
        bout.close();
        fout.close();
    }
    public void wake() throws IOException {
        FileInputStream fin = new FileInputStream("SavedFile.txt");
        BufferedInputStream bin = new BufferedInputStream(fin);
        int i;
        while ((i = bin.read()) != -1) {
            System.out.print((char) i);
        }
        bin.close();
        fin.close();
    }
    public String toString() {
        return "Name: " + name + "\n"
            + "Age: " + age + "\n"
            + "Landmark: " + landmark + "\n"
            + "Latitude: " + latitude + "\n"
            + "Longitude: " + longitude;
    }
    public void saveInfo() throws IOException {
        FileOutputStream fout = new FileOutputStream("sherlockBytes.txt");
        DataOutputStream data = new DataOutputStream(fout);
        byte[] b = toString().getBytes();
        data.write(b);
        data.flush();
        data.close();
        fout.close();
    }
    public void savePrim() throws IOException {
        FileOutputStream fout = new FileOutputStream("Sherlock.txt");
        DataOutputStream data = new DataOutputStream(fout);
        data.writeUTF(name);
        data.writeInt(age);
        data.writeUTF(landmark);
        data.writeDouble(latitude);
        data.writeDouble(longitude);
        data.flush();
        data.close();
        fout.close();
    }
    public void loadInfo() throws IOException {
        FileInputStream fin = new FileInputStream("sherlockBytes.txt");
        DataInputStream inst = new DataInputStream(fin);
        int i;
        while ((i = inst.read()) != -1) {
            System.out.print((char) i);
        }
        System.out.println();
        inst.close();
        fin.close();
    }
    public void loadPrim() throws IOException {
        FileInputStream fin = new FileInputStream("Sherlock.txt");
        DataInputStream inst = new DataInputStream(fin);
        String n = inst.readUTF();
        int a = inst.readInt();
        String l = inst.readUTF();
        double lat = inst.readDouble();
        double lon = inst.readDouble();
        System.out.println(n);
        System.out.println(a);
        System.out.println(l);
        System.out.println(lat);
        System.out.println(lon);
        inst.close();
        fin.close();
    }
}
