package Mastery;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane; 
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;
import java.text.NumberFormat;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;
import java.awt.SystemColor;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.UIManager;


public class StudentSemesterAverage {

	private JFrame frame;
	private JTextField stuname;
	private JTextField grdlvl;
	private JTextField semnum;
	private JTextField grd1;
	private JTextField grd2;
	private JTextField grd3;
	private JTextField grd4;
	private static final String FILE_NAME = "Grade.txt";
	private File dataFile = new File(FILE_NAME);

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					StudentSemesterAverage window = new StudentSemesterAverage();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public StudentSemesterAverage() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
		DecimalFormat decimalFormatter = new DecimalFormat("0.#");
		
		NumberFormat percent = NumberFormat.getPercentInstance();
		
		frame = new JFrame();
		frame.setBounds(100, 100, 554, 624);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 538, 574);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Student Name:");
		lblNewLabel.setForeground(new Color(255, 51, 204));
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		lblNewLabel.setBounds(10, 11, 142, 25);
		panel.add(lblNewLabel);
		
		JLabel lblGradeLevel = new JLabel("Grade Level:");
		lblGradeLevel.setForeground(new Color(255, 153, 204));
		lblGradeLevel.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblGradeLevel.setBounds(10, 47, 142, 25);
		panel.add(lblGradeLevel);
		
		JLabel lblSemesterNumber = new JLabel("Semester Number:");
		lblSemesterNumber.setForeground(new Color(255, 51, 204));
		lblSemesterNumber.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblSemesterNumber.setBounds(10, 79, 142, 25);
		panel.add(lblSemesterNumber);
		
		JLabel lblGrade = new JLabel("Grade 1:");
		lblGrade.setForeground(new Color(255, 153, 204));
		lblGrade.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblGrade.setBounds(10, 115, 142, 25);
		panel.add(lblGrade);
		
		JLabel lblGrade_5 = new JLabel("Grade 2:");
		lblGrade_5.setForeground(new Color(255, 51, 204));
		lblGrade_5.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblGrade_5.setBounds(10, 151, 142, 25);
		panel.add(lblGrade_5);
		
		JLabel lblGrade_1 = new JLabel("Grade 3:");
		lblGrade_1.setForeground(new Color(255, 153, 204));
		lblGrade_1.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblGrade_1.setBounds(10, 187, 142, 25);
		panel.add(lblGrade_1);
		
		JLabel lblGrade_2 = new JLabel("Grade 4:");
		lblGrade_2.setForeground(new Color(255, 51, 204));
		lblGrade_2.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblGrade_2.setBounds(10, 223, 142, 25);
		panel.add(lblGrade_2);
		
		JLabel lblAverage = new JLabel("Average:");
		lblAverage.setForeground(new Color(255, 153, 204));
		lblAverage.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblAverage.setBounds(10, 259, 64, 25);
		panel.add(lblAverage);
		
		stuname = new JTextField();
		stuname.setBorder(new CompoundBorder(new LineBorder(new Color(255, 51, 204), 2), null));
		stuname.setBounds(162, 11, 366, 27);
		panel.add(stuname);
		stuname.setColumns(10);
		
		grdlvl = new JTextField();
		grdlvl.setBorder(new LineBorder(new Color(255, 153, 204), 2));
		grdlvl.setColumns(10);
		grdlvl.setBounds(162, 43, 366, 29);
		panel.add(grdlvl);
		
		semnum = new JTextField();
		semnum.setBorder(new LineBorder(new Color(255, 51, 204), 2));
		semnum.setColumns(10);
		semnum.setBounds(162, 79, 366, 27);
		panel.add(semnum);
		
		grd1 = new JTextField();
		grd1.setBorder(new LineBorder(new Color(255, 153, 204), 2));
		grd1.setColumns(10);
		grd1.setBounds(162, 115, 366, 29);
		panel.add(grd1);
		
		grd2 = new JTextField();
		grd2.setBorder(new LineBorder(new Color(255, 51, 204), 2));
		grd2.setColumns(10);
		grd2.setBounds(162, 151, 366, 29);
		panel.add(grd2);
		
		grd3 = new JTextField();
		grd3.setBorder(new LineBorder(new Color(255, 153, 204), 2));
		grd3.setColumns(10);
		grd3.setBounds(162, 187, 366, 27);
		panel.add(grd3);
		
		grd4 = new JTextField();
		grd4.setBorder(new LineBorder(new Color(255, 51, 204), 2));
		grd4.setColumns(10);
		grd4.setBounds(162, 223, 366, 29);
		panel.add(grd4);
		
		JLabel avg = new JLabel("");
		avg.setBackground(SystemColor.control);
		avg.setFont(new Font("Tahoma", Font.PLAIN, 15));
		avg.setBounds(84, 259, 64, 25);
		panel.add(avg);
		
		JTextArea dis = new JTextArea();
		dis.setBackground(new Color(254, 237, 245));
		dis.setBounds(20, 295, 495, 209);
		panel.add(dis);
		
		JButton savebtn = new JButton("Save To File");
		savebtn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		savebtn.setBorder(UIManager.getBorder("CheckBox.border"));
		savebtn.setForeground(new Color(255, 255, 255));
		savebtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			{/* Read input values */
				
				String studentname = stuname.getText().trim();
				String gradelevel = grdlvl.getText().trim();
				String semesternum = semnum.getText().trim();
				
				

				String grade1 = grd1.getText().trim();
				String grade2 = grd2.getText().trim();
				String grade3 = grd3.getText().trim();
				String grade4 = grd4.getText().trim();

				/* check if user left any fields empty */
				if (studentname.isEmpty() ||gradelevel.isEmpty() || semesternum.isEmpty() || grade1.isEmpty() || grade2.isEmpty() 
					|| grade3.isEmpty()|| grade4.isEmpty())
				{
					JOptionPane.showMessageDialog(null, "1 or More Fields are Empty, Please enter a value",
							"Input Error", JOptionPane.WARNING_MESSAGE);
				}

				try
				{
					/* find average */
					double avgGrade = ((Double.parseDouble(grade1)) 
							+ (Double.parseDouble(grade2)) 
							+ (Double.parseDouble(grade3)) 
							+ (Double.parseDouble(grade4))) / 4;

					
					avg.setText(decimalFormatter.format(avgGrade) + "%");

					/* Prepare file writing */
					StringBuilder studentData = new StringBuilder();
					FileWriter out = new FileWriter(dataFile, true);
					BufferedWriter writeFile = new BufferedWriter(out);

					double grd1 = Double.parseDouble(grade1);
					double grd2 = Double.parseDouble(grade2);
					double grd3 = Double.parseDouble(grade3);
					double grd4 = Double.parseDouble(grade4);

					studentData.append("Name: ").append(studentname);
					studentData.append(" Grade Level: ");
					studentData.append(gradelevel).append(" Semester: ");
					studentData.append(semesternum);
					studentData.append(" Grades: ");
					studentData.append(decimalFormatter.format(grd1)).append("%, ");
					studentData.append(decimalFormatter.format(grd2)).append("%, ");
					studentData.append(decimalFormatter.format(grd3)).append("%, ");
					studentData.append(decimalFormatter.format(grd4)).append("%, ");
					studentData.append(" Average: ").append(decimalFormatter.format(avgGrade)).append("%");

					writeFile.write(studentData.toString());
					writeFile.newLine();

					writeFile.close();
					out.close();

					JOptionPane.showMessageDialog(null, "Data saved to file " + FILE_NAME,
							"Message", JOptionPane.INFORMATION_MESSAGE);

					dis.setText("Press 'Display File Contents' to read data of file " + FILE_NAME);

				}
				catch (IOException err)
				{
					JOptionPane.showMessageDialog(null, "File could not be created\n" + err.getMessage(),
							"File Error", JOptionPane.ERROR_MESSAGE);
				}
				catch (NumberFormatException err)
				{
					JOptionPane.showMessageDialog(null, "Please enter valid numbers for grades",
							"Input Error", JOptionPane.ERROR_MESSAGE);
				}

			}
		
			
		});
		
		savebtn.setBackground(new Color(255, 204, 204));
		savebtn.setBounds(10, 526, 131, 37);
		panel.add(savebtn);
		
		JButton showbtn = new JButton("Display File Content");
		showbtn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		showbtn.setBorder(UIManager.getBorder("CheckBox.border"));
		showbtn.setForeground(new Color(255, 255, 255));
		showbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			{
			dis.setText(null);
			
			try 
			{
				FileReader in = new FileReader(dataFile);
				BufferedReader readFile = new BufferedReader(in);

				String line;
				StringBuilder output = new StringBuilder();
				
				while ((line = readFile.readLine()) != null)
				{
					output.append(line).append("\n");
				}
				readFile.close();
				in.close();

				dis.setText(output.toString());
			}
			
			catch (FileNotFoundException err)
			{
				JOptionPane.showMessageDialog(null, "File could not be found!\n" + err.getMessage(),
						"File Error", JOptionPane.ERROR_MESSAGE);
			}
			catch (IOException err)
			{
				JOptionPane.showMessageDialog(null, "Error reading file:\n" + err.getMessage(),
						"File Error", JOptionPane.ERROR_MESSAGE);
			}
			}
		});
		showbtn.setBackground(new Color(255, 204, 204));
		showbtn.setBounds(186, 526, 159, 37);
		panel.add(showbtn);
		
		JButton btnClearFile = new JButton("Clear File");
		btnClearFile.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		btnClearFile.setBorder(UIManager.getBorder("CheckBox.border"));
		btnClearFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			{
				try {
					FileOutputStream fos = new FileOutputStream(dataFile);
				} catch (FileNotFoundException e1) {
					
					e1.printStackTrace();
				}
			}
		});
		btnClearFile.setForeground(Color.WHITE);
		btnClearFile.setBackground(new Color(255, 204, 204));
		btnClearFile.setBounds(386, 526, 142, 37);
		panel.add(btnClearFile);
	}

}