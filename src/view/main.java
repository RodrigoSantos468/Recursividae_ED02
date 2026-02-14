package view;
import control.RetornaMenorValorVT;

public class main {

	public main() {
		
	}

	public static void main(String[] args) {
		
		
	int VT[] = {10,20,30,40,5,99,121,1,2,3};     //Vetor a ser testado;;
	int i = 0; //contador

		 	for(int percorre : VT) { //for each usado para contar vetor
		 		
		 		i++;
		 	}
		 
	
		 	
	int ultima = i - 1; //aqui ele pega a ultima condicao do contador i e subtrai d 1
	int menor = VT[ultima];
	
	int result = RetornaMenorValorVT.buscarMenor(VT, ultima, menor);
	
	System.out.print("Menor valor é  "+ result);
		 
		

	}

}
