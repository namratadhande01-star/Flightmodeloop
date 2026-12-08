package flightbooking;


public class Passenger {

    private String name;
    private int age;
    private String passportNumber;

    
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

   
    public void setAge(int age) {
        this.age = age;
    }
    
    

//    public void setPassportNumber(String passportNumber) {
//        this.passportNumber = passportNumber;
//    }
//    
//    public void setPassportNumber(String passportNumber) throws Exception {
//    	if(passportNumber.length()==7)
//    		this.passportNumber= passportNumber;
//    	else
//      throw new Exception(" passport Number is not set, as it is invalid");
//    }
//    
    public void setPassportNumber(String passportNumber) throws InvalidPassportNumber {
    	if(passportNumber.length()==7)
    		this.passportNumber= passportNumber;
    	else
      throw new InvalidPassportNumber(" passport Number is not set, as it is invalid");
    }
    
    
    public class InvalidPassportNumber extends Exception{
    	public InvalidPassportNumber(String message) {
    		super(message);
    	}
    }
    
    

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = formatName(name);
        } else {
            System.out.println("Invalid Name!");
        }
    }

    
    private String formatName(String input) {
        input = input.trim().toLowerCase();

        String[] parts = input.split("\\s+");

        StringBuilder formattedName = new StringBuilder();

        for (String part : parts) {
            formattedName.append(Character.toUpperCase(part.charAt(0)))
                         .append(part.substring(1))
                         .append(" ");
        }

        return formattedName.toString().trim();
    }
    
     
    public void setpassportNumber(String passportNumber) {

        if (passportNumber != null) {

            String cleaned = passportNumber.trim().toUpperCase();

            if (cleaned.length() >= 6) {

                this.passportNumber = cleaned;

            } else {

                System.out.println("Invalid Passport Number!");
            }

        } else {

            System.out.println("Invalid Passport Number!");
        }
    }
    
    public String getMaskedPassportNumber() {

        if (passportNumber == null)
            return "Not Available";

        String lastTwo = passportNumber.substring(passportNumber.length() - 2);

        return "****" + lastTwo;
    }
    
    public String toString() {
        return "Passenger [name=" + name +
               ", age=" + age +
               ", passportNumber=" + passportNumber + "]";
    }
    
    

    public static void main(String[] args) {

        Passenger passenger = new Passenger();

        passenger.setName("joHn DoE");
        passenger.setAge(25);
//        passenger.setPassportNumber("AB12345");
        
        try {
            passenger.setPassportNumber("AB12345");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Passenger Name: " + passenger.getName());
        System.out.println("Passenger Age: " + passenger.getAge());
        System.out.println("Passport Number: " + passenger.getPassportNumber());
        System.out.println("Passport: " + passenger.getMaskedPassportNumber());
    }
}

