package io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Date;

public class ExemploGravacaoObjetos
{

	public static void main(String[] args) 
			throws IOException, ClassNotFoundException
	{
//		 exemploGravacao();
		 exemploLeitura();
	}

	private static void exemploGravacao() throws IOException
	{
		FileOutputStream fos = new FileOutputStream("objetos.bin");
	     ObjectOutputStream oos = new ObjectOutputStream(fos);

	     // gravar tipos primitivos
	     oos.writeInt(12345);
	     
	     // gravar objetos completos.
	     oos.writeObject("Um texto aqui.");
	     oos.writeObject(new Date());
	     
	     oos.close();
	     
	     System.out.println("Fim da gravação dos objetos.");
	}

	private static void exemploLeitura() 
			throws IOException, ClassNotFoundException
	{
		FileInputStream fis = new FileInputStream("objetos.bin");
	    ObjectInputStream ois = new ObjectInputStream(fis);

	    int i = ois.readInt();
	    System.out.println("Inteiro: " + i);
	    
	    String today = (String) ois.readObject();
	    System.out.println("Texto: " + today);
	    
	    Date date = (Date) ois.readObject();
	    System.out.println("Data: " + date);

	    ois.close();
	}
	
	
	
	
	
	
	
	
}
