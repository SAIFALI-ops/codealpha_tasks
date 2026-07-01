import java.util.*;
import java.io.*;

class Room {
    int roomNumber;
    String category;
    double price;
    boolean available;

    Room(int roomNumber, String category, double price, boolean available) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = available;
    }

    void displayRoom() {
        System.out.println(roomNumber + "\t" + category + "\t₹" + price + "\t" + (available ? "Available" : "Booked"));
    }
}

class Customer {
    int customerId;
    String name;
    String phone;

    Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }
}

class Reservation {
    int bookingId;
    Customer customer;
    Room room;
    String paymentStatus;
    String bookingStatus;

    Reservation(int bookingId, Customer customer, Room room, String paymentStatus, String bookingStatus) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.paymentStatus = paymentStatus;
        this.bookingStatus = bookingStatus;
    }

    void display() {
        System.out.println("\nBooking ID : " + bookingId);
        System.out.println("Customer   : " + customer.name);
        System.out.println("Phone      : " + customer.phone);
        System.out.println("Room       : " + room.roomNumber + " (" + room.category + ")");
        System.out.println("Payment    : " + paymentStatus);
        System.out.println("Status     : " + bookingStatus);
    }
}

class HotelService {
    Room[] rooms = new Room[5];
    Reservation[] reservations = new Reservation[100];
    int reservationCount = 0;
    int customerId = 1;
    int bookingId = 1001;

    HotelService() {
        initializeRooms();
        loadBookings();
    }

    void initializeRooms() {
        rooms[0]=new Room(101,"Standard",2000,true);
        rooms[1]=new Room(102,"Standard",2000,true);
        rooms[2]=new Room(201,"Deluxe",4000,true);
        rooms[3]=new Room(202,"Deluxe",4000,true);
        rooms[4]=new Room(301,"Suite",8000,true);
    }

    void viewRooms() {
        System.out.println("Room\tCategory\tPrice\tStatus");
        for(Room r:rooms) r.displayRoom();
    }

    void search(String cat){
        for(Room r:rooms)
            if(r.category.equalsIgnoreCase(cat)&&r.available)
                r.displayRoom();
    }

    void book(Scanner sc){
        System.out.print("Room number: ");
        int rn=sc.nextInt(); sc.nextLine();
        for(Room r:rooms){
            if(r.roomNumber==rn){
                if(!r.available){System.out.println("Already booked");return;}
                System.out.print("Name: "); String n=sc.nextLine();
                System.out.print("Phone: "); String p=sc.nextLine();
                System.out.print("Payment (UPI/Card/Cash): "); String pay=sc.nextLine();
                Customer c=new Customer(customerId++,n,p);
                Reservation res=new Reservation(bookingId++,c,r,pay+" Paid","Confirmed");
                reservations[reservationCount++]=res;
                r.available=false;
                saveBooking(res);
                System.out.println("Booked. Booking ID="+res.bookingId);
                return;
            }
        }
        System.out.println("Room not found");
    }

    void viewBooking(int id){
        for(int i=0;i<reservationCount;i++)
            if(reservations[i].bookingId==id){reservations[i].display();return;}
        System.out.println("Not found");
    }

    void cancel(int id){
        for(int i=0;i<reservationCount;i++){
            if(reservations[i].bookingId==id){
                reservations[i].bookingStatus="Cancelled";
                reservations[i].room.available=true;
                rewriteFile();
                System.out.println("Cancelled");
                return;
            }
        }
        System.out.println("Not found");
    }

    void saveBooking(Reservation r){
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("bookings.txt",true))){
            bw.write(r.bookingId+","+r.customer.name+","+r.customer.phone+","+r.room.roomNumber+","+r.room.category+","+r.paymentStatus+","+r.bookingStatus);
            bw.newLine();
        }catch(IOException e){System.out.println(e.getMessage());}
    }

    void rewriteFile(){
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("bookings.txt"))){
            for(int i=0;i<reservationCount;i++){
                Reservation r=reservations[i];
                bw.write(r.bookingId+","+r.customer.name+","+r.customer.phone+","+r.room.roomNumber+","+r.room.category+","+r.paymentStatus+","+r.bookingStatus);
                bw.newLine();
            }
        }catch(IOException e){}
    }

    void loadBookings(){
        File f=new File("bookings.txt");
        if(!f.exists()) return;
        try(BufferedReader br=new BufferedReader(new FileReader(f))){
            String line;
            while((line=br.readLine())!=null){
                String[] d=line.split(",");
                Customer c=new Customer(customerId++,d[1],d[2]);
                Room room=null;
                int rn=Integer.parseInt(d[3]);
                for(Room r:rooms) if(r.roomNumber==rn){room=r; if(d[6].equals("Confirmed")) r.available=false;}
                Reservation res=new Reservation(Integer.parseInt(d[0]),c,room,d[5],d[6]);
                reservations[reservationCount++]=res;
                bookingId=Math.max(bookingId,res.bookingId+1);
            }
        }catch(IOException e){}
    }
}

public class HotelReservationSystem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HotelService h=new HotelService();
        int ch;
        do{
            System.out.println("\n1.View Rooms\n2.Search\n3.Book\n4.View Booking\n5.Cancel\n6.Exit");
            System.out.print("Choice: ");
            ch=sc.nextInt();
            switch(ch){
                case 1:h.viewRooms();break;
                case 2:sc.nextLine();System.out.print("Category: ");h.search(sc.nextLine());break;
                case 3:h.book(sc);break;
                case 4:System.out.print("Booking ID: ");h.viewBooking(sc.nextInt());break;
                case 5:System.out.print("Booking ID: ");h.cancel(sc.nextInt());break;
                case 6:System.out.println("Thank you");break;
                default:System.out.println("Invalid");
            }
        }while(ch!=6);
        sc.close();
    }
}
