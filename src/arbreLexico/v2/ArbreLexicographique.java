package arbreLexico.v2;

import javax.swing.JTree;

public class ArbreLexicographique
{
	private NoeudAbstrait entree;

	public ArbreLexicographique() {
		entree = new NoeudVide();
	}

	public boolean contient(String s) {
		return entree.contient(s);
	}

	public boolean prefixe(String s) {
		return entree.prefixe(s);
	}

	public int nbMots() {
		return entree.nbMots();
	}

	
	
	//「木が空のときどうするか？」を ArbreLexicographique が判断する必要がなくなった。
	//その仕事は NoeudVide が全部やってくれる。
	
	public boolean ajout(String s) {
		try {
			entree = entree.ajout(s);
		} catch (ModificationImpossibleException mie) {
			return false;
		}
		return true;
	}

	
	//entreeが空だった場合、catchに入ってreturn　faleseになる。
	//ユーザー視点では：
    //「木が空で削除できなかった → false」
	//例外は隠されているので見えない 外部には例外は出ず、false だけが返る。 adapterの役割
	public boolean suppr(String s) {
		try {
			entree = entree.suppr(s);
		} catch (ModificationImpossibleException mie) {
			return false;
		}
		return true;
	}

	public String toString() {
		return entree.toString("");
	}

	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArbreLexicographique arbre = new ArbreLexicographique();
		System.out.println(arbre.ajout("crash"));
		System.out.println(arbre.ajout("aile"));
		System.out.println(arbre.ajout("pilote"));
		System.out.println(arbre.ajout("piloter"));
		System.out.println(arbre.ajout("crash"));
		System.out.println(arbre.ajout("h�lice"));
		System.out.println(arbre.ajout("pilote"));
		System.out.println(arbre.ajout("cockpit"));
		System.out.println(arbre.ajout("piston"));
		System.out.println("-------------");
		System.out.println(arbre);
		System.out.println("-------------");
		System.out.println("Nombre de mots : " + arbre.nbMots());
		System.out.println("aile ? " + arbre.contient("aile"));
		System.out.println("piston ? " + arbre.contient("piston"));
		System.out.println("voilier ? " + arbre.contient("voilier"));
		System.out.println("pr�fixe test ? " + arbre.prefixe("test"));
		System.out.println("pr�fixe pi ? " + arbre.prefixe("pi"));
		System.out.println("pr�fixe pil ? " + arbre.prefixe("pil"));
		System.out.println("suppression de pilote --> " + arbre.suppr("pilote"));
		System.out.println("suppression de piston --> " + arbre.suppr("piston"));
		System.out.println("suppression de piston --> " + arbre.suppr("piston"));
		System.out.println("suppression de soulier --> " + arbre.suppr("soulier"));		
		System.out.println("-------------");
		System.out.println(arbre);
		System.out.println("-------------");

	}

	public void charge(String nomFichier) {
		// TODO Auto-generated method stub
		
	}

	public void sauve(String nomFichier) {
		// TODO Auto-generated method stub
		
	}

	public void setVue(JTree tree) {
		// TODO Auto-generated method stub
		
	}

	
	
	

}
