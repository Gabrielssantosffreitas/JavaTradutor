package com.gabriel.elegantwriter;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class Gemini {
	  private String apiKey = System.getenv("GEMINI_API_KEY");
	private Client client = new Client();
	
	public String chatGemini( String texto) {
		
		
		GenerateContentResponse response = client.models.generateContent("gemini-2.5-flash",
				"  Você vai receber um texto entre as tags <start> e <end>.  \n"
						+ "Seu trabalho é:\n"
						+ "\n"
						+ "1. Extrair o texto entre as tags <start> e <end>.  \n"
						+ "2. se o testo for qual quer lingua sem ser o o portugues traduza para o portugues caso seja portugues traduza para ingles  \n"
						+ "3. Formatar o texto traduzido de modo que haja uma quebra de linha representada por \"\\n\" a cada 30 palavras.  \n"
						+ "\n"
						+ "**Importante:**  \n"
						+ "- Mantenha o texto traduzido fluido, sem cortar frases no meio.  \n"
						+ "- As quebras de linha devem ocorrer após a 30ª palavra, 60ª palavra, 90ª palavra, e assim por diante.  \n"
						+ "- Retorne apenas o texto traduzido formatado com as quebras de linha, sem repetir as tags ou o texto original.\n"
						+ "\n"
						+ "Exemplo de entrada:  \n"
						+ "<start>Este é um texto de exemplo para você traduzir e formatar adequadamente conforme solicitado.<end>\n"
						+ "\n"
						+ "Exemplo de saída (supondo tradução para inglês):  \n"
						+ "This is an example text for you to translate and format properly\\naccording to the request.\n"
						+ "\n"
						+ "Agora, aqui está o texto para traduzir:\n"
						+ "\n"
						+ "<start>\n"
						+   texto + "\n"
						+ "<end> " , null);
		
		
		return response.text()	;
	}


}
