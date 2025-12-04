package arbreLexico.v2;


public class Marque extends NoeudAbstrait {

	public Marque(NoeudAbstrait frere) {
		super(frere);
	}

	// NoeudVideの恩恵　NoeudVideだった場合は勝手に対処される
	@Override
	public boolean contient(String s) {
		return s.isEmpty() || frere.contient(s);
	}

	// NoeudVideの恩恵　NoeudVideだった場合は(==null)で分岐しなくても勝手に対処される
	@Override
	public boolean prefixe(String s) {
		if (s.isEmpty())
			return true;
		return frere.prefixe(s);
	}

	@Override
	public int nbMots() {
		return 1 + frere.nbMots();
	}

	
	//frere==nullの場合つまり　NoeudAbstrait n = new Marque(null);で新しく作って
	// お尻から逆順に積んで・・・というのはNoeudVideクラスで定義されている。
	@Override
	public NoeudAbstrait ajout(String s) throws ModificationImpossibleException {
		if (s.isEmpty())
			throw new ModificationImpossibleException("ajout impossible");
		frere = frere.ajout(s);
		return this;
	}

	
	@Override
	public NoeudAbstrait suppr(String s) throws ModificationImpossibleException {
		if (s.isEmpty())
			return frere;
		frere = frere.suppr(s);
		return this;
	}

	@Override
	public String toString(String s) {
		return s + '\n' + frere.toString(s);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	
	
}
