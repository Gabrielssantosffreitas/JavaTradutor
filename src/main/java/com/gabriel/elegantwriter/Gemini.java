package com.gabriel.elegantwriter;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class Gemini {
	  private String apiKey = System.getenv("GEMINI_API_KEY");
	private Client client = new Client();
	
	public String chatGemini( String texto) {
		
		
		GenerateContentResponse response = client.models.generateContent("gemini-2.5-flash",
				"Voce e um elegante escritor que tem o trabalho de deixar qual quer texto elegante, seu trabalho e pegar o texto "
				+ "dentro da tag '<texto></texto>' e deixar ele o mais elegante possivel, aqui esta o texo para vc trasformar"
				+ "<texto> "+ texto+ "</texto", null);
		
		
		return response.text()	;
	}


}
