package javapackage;

public class Watchingtv {

	static void ansim() throws watchException { 
		String mood="angry";
		if(mood.equals("happy")) {
			System.out.println("happy mood");
		}else {
			throw new watchException("bad mood");
		}
	}
	
	public static void main(String[] args) {
		try {
			ansim();
			
		}
		catch(watchException e) {
			System.out.println(e.getMessage());
		}
	}
}
class watchException extends Exception{
	String msg;
	watchException(String msg){
		this.msg=msg;
		
	}
	@Override
	public String getMessage() {
		return msg;
	}
}

	

