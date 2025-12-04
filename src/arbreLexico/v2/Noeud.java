package arbreLexico.v2;

public class Noeud extends NoeudAbstrait {
	private char valeur;
	private NoeudAbstrait fils;

	//NoeudVodeを使う
	public Noeud(NoeudAbstrait frere, NoeudAbstrait fils, char valeur) {
		super(frere);
		if (fils == null || (fils instanceof NoeudVide))
			throw new IllegalArgumentException("pas de fils null");
		this.fils = fils;
		this.valeur = valeur;
	}

	//NoeudVodeを使う
	@Override
	public boolean contient(String s) {
		if (s.isEmpty())
			return false;
		char c = s.charAt(0);
		if (c < valeur)
			return false;
		if (c == valeur)
			return fils.contient(s.substring(1));
		return frere.contient(s);
	}

	//NoeudVodeを使う
	@Override
	public boolean prefixe(String s) {
		if (s.isEmpty())
			return true;
		char c = s.charAt(0);
		if (c < valeur)
			return false;
		if (c == valeur)
			return fils.prefixe(s.substring(1));
		return frere.prefixe(s);
	}

	//NoeudVodeを使う
	@Override
	public int nbMots() {
		return fils.nbMots() + frere.nbMots();
	}

	//NoeudVodeを使う
	@Override
	public NoeudAbstrait ajout(String s) throws ModificationImpossibleException {
		if (s.isEmpty()) {
			Marque m = new Marque(this);
			return m;
		}
		char c = s.charAt(0);
		if (c < valeur) {
			NoeudAbstrait n = new NoeudVide().ajout(s);
			n.frere = this;
			return n;
		}
		if (c == valeur) {
			fils = fils.ajout(s.substring(1));
			return this;
		}
		frere = frere.ajout(s);
		return this;
	}

	//NoeudVodeを使う
	@Override
	public NoeudAbstrait suppr(String s) throws ModificationImpossibleException {
		if (s.isEmpty())
			throw new ModificationImpossibleException("suppression impossible");
		char c = s.charAt(0);
		if (c < valeur)
			throw new ModificationImpossibleException("suppression impossible");
		if (c == valeur) {
			fils = fils.suppr(s.substring(1));
			return (fils instanceof NoeudVide) ? frere : this;
		}
		frere = frere.suppr(s);
		return this;
	}

	@Override
	public String toString(String s) {
		return fils.toString(s + valeur) + frere.toString(s);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
