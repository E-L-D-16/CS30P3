package SkillBuilders;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class MyFile_part2of2 {

	private JFrame frame;
    private static final String  FILE_PATH = "C:\\Users\\1100075916\\git\\CS30P3\\Chapter11\\src\\SkillBuilders\\ZZZ.txt";
	private File textFile;
	
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MyFile_part2of2 window = new MyFile_part2of2();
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
	public MyFile_part2of2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize()
	{
		textFile = new File(FILE_PATH);
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 434, 10);
		frame.getContentPane().add(panel);
		
		JLabel disp = new JLabel("");
		disp.setBounds(80, 33, 235, 93);
		frame.getContentPane().add(disp);
		
		JButton btnNewButton = new JButton("Keep file");
		btnNewButton.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) 
			{
				if(textFile.exists()) {
					disp.setText("The File already exists.");	
				}
				
				else {
					  try 
					  {	
						  if(textFile.createNewFile()) {
							 disp.setText("The file is CREATED!") ;
					  }
						  else 
					  {
						  disp.setText("The file could not be created !") ;
						  }	  
				     }
				catch(IOException ex) 
				     {
					disp.setText("Error: " + ex.getMessage());
			  System.err.println("IOException: " + ex.getMessage() );
				     }
					  
				
				
				
			}}
		});
		btnNewButton.setBounds(43, 160, 159, 72);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnDeleteFile = new JButton("Delete File");
		btnDeleteFile.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) 
			{
				if(textFile.delete()) 
				{
					disp.setText("The file has been deleted. ");
					}
					else 
					{
						disp.setText("Failed to delete the File. ");
					}
				}
				
				
				
			
		});
		btnDeleteFile.setBounds(212, 160, 176, 72);
		frame.getContentPane().add(btnDeleteFile);
	}
}
