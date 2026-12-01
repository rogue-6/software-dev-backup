import java.util.*;

public class main {
    public static void main(String[] args) throws Exception {
        //System.out.println("Hello, World!");
    
Scanner sc = new Scanner (System.in);

//ternary operators
int age = 36;

String result = (age > 21) ? ("You can drink"): ("No drinking for you");
System.out.println(result);

/*
//shorthand math
int num = 100;

num -= 20;
System.out.println(num);

num /= 4;
System.out.println(num);

num *= 6;
System.out.println(num);

num += 67;
System.out.println(num);


System.out.println("Please provide your age, rounded down to the lowest 10");
 int age = sc.nextInt();
 
 //switch statements w/ default and "ranges"
 switch (age){
case 0:
case 10:
    System.out.println("No drinking for you");
    break;
case 20:
    System.out.println("ehhh let's see some ID");
    break;
case 30:
case 40:
case 50:
case 60:
case 70:
case 80:
case 90:
    System.out.println("Go ahead and drink away!");
    break;

default: 
    System.out.println("invalid input. it has to be 0 or be 2 digits while ending in 0 w/ ");
 }

//intro to switch statements
 
System.out.println("Please enter your grade %");

int grade = sc.nextInt();

switch (grade){
    case 100:
        System.out.println("Your grade is an A");
        break;
    case 90:
        System.out.println("Your grade is an A-");
        break;
    case 80:
        System.out.println("Your grade is an B");
        break;
    case 70:
        System.out.println("Your grade is an C");
        break;
    case 60:
        System.out.println("Your grade is an D");
        break;
    case 50:
        System.out.println("please dropout at once");
        break;
}
*/

/* switch statements example 
System.out.println("Enter a day 1-7");
int day = sc.nextInt();

switch (day){
    case 1:
        System.out.println("Sunday");
        break;
    case 2:
        System.out.println("Monday");
        break;
    case 3:
        System.out.println("Tuesday");
        break;

    case 4:
        System.out.println("Wednesday");
        break;

    case 5:
        System.out.println("Thursday");
        break;

    case 6:
        System.out.println("Friday");
        break;

    case 7:
        System.out.println("Saturday");
        break;
}
*/

///////////////////////////////
String[] Friends = {"Drew", "Jamie", "Sky"};

/* failed list T-T
List<String> Friends = new ArrayList<String>();

friends.add("Drew");


//for loop
for (int i = 0; i < Friends.length(); i++){
    System.out.println(Friends[i]);
}
*/
//for each --> the k is essentially starting at 0
// and looping thru the list w/o the extra layers

for (String k : Friends){
//System.out.println(k);
}



}


}
