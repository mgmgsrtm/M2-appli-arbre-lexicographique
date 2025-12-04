package arbreLexico.v2;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable; //aspectのために追加

public privileged aspect Serialisation {
	    // ArbreLexicographique クラスに Serializable インターフェースを実装させる
	    declare parents: ArbreLexicographique implements Serializable;
	    declare parents: NoeudAbstrait implements Serializable;

	    
	    
	    // シリアライズ処理の前後にログを出力するアドバイス
	    pointcut serialisation(): call(void java.io.ObjectOutputStream.writeObject(Object));
	    before(): serialisation() {
	        System.out.println("serialisation begins...");
	    }
	    after(): serialisation() {
	        System.out.println("serialisation done.");
	    }
	    
	    //sauve
	    public void ArbreLexicographique.sauve(String nomFichier) {
	    	try {
	    		FileOutputStream output = new FileOutputStream(nomFichier);
	    		BufferedOutputStream b = new BufferedOutputStream(output);
	    		ObjectOutputStream out = new ObjectOutputStream(b) ;
	            out.writeObject(this); // this は ArbreLexicographique インスタンス
	            out.flush();
	            out.close();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	    
	    
	    //charge
	    public void ArbreLexicographique.charge(String nomFichier) {
	    	try {
	    		FileInputStream input = new FileInputStream(nomFichier);
	    		ObjectInputStream in = new ObjectInputStream(input);
	        	//readObject() メソッドは、シリアライズされたオブジェクトを読み込み、Object 型として返し それをキャスト
	            ArbreLexicographique arbreCharge = (ArbreLexicographique) in.readObject();
		    	this.entree = arbreCharge.entree;  //シリアライズされた内容を現在のオブジェクトに反映
		    	in.close();
	        } catch (IOException | ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	    }
	}