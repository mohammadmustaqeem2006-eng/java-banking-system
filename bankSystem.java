void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    float balance=1000;
    float temp;
    int choice;
    do {

        System.out.println("Enter the Operation you want to Perform:\nPlease Press the following \nAdd Balance=1\nWithdrawl money=2\nCheck balance=3\nExit=4 ");
        choice = sc.nextInt();
        switch (choice) {

            case 1:
                System.out.println("Enter the amount you want to enter:");
                temp = sc.nextFloat();
                balance+=temp;
                System.out.println("Your updated balance is: " +balance);
                break;
            case 2:
                System.out.print("Enter the amount you want to withdrawl: ");
                temp = sc.nextFloat();
                balance-=temp;
                System.out.println("Your updated balance is: " + balance);
                break;
            case 3:
                System.out.println("your Available Balnce is: " + balance);
                break;
            case 4:
                System.out.println("Thanks for your trust sir ");
                break;
            default:
                System.out.println("Wrong Choice please select from give Option: ");

        }
        if(choice<=3){
            System.out.println("Press 1 for continue\npress 2 for exiting");
            choice= sc.nextInt();
            if(choice==1){
                continue;
            }else {
                break;
            }

        } else if (choice==4) {
            break;

        }else{
            choice=2;
        }


    }while (choice<4);
    
}