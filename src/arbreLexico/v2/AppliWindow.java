package arbreLexico.v2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JMenuItem;
import javax.swing.JTree;

public class AppliWindow {

	private JFrame frame;
	private JTextField textFielddInput;
	private JTextField textField_list;
	private JTextField textField_result;
	private ArbreLexicographique arbre;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppliWindow window = new AppliWindow();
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
	public AppliWindow() {
		arbre = new ArbreLexicographique(); 
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 516);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		JMenuBar menuBar = new JMenuBar();
		frame.setJMenuBar(menuBar);
		
		JMenu menuFichier = new JMenu("Fichier");
		menuBar.add(menuFichier);
		
		//sauve
		JMenuItem MenuItem_sauve = new JMenuItem("Sauvegarder");
		MenuItem_sauve.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				JFileChooser chooser = new JFileChooser();
		        chooser.setDialogTitle("Enregistrer l'arbre");

		        int result = chooser.showSaveDialog(frame);

		        if (result == JFileChooser.APPROVE_OPTION) {
		            String nomFichier = chooser.getSelectedFile().getAbsolutePath();

		            arbre.sauve(nomFichier);   // arbre.sauve() が呼ばれる

		            textField_result.setText("Arbre sauvegardé dans : " + nomFichier);
		        }
				//--------------------------------------
			}
		});
		menuFichier.add(MenuItem_sauve);
		
		//charge
		JMenuItem MenuItem_charge = new JMenuItem("charger");
		MenuItem_charge.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser chooser = new JFileChooser();
		        chooser.setDialogTitle("Charger un arbre");

		        int result = chooser.showOpenDialog(frame);

		        if (result == JFileChooser.APPROVE_OPTION) {
		            String nomFichier = chooser.getSelectedFile().getAbsolutePath();

		            arbre.charge(nomFichier);  // ← Aspect が tree 全体を復元

		            textField_list.setText(arbre.toString());
		            textField_result.setText("Arbre chargé depuis : " + nomFichier);
		        }
				//----------------------------------------
			}
		});
		menuFichier.add(MenuItem_charge);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_btn = new JPanel();
		panel.add(panel_btn, BorderLayout.NORTH);
		panel_btn.setLayout(new GridLayout(1, 6, 0, 0));
		
		
		//Ajout
		JButton btnAjouter = new JButton("Ajouter");
		btnAjouter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String inputText = textFielddInput.getText(); //textFielddInputに入力された内容を取得
                System.out.println("Added text: " + inputText);
                if(arbre.ajout(inputText)) {
	                textField_list.setText(arbre.toString());
	                textFielddInput.setText("");
	                textField_result.setText("OK. nb de mots:" + arbre.nbMots());
                } else {
                	textField_result.setText("addition failed");
                }
                
                System.out.println(arbre);
        		System.out.println("Nombre de mots : " + arbre.nbMots());
        		System.out.println("-------------");
			//---------------------------------
			}
		});
		panel_btn.add(btnAjouter);
		
		
		//Supprimer
		JButton btnSuppr = new JButton("Supprimer");
		btnSuppr.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e){
				String inputText = textFielddInput.getText(); //textFielddInputに入力された内容を取得
                System.out.println("Removed text: " + inputText);
                if(arbre.suppr(inputText)){
	                textField_list.setText(arbre.toString());
	                textFielddInput.setText("");
	                textField_result.setText("OK. nb de mots:" + arbre.nbMots());
                } else {
                	textField_result.setText("delete failed");
                }
                
                System.out.println(arbre);
        		System.out.println("Nombre de mots : " + arbre.nbMots());
        		System.out.println("-------------");
			//--------------------------------
			}
		});
		panel_btn.add(btnSuppr);
		
		
		//Continent
		JButton btnChercher = new JButton("Chercher");
		btnChercher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String inputText = textFielddInput.getText(); //textFielddInputに入力された内容を取得
                System.out.println("Text searched: " + inputText);
                if(arbre.contient(inputText)) {
	                textField_list.setText(arbre.toString());
	                textFielddInput.setText("");
	                textField_result.setText("OK. nb de mots:" + arbre.nbMots());
                }else{
                	textField_result.setText("contient failed");
                }
                
                System.out.println(arbre);
        		System.out.println("Nombre de mots : " + arbre.nbMots());
        		System.out.println("-------------");
			//-----------------------------------
			}
		});
		panel_btn.add(btnChercher);
		
		
		//Prefixe
		JButton btnPrefixe = new JButton("Prefixe");
		btnPrefixe.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String inputText = textFielddInput.getText(); //textFielddInputに入力された内容を取得
                System.out.println("part of the text: " + inputText);
                if (arbre.prefixe(inputText)) {
	                textField_list.setText(arbre.toString());
	                textFielddInput.setText("");
	                textField_result.setText("OK. nb de mots:" + arbre.nbMots());
                }else{
                	textField_result.setText("prefixe failed");
                }
                
                System.out.println(arbre);
        		System.out.println("Nombre de mots : " + arbre.nbMots());
        		System.out.println("-------------");
			//------------------------------------
			}
		});
		panel_btn.add(btnPrefixe);
		
		JLabel lblNewLabel = new JLabel("Quoi?");
		panel_btn.add(lblNewLabel);
		
		
		//入力エリア
		textFielddInput = new JTextField();
		panel_btn.add(textFielddInput);
		textFielddInput.setColumns(10);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		panel.add(tabbedPane, BorderLayout.CENTER);
		
		JTree tree = new JTree();
		arbre.setVue(tree); 
		tabbedPane.addTab("Tree", null, tree, null);
		
		textField_list = new JTextField();
		tabbedPane.addTab("List", null, textField_list, null);
		textField_list.setColumns(10);
		
		textField_result = new JTextField();
		panel.add(textField_result, BorderLayout.SOUTH);
		textField_result.setColumns(10);
		
		System.out.println(arbre);
		System.out.println("Nombre de mots : " + arbre.nbMots());
		System.out.println("-------------");
	}

}
