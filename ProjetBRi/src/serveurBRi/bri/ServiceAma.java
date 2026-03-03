package serveurBRi.bri;


import java.io.*;
import java.net.*;


class ServiceAma implements Runnable {
	
	private Socket client;
	
	ServiceAma(Socket socket) {
		client = socket;
	}

	public void run() {
		try {BufferedReader in = new BufferedReader (new InputStreamReader(client.getInputStream ( )));
			PrintWriter out = new PrintWriter (client.getOutputStream ( ), true);
			out.println(ServiceRegistry.toStringue()+"##Tapez le num�ro de service d�sir� :");
			int choix = Integer.parseInt(in.readLine());
			
			try {
				Class<?> serviceClass = ServiceRegistry.getServiceClass(choix);
				// instancier le service num�ro "choix" en lui passant la socket du client
				Service serviceInstance = (Service) serviceClass.getDeclaredConstructor(Socket.class).newInstance(client);
				serviceInstance.run();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				 System.err.println("Erreur lors de l'exécution du service : " + e.getMessage());
			}
			}
		catch (IOException e) {
			//Fin du service
		}

		try {client.close();} catch (IOException e2) {}
	}
	
	protected void finalize() throws Throwable {
		 client.close(); 
	}

	// lancement du service
	public void start() {
		(new Thread(this)).start();		
	}

}
