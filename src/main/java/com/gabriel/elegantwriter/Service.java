package com.gabriel.elegantwriter;

public class Service {
	private Gemini gemini = new Gemini();

    public String MakeElegant (String text){
    	   return this.gemini.chatGemini(text);

    }
}
