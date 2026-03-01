package gui;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class ExemplosGui {

	public static void main(String[] args)
	{
		//1. Create the frame.
		JFrame frame = new JFrame("Título da janela aqui");

		//2. Optional: What happens when the frame closes?
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		frame.setSize(205, 332);
		//frame.getContentPane().setLayout(new GridLayout(0, 3, 0, 0));
		frame.getContentPane().setLayout(new GridLayout(5, 2));
		
		JLabel lblNewLabel = new JLabel("Segundo rótulo aqui");
		frame.getContentPane().add(lblNewLabel);
		
		JLabel label = new JLabel("");
		frame.getContentPane().add(label);
		
		JLabel label_1 = new JLabel("");
		frame.getContentPane().add(label_1);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Sim");
		frame.getContentPane().add(chckbxNewCheckBox);
		
		//3. Create components and put them in the frame.
		//...create emptyLabel...
		JLabel rotulo = new JLabel("Olá mundo!");
		frame.getContentPane().add(rotulo);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel);
		
		JLabel lblNewLabel_1 = new JLabel("Escolha uma das opções:");
		panel.add(lblNewLabel_1);
		
		JButton btnNewButton_2 = new JButton("Apply");
		panel.add(btnNewButton_2);
		btnNewButton_2.setBackground(Color.BLACK);
		
		JButton btnOk = new JButton("Ok");
		panel.add(btnOk);
		
		JButton btnNewButton_1 = new JButton("Cancel");
		panel.add(btnNewButton_1);
		
		JButton btnNewButton = new JButton("Ok");
		frame.getContentPane().add(btnNewButton);
		
		JLabel label_2 = new JLabel("");
		frame.getContentPane().add(label_2);
		
		JLabel label_3 = new JLabel("");
		frame.getContentPane().add(label_3);

		//4. Size the frame.
		frame.pack();

		//5. Show it.
		frame.setVisible(true);
	}

}
