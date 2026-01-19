
package bulaclac_javaswing.q3;

/**
 *
 * @author lorrainebulaclac
 */
import java.awt.*;
import java.awt.event.*;
public class BULACLAC_JavaSwingQ3 extends Frame implements ActionListener{
        Label lblStudentNo, 
        lblFullName, lblAddress;
        
        TextField txtStudentNo, 
        txtFullName, txtAddress;
        
        Button btnSave, btnClear;
        
        BULACLAC_JavaSwingQ3(){
                        
            setLayout(new GridLayout(4, 2, 10, 10));
            
            lblStudentNo = new Label("Student Number");
            lblFullName = new Label("Name");
            lblAddress = new Label("Address");
            
            txtStudentNo = new TextField(20);
            txtFullName = new TextField(20);
            txtAddress = new TextField(20);
            
            btnSave = new Button("Save");
            btnClear = new Button("Clear");
            
            //Add Components to frame
            add(lblStudentNo); add(txtStudentNo);
            add(lblFullName); add(txtFullName);
            add(lblAddress); add(txtAddress);
            add(btnSave); add(btnClear);
            
            //Frame Settings
            setTitle("Student Form");
            setSize(300, 200);
            setVisible(true);
        }
    public static void main(String[] args) {
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
