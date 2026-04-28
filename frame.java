package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entity.*;
import FileIO.*;

public class frame extends JFrame implements ActionListener
{
	Font font15 = new Font("Consoles",Font.BOLD,15);
	Font font30 = new Font("Consoles",Font.BOLD,30);
	
	JLabel logo, title;
	JLabel doctorLabel, patientLabel, ageLabel, phn1Label, phn2Label, dateLabel, timeLabel;
	JTextField patientTextField, ageTextField, phn1TextField, phn2TextField, dateTextField, timeTextField;
	JComboBox<String> doctorComboBox;
	JButton saveBtn;
	JTextArea outputDisplay;
	
	Appointment[] appointment = new Appointment[100];
	
	public frame()
	{
		super("Doctor Appointment System");
		this.setSize(800,600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setLayout(null);
		
		FileIO.loadFromFile(appointment);
		
		logo = new JLabel(new ImageIcon("./Images/logo.jpg"));
		logo.setBounds(10,10, 100, 100);
		this.add(logo);
		
		title = createLabel(130, 30, 450, 40, "Doctor Appointment System");
		title.setFont(font30);
		
		doctorLabel = createLabel(130, 130, 60, 30, "Doctor: ");
		
		String[] doctors = {"Dr. Ali", "Dr. Khan", "Dr. Smith", "Dr. Johnson"};
		doctorComboBox = new JComboBox<>(doctors);
		doctorComboBox.setBounds(200, 130, 100, 30);
		//doctorComboBox.setBackground(Color.WHITE);
        this.add(doctorComboBox);
		
		patientLabel = createLabel(130, 170, 60, 30, "Patient: ");
		patientTextField = createTextField(200, 170, 100, 30, "");
		
		ageLabel = createLabel(130, 210, 60, 30, "Age: ");
		ageTextField = createTextField(200, 210, 100, 30, "");
		
		phn1Label = createLabel(130, 250, 60, 30, "Phn1: ");
		phn1TextField = createTextField(200, 250, 100, 30, "");
		
		phn2Label = createLabel(130, 290, 60, 30, "Phn2: ");
		phn2TextField = createTextField(200, 290, 100, 30, "");
		
		dateLabel = createLabel(130, 330, 60, 30, "Date: ");
		dateTextField = createTextField(200, 330, 100, 30, "");
		
		timeLabel = createLabel(130, 370, 60, 30, "Time: ");
		timeTextField = createTextField(200, 370, 100, 30, "");
		
		outputDisplay = new JTextArea();
		outputDisplay.setFont(font15);
		outputDisplay.setText(defaultOutput());
		// outputDisplay.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(outputDisplay);
		scrollPane.setBounds(350, 130, 300, 265);
		this.add(scrollPane);
		
		saveBtn = createButton(450, 410, 100, 30, "Save");
		
		this.setVisible(true);
	}
	
	JLabel createLabel(int x,int y, int w, int h,String text){
		JLabel c = new JLabel(text);
		c.setBounds(x,y,w,h);
		c.setFont(font15);
		c.setOpaque(true);
		// c.setBackground(Color.GRAY);
		c.setForeground(Color.BLACK);
		this.add(c);
		return c;
	}
	
	JTextField createTextField(int x,int y, int w, int h,String text){
		JTextField c = new JTextField(text);
		c.setBounds(x,y,w,h);
		c.setFont(font15);
		c.addActionListener(this);
		this.add(c);
		return c;
	}
	
	JButton createButton(int x,int y, int w, int h,String text){
		JButton c = new JButton(text);
		c.setBounds(x,y,w,h);
		c.setFont(font15);
		c.setBackground(new Color(66, 245, 179));
		//c.setForeground(Color.WHITE);
		c.addActionListener(this);
		this.add(c);
		return c;
	}
	
	public String defaultOutput()
	{
		String data = 
		"=================================" +"\n"+
		"Appoinment Details" +"\n"+
		"=================================" +"\n";
		
		for(int i=0; i<appointment.length; i++)
		{
			if(appointment[i] == null)
			{
				break;
			}
			
			else
			{
				data += appointment[i].display() +
						"=================================" +"\n";
			}
		}
		
		return data;
	}
	
	@Override
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource() == saveBtn)
		{
			String inputDoctor = (String)doctorComboBox.getSelectedItem();
			String inputPatient = patientTextField.getText();
			String inputAge = ageTextField.getText();
			String inputPhn1 = phn1TextField.getText();
			String inputPhn2 = phn2TextField.getText();
			String inputDate = dateTextField.getText();
			String inputTime = timeTextField.getText();
			
			if(	!inputPatient.isEmpty()  &&
				!inputAge.isEmpty()  &&
				!inputPhn1.isEmpty()  &&
				!inputPhn2.isEmpty()  &&
				!inputDate.isEmpty()  &&
				!inputTime.isEmpty())
			{
				for(int i=0; i<appointment.length; i++)
				{
					if(appointment[i] == null)
					{
						appointment[i] = new Appointment(inputDoctor, inputPatient, inputAge, inputPhn1, inputPhn2, inputDate, inputTime);
						break;
					}
				}
				
				FileIO.saveChangesInFile(appointment);
				outputDisplay.setText(defaultOutput());
				
				patientTextField.setText("");
				ageTextField.setText("");
				phn1TextField.setText("");
				phn2TextField.setText("");
				dateTextField.setText("");
				timeTextField.setText("");
				
				JOptionPane.showMessageDialog(this, "Appoinment Saved!", "Saved", JOptionPane.INFORMATION_MESSAGE);
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Input All Info!","Warning",JOptionPane.WARNING_MESSAGE);
			}
		}
	}
}