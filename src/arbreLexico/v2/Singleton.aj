package arbreLexico.v2;

public aspect Singleton {
	
	//NoeudVide クラスの唯一のインスタンス（unique）を定義
	private static NoeudVide NoeudVide.unique = new NoeudVide();
	
	//NoeudVide の新しいインスタンスが生成されるタイミングをキャッチ
	private pointcut appelNouveauVide() : call(public NoeudVide.new()) && !(within(Singleton)); 
	//call(public NoeudVide.new()) は NoeudVide のコンストラクタが呼び出されたときにマッチ
	//Singleton アスペクトの中で生成されたインスタンスを除外するための条件
	
	
	//NoeudVide のインスタンスを作成しようとしたときに、アスペクトが介入
	NoeudVide around() : appelNouveauVide() {
		System.out.println("======================= point de jonction !!");
		return NoeudVide.unique; //アドバイスの中で NoeudVide.unique を返す
		//新しいインスタンスを作らずに、常に同じインスタンスを返す
	}
	
}
