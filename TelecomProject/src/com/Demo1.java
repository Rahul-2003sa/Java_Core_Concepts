package com;
import java.util.*;

class UserDetails{
	String username;
	int mobile;
	UserDetails(String username,int mobile){
		this.username=username;
		this.mobile=mobile;
	}
	void display() {
		System.out.println("UserName:: "+username+" mobile "+mobile +" Has successfully recharged");
	}
}

class ConnectTell{
	String data;
	String voice;
	String SMS;
	String OTTplat;
	static int count=0;
	ConnectTell(){
		count++;
	}
	ConnectTell(String data,String voice,String SMS,String OTTplat){
		this.data=data;
		this.voice=voice;
		this.SMS=SMS;
		this.OTTplat=OTTplat;
	}
	ConnectTell(String data,String voice,String SMS){
		this.data=data;
		this.voice=voice;
		this.SMS=SMS;
	}
	void display() {
		System.out.println("Your Recharge was SuccessFULL.......");
	}
	void Showplan() {
		System.out.println("The Plan Details are...........");
		System.out.println("Data : "+data);
		System.out.println("Voice :  "+voice);
		System.out.println("SMS :  "+SMS);
		System.out.println("OTT :  "+OTTplat);
	}
}

class BasicPlan extends ConnectTell{
	static int price_b=249;
	BasicPlan(){
		this.data="1GB/day";
		this.voice="100min";
		this.SMS="0.20/sms";
	}
}
class Saver30 extends ConnectTell{
	static int price_s=449;
	Saver30(){
		this.data="1.5GB/day";
		this.voice="300min";
		this.SMS="100/sms";
	
	}
}
class Unlimited30 extends ConnectTell{
	static int price_b=649;
	Unlimited30(){
		this.data="5GB";
		this.voice="unlimited";
		this.SMS="unlimited";
		this.OTTplat="Spotify";
	}
}
class Daymax20 extends ConnectTell{
	static int price_b=749;
	Daymax20(){
		this.data="unlimited";
		this.voice="100/min";
		this.SMS="unlimited";
		this.OTTplat="Hotstar";
	}
}
class StudentStream extends ConnectTell{
	static int price_b=949;
	StudentStream(){
		this.data="2GB/day";
		this.voice="300min";
		this.SMS="200/sms";
		this.OTTplat="spotify";
	}
}
class FamilyShare extends ConnectTell{
	static int price_b=999;
	FamilyShare(){
		this.data="50 GB";
		this.voice="1000min";
		this.SMS="100";
		this.OTTplat="Amazon";
	}
}
class DataMax extends ConnectTell{
	static int price_b=549;
	DataMax(){
		this.data="unlimited";
		this.voice="300min";
		this.SMS="200/sms";
		this.OTTplat="Amazon & HotStart";
	}
}
class Premium extends ConnectTell{
	static int price_b=1549;
		Premium(){
		this.data="Umlimited";
		this.voice="Unlimited";
		this.SMS="unlimited";
		this.OTTplat="Netflix & Prime & Spotify & Hotstar";
	}
}





public class Demo1 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the UserName::");
		String name=sc.next();
		System.out.println("Enter the Mobile::");
		int mobile=sc.nextInt();
		UserDetails u=new UserDetails(name,mobile);
		if(name !="NULL" && mobile!=0) {
			System.out.println("User SuccessFully Logged IN.......");
			while(true) {
				System.out.println("Hello User "+name+" mobile "+mobile+" explore our plans to Recharge ");
				System.out.println("1.All Plans 2.Basic plan 3.Plans Without OTT 4.Plans With OTT 5 Recharge 6.Recommendation Plan on your Inputs  7.Exit");
				int choice=sc.nextInt();
				if(choice==1) {
					BasicPlan B=new BasicPlan();
					B.Showplan();
					Saver30 S=new Saver30();
					S.Showplan();
					Unlimited30 U=new Unlimited30();
					U.Showplan();
					Daymax20 D=new Daymax20();
					D.Showplan();
					StudentStream ST=new StudentStream();
					ST.Showplan();
				    FamilyShare f=new FamilyShare();
				    f.Showplan();
					DataMax BT=new DataMax();
					BT.Showplan();
					Premium p=new Premium();
					p.Showplan();
				}
				if(choice==2) {
					BasicPlan B=new BasicPlan();
					B.Showplan();
				}
				if(choice==3) {
					BasicPlan B=new BasicPlan();
					B.Showplan();
					Saver30 S=new Saver30();
					S.Showplan();
				}
				if(choice==4) {
					Unlimited30 U=new Unlimited30();
					U.Showplan();
					Daymax20 D=new Daymax20();
					D.Showplan();
					StudentStream ST=new StudentStream();
					ST.Showplan();
				    FamilyShare f=new FamilyShare();
				    f.Showplan();
					DataMax BT=new DataMax();
					BT.Showplan();
					Premium p=new Premium();
					p.Showplan();
					
				}
				if(choice==5) {
					System.out.println("Choose the recharge plan 1.Basic 2.saver30 3.unlimited30 4.Daymax20 5.Student 6.family 7.datamax 8.premium");
					int ch=sc.nextInt();
					if(ch==1) {
						System.out.println("The Amount is :"+BasicPlan.price_b);
						System.out.println("Recharge successfull");
						u.display();
						System.out.println("Thank you.....Your  plan is active for next 30 days");
						System.exit(0);
					}
						
					if(ch==2) {
						System.out.println("The Amount is :"+Saver30.price_s);
						System.out.println("Recharge successfull");
						u.display();
						System.out.println("Thank you.....Your  plan is active for next 30 days");
						System.exit(0);
					}
					if(ch==3) {
						System.out.println("The Amount is :"+Unlimited30.price_b);
						System.out.println("Recharge successfull");
						u.display();
						System.out.println("Thank you.....Your  plan is active for next 30 days");
						System.exit(0);
					}
					if(ch==4) {
						System.out.println("The Amount is :"+Daymax20.price_b);
						System.out.println("Recharge successfull");
						u.display();
						System.out.println("Thank you.....Your  plan is active for next 30 days");
						System.exit(0);
					}
					if(ch==5) {
						System.out.println("The Amount is :"+StudentStream.price_b);
						System.out.println("Recharge successfull");
						u.display();
						System.out.println("Thank you.....Your  plan is active for next 30 days");
						System.exit(0);
					}
					if(ch==6) {
						System.out.println("The Amount is :"+FamilyShare.price_b);
						System.out.println("Recharge successfull");
						System.out.println("Thank you.....Your  plan is active for next 30 days");
						System.exit(0);
					}
					if(ch==7) {
						System.out.println("The Amount is :"+DataMax.price_b);
						System.out.println("Recharge successfull");
						u.display();
						System.out.println("Thank you.....Your  plan is active for next 30 days");
						System.exit(0);
					}
					if(ch==8) {
						System.out.println("The Amount is :"+Premium.price_b);
						System.out.println("Recharge successfull");
						u.display();
						System.out.println("Thank you.....Your  plan is active for next 30 days");
						System.exit(0);
					}
					
				}
				
				if (choice == 6) {
				    System.out.println("Customize Your Plan");
				    System.out.print("Choose data: ");
				    String d = sc.next();
				    System.out.print("Choose voice: ");
				    String di = sc.next();
				    System.out.print("Choose SMS: ");
				    String a = sc.next();
				    System.out.print("Choose OTT: ");
				    String b = sc.next();

				    ConnectTell[] plans = {
				        new BasicPlan(),
				        new Saver30(),
				        new Unlimited30(),
				        new Daymax20(),
				        new StudentStream(),
				        new FamilyShare(),
				        new DataMax(),
				        new Premium()
				    };

				    ConnectTell matchedPlan = null;

				    for (ConnectTell plan : plans) {
				        if (d.equalsIgnoreCase(plan.data) &&
				            di.equalsIgnoreCase(plan.voice) &&
				            a.equalsIgnoreCase(plan.SMS) &&
				            b.equalsIgnoreCase(plan.OTTplat)) {
				            matchedPlan = plan;
				            break; 
				        }
				    }

				    if (matchedPlan != null) {
				        System.out.println("The Best plan recommended for you: " + matchedPlan.getClass().getSimpleName());
				        matchedPlan.Showplan();
				    } else {
				        System.out.println("No exact match found. Showing customized plan:");
				        new ConnectTell(d, di, a, b).Showplan();
				    }

				    System.out.println("Thank you.....Your plan is active for next 30 days");
				    System.exit(0);
				}
                   
		        
				if(choice==7) {
					System.out.println("Thank you.....");	
					System.exit(0);
				}
			}
		}
		else {
			System.out.println("Please Login......................");
		}
		
		
	}
	
}
