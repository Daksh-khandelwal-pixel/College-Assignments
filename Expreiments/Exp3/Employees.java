// Employee.java
import java.io.*;

class Employee {
    String ename;
    int eno;
    double basic, TA, DA, HRA;

    // i) setData() – input using BufferedReader
    void setData() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Name: ");  ename = br.readLine();
        System.out.print("ENo: ");   eno   = Integer.parseInt(br.readLine());
        System.out.print("Basic: "); basic  = Double.parseDouble(br.readLine());
        TA  = 0.10 * basic;  // 10% of basic
        DA  = 0.50 * basic;  // 50% of basic
        HRA = 0.20 * basic;  // 20% of basic
    }

    // ii) grossSal() – calculate gross salary
    int grossSal() { return (int)(basic + TA + DA + HRA); }

    // iii) show() – display values
    void show() {
        System.out.println("Name: " + ename + " | ENo: " + eno + " | Gross: " + grossSal());
    }

    public static void main(String[] args) throws IOException {
        Employee e = new Employee();
        e.setData();
        e.show();
    }
}
