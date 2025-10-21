/*
Programmer Name: Mahmoud Bendari
Date: May 15 2024
Description: Culminating Avctivity
 */
package culminating.assignment;

//Import Scanners to use scanners in code
import java.util.Scanner;

//Import decimal formatting to decimal format
import java.text.DecimalFormat;

public class CulminatingAssignment 
{
                                           //This is for thread.sleep function
    public static void main(String[] args) throws InterruptedException
    {
       
        //creating scanner objects
        //scanN for numbers and scanS for text
        Scanner scanN = new Scanner(System.in);
        Scanner scanS = new Scanner(System.in);
        
        //creating dec formatter
        DecimalFormat dec2 = new DecimalFormat("$00.00");

        //Create a title for the program
        //using an online generator to create block letter title 
        System.out.println("\t\t\t\tWelcome To...");
        System.out.println("\n\t\t\t\tSMART STOCK");
        System.out.println("\n\t\t\tStock Market Soultions & Analysis");
        
        //Explaining the user about the program and its features
        System.out.println("\n\nSMART STOCK is the top of the line program "
                + "for stock market solutions.\nWe provide numerous services "
                + "and features that will aid you in becoming\na Wall ST "
                + "broker in no time. Some of our services are:");
        
        //telling user about the features inclded in the program
        System.out.println("\n\t- Viewing Stocks");
        System.out.println("\t- Buying/Shorting Shares");
        System.out.println("\t- Market Analysis on different Stocks");
        System.out.println("\t- Categorization of Stocks");
        
        System.out.println("\nLet's start the account creation process now.");
        
        //Initialising user choice outside do while to use it in while condition
        int userChoice;
        
        //Using while loop to prmt user create a new account
        //using do while to error trap their choices
        do 
        {
            //prompting user to create their account
            System.out.println("\nWelcome to the personal investing panel.");
            System.out.println("Please enter 1 to continue.");
            
            //intialising user input as variable
            userChoice = scanN.nextInt();
            
            //using if statement to seperate different choices
            //if user chooses 1 as in personal
            if(userChoice==1)
            {
                //welcoming user to the personal interface
                System.out.println("\nWelcome to the personal account center!\n"
                        + "To start investing with ease, please create an acco"
                        + "unt using your email \nand a password of your choice.");
                
                //verifying user is older than 18
                System.out.println("\nHowever before we can continue we need to "
                        + "verify that you \nare over 18 to be legally "
                        + "allowed to invest.");
                
                //asking user for their age
                System.out.println("\nPlease enter your age.");
                
                //scanning for users age useing scaN
                int userAge = scanN.nextInt();

                //using if statements to create seperate output depending on age
                //continuing with the program if user is over 18
                if(userAge>=18)
                {
                                
                    //starting to take user information
                    System.out.println("\nGreat! lets get started with your name."
                            + "\nPlease enter in the format \"Last, First\"");
                    
                    //Scanning for users name using scanS
                    String userName = scanS.nextLine();
                
                    //prompting user to enter their email
                    System.out.println("Ok, now please enter your email.");
                    System.out.println("\nEmail: ");
                
                    //scanning for their email using scanS
                    String userEmail = scanS.nextLine();
                
                    //creating while loop to make sure passwords are correct
                    //initializing varibales outside to use in while condition
                    String userPass, userPass2;
                    do 
                    {
                        //prompting user to enter their password
                        System.out.println("\nPassword:");
                    
                        //using scanS to store their password
                        userPass = scanS.nextLine();
                    
                        //asking user to confirm their password
                        System.out.println("\nPlease re-enter the password:");
                    
                        //scanning users input again
                        userPass2 = scanS.nextLine();
                    
                        //using an if statement to print different outputs
                        //depending on users password
                        //in this instatnce the password is case sensitive
                        if(userPass.equals(userPass2))
                        {
                            System.out.println("Great! The passwords match.");
                        }
                        //users password do not match
                        else
                        {
                            System.out.println("Sorry passwords do not match, "
                                    + "please try again");
                        }
                    }while(!(userPass.equals(userPass2)));
                    
                    //introducing user to cost breakdown and cost prices
                    System.out.println("\nNow that we have that out of the "
                            + "way,\nlet's talk about the cost of the service.");
                    System.out.println("\nYou have two options, a $19.99 charge"
                            + " monthly (option 1),\nor you have the option for "
                            + "us to take a 5% cut of your profits. (option 2)");
                    
                    //initilaizing putside to use in while
                    int usrChoice;
                    
                    do
                    {
                        //asking user what option they want to choose
                        System.out.println("\nPlease choose option 1 or 2.");
                    
                        //scanning their input using scanN
                        usrChoice = scanN.nextInt();
                    
                        //using if statement to seperate the users choice
                        //if user chooses the monthly subscription
                        //using do while loop to make sure users input is valid
                        if(usrChoice==1)
                        {
                            System.out.println("\nOk, you have chosen the $19.99"
                                    + " monthly subscription.");
                        }
                        //if user choices percentage cut
                        else if(usrChoice==2)
                        {
                            System.out.println("\nYou have chosen the 5% "
                                    + "cut option.");
                        }
                        //if user input is invalid
                        else
                        {
                            System.out.println("Invalid input.");
                            System.out.println("Please try again.");
                        }
                    }
                    //making sure users choice is valid
                    while(!(usrChoice==1||usrChoice==2));
                    
                    //asking user to add money to their account
                    System.out.println("\nTo start investing, please add funds "
                            + "to your account.");
                    System.out.println("Please enter how much money you would "
                            + "like to add to your account.");
                    
                    //scannign for usrs balance
                    double userBalance = scanN.nextDouble();
                    
                    //telling user how much they deposited
                    System.out.println("You have deposited "+dec2.format
                    (userBalance));
                    
                    //finishing registration process and introducting 
                    //the stocks to the user
                    System.out.println("\nGreat, now that the registration is "
                            + "complete,\nlet's take a look at the stock "
                            + "options you have to invest.");
                   
                    //creating a parallel array to the stocks with the stock 
                    //prices
                    double [] stockPrices = {953.86, 429.04, 192.35, 159.97, 
                    50.20, 49.77, 12.15, 186.60, 44.92};
                    
                    //creating an array for the names of the stocks
                    String [] stockNames = {"Nvidia", "Microsoft", "Apple", 
                    "Chevron.Corp", "Enbridge", "Devon Energy", 
                    "Ford Motor Company" , "Tesla", "General Motors Co"};

                    //invoking method to main and initiliaizing users choice
                    stockList(stockPrices, stockNames);
                      
                    //introducing the investments
                    System.out.println("\nHere is where you will start to invest."
                            + "\nNow that you have viewd the stocks you will now"
                            + " invest.\nPlease enter the number of stocks you "
                            + "like to invest in. (minimum 1, maximum 9)");
                        
                    //creating and defining size of array
                    //size of int would be size of array
                    int size = scanN.nextInt();
                    
                    //creating arrays
                    double stockHoldings = 0;
                    
                    //using i and j here to use in else
                    int j = 0;
                      
                    //initializing outside
                    int stockChoice = 0;
                    int shareAmount = 0;
                    double balance = 0;
                    
                    //new arrays to keep track of choices
                    int [] choiceShare = new int[size];
                    int [] choiceStock = new int[size];
                    double [] stockValue = new double[size];
                    double [] stockFluctuation = new double[size];
                    
                    //using if statement to break cycle
                    if(j<=size)
                    {
                        //using i and j here to use in else
                        for (j = 0; j <= size-1; j++) 
                        {
                            //scanning for user choice
                            //Invoking the investing module for the user
                            //dropping down users choice for cost
                            //initializng it as well
                            stockChoice = viewingModule(stockPrices, 
                            stockNames);
                            
                            //adding their choice to a new array depending on loop
                            choiceStock[j] = stockChoice;
                    
                            //invoking the investing module and initialising it
                            shareAmount = investingModule(stockChoice, 
                            userBalance, stockPrices, stockNames);
                            
                            //adding their choice to a new array depending on loop
                            choiceShare[j] = shareAmount;
                                    
                            stockHoldings = shareAmount*stockPrices
                            [stockChoice];
                            
                            //adding their choice to a new array depending on loop
                            stockValue[j] = stockHoldings;
                            
                            //invoking the stock simulation for the user
                            stockFluctuation[j] = stockSimulation(stockPrices, 
                                    stockNames, stockValue[j], choiceStock[j],
                                    choiceShare[j]);
                            
                            //taking the return from the method
                            double result =  stockFluctuation[j];
                            
                            //telling user what they investing in
                            System.out.println("\nYou have invested into "
                            +stockNames[choiceStock[j]]+" and purchased "
                            +choiceShare[j]+" shares of the company.\n"
                            +"Your total investment amounted to "
                            +dec2.format(stockValue[j])+"\nYour "
                            + "investments "
                            +"have now been finalised on the market.");
                            
                            //calculating total profits
                            double profits = result-stockValue[j];
                            
                            //telling the user the results as well
                            System.out.println("\nAfter your investments, your "
                                    + "new holdings of "+choiceStock[j]+"\n"
                                    + "is "+dec2.format(stockFluctuation[j])
                                    + ".\nTherefore your total profits are "
                                    +dec2.format(profits)+".");
                        }
                    }
                    //calculating the users profits using a for loop
                    double x = 0;
                    double final2 = 0;
                        
                    for (int i = 0; i <= size-1; i++) 
                    {
                        double userProfits = stockFluctuation[i]-stockValue[i];
                        x = x+userProfits;
                        //calculations 
                        final2 = balance+stockValue[i]+x;
                    }
                    
                    //telling the suer how much they profited throughout 
                    //their investments
                    System.out.println("\nYour total profits throughout your "
                            + "investments is "+dec2.format(x)+".\nYour new "
                            + "balance is "+dec2.format(final2));  
                    
                    //calculating the amount of money being taken from the user
                    if(usrChoice==1)
                    {
                        System.out.println("\nSince you chose the $19.99 option"
                            + " that will be deducted from your balance. ");
                        System.out.println("Your new balance is "+dec2.format(
                        final2-(19.99*1.13))+" after the deduction.");
                    }else if(usrChoice==2)
                    {
                        System.out.println("\nSince you chose the 5% cut option"
                                + " the 5% of you profits will be deducted from"
                                + " your balance.");
                        System.out.println("Your new balance is "+dec2.format(
                        final2-(x*0.05)));
                    }
                    
                    //exiting the program and thanking the user
                    System.out.println("\nThank you for using SmartStock solutions"
                            + " we greatly appreciate your business and we hope\n"
                            + "to help you invest again soon!");
                    
                    System.out.println("");
                    
                //if the user is younger than 18
                }else
                {
                    //informing user they are not old enough to invest
                    System.out.println("\nSorry you are not old enough to "
                            + "\ninvest, please come back when you are 18."); 
                }
            }
            //if user does not choose one of the 2 options
            else
            {
                System.out.println("Invalid Input.");
                System.out.println("Please try again.");
            }
        //while condition if user does not choose option 1 or 2
        }while(userChoice!=1 && userChoice !=2);
        
        scanN.close();
        scanS.close();
        
    }
    
    /*
    Method - stocks
    displays the choices of stocks to user choose the stock they would like to 
    inqure about further
    @param price - drops down array price
    @param name - drops down the array name
    */
    
    public static void stockList(double [] price, String [] names) 
            throws InterruptedException
    {
        //creating new scanner for the method
        Scanner scanN2 = new Scanner(System.in);
        
        //creating new decimal formatter for the share prices
        DecimalFormat dec1 = new DecimalFormat("$00.00");

        //indroducing the stock list
        System.out.println("\nHere is a list of the available stocks in their"
                + " respective category");
        
        //using printf to fromat the stocks into a table
        //formatting the table by cateogory name and price
        //using array number to print the stock and stock price at the point in
        //the array
        
        /*
        Expalining the table
        I used arrays starting from 0 instead of writing the names
        The array price has and "s" instead of "f" since its decimal formatted
        */
        System.out.printf("\n%-10s%15s%25s%20s", "Stock NO.", "Category", 
                "Corporation", "Share Price");
        
        System.out.printf("%n%n%-10s%15s%25s%20s", "0.", "Tech", names[0], 
                dec1.format(price[0]));
        System.out.printf("%n%-10s%15s%25s%20s", "1.", "Tech", names[1], 
                dec1.format(price[1]));
        System.out.printf("%n%-10s%15s%25s%20s", "2.", "Tech", names[2], 
                dec1.format(price[2]));
        System.out.printf("%n%-10s%15s%25s%20s", "3.", "Energy", names[3], 
                dec1.format(price[3]));
        System.out.printf("%n%-10s%15s%25s%20s", "4.", "Energy", names[4], 
                dec1.format(price[4]));
        System.out.printf("%n%-10s%15s%25s%20s", "5.", "Energy", names[5], 
                dec1.format(price[5]));
        System.out.printf("%n%-10s%15s%25s%20s", "6.", "Automotive", 
                names[6], dec1.format(price[6]));
        System.out.printf("%n%-10s%15s%25s%20s", "7.", "Automotive", 
                names[7], dec1.format(price[7]));
        System.out.printf("%n%-10s%15s%25s%20s", "8.", "Automotive", 
                names[8], dec1.format(price[8]));
        
        //initilizing var outside of loop to use it in condition
        int usrInput;
        
        //putting in do while loop so user can keep checking more stocks
        do
        {
        
        //asking the user which stock they would like to inquire about
        System.out.println("\n\nPlease enter the stock number you would like "
                + "to inquire about.\nIf you would like to exit the viewing "
                + "screen enter 9.");
        
        //scanning for users input using scanN
        usrInput = scanN2.nextInt();
        
        //using a switch statement to sort through their choice
        switch(usrInput)
        {
            //Nvidia
            case 0:
            {
                //description of nvidia company
                System.out.println("\nNVIDIA Corporation (NVDA) is an American "
                        + "semiconductor company and a leading global \n"
                        + "manufacturer of high-end graphics processing units "
                        + "(GPUs). Based in Santa Clara, California, \n"
                        + "NVIDIA holds approximately 80% of the global market "
                        + "share in GPU semiconductor chips as of 2023.");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock sees NVIDIA as a powerhouse in "
                        + "the tech industry,\ntheir recent business with "
                        + "supporting AI projects with their powerful GPUs\n "
                        + "have given them a name in the tech world.\nSmartStock"
                        + " believes that a positive return on your investmet "
                        + "will be possible.");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 20% risk factor"
                        + "while investing in "+ names[0]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //Microsoft
            case 1:
            {
                System.out.println("\nMicrosoft Corporation is an American "
                        + "multinational corporation and\ntechnology company "
                        + "headquartered in Redmond, Washington.\nMicrosoft's "
                        + "best-known software products are the Windows line of "
                        + "operating systems,\nthe Microsoft 365 suite of "
                        + "productivity applications, and the Edge web browser.");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock believes that Microsoft "
                        + "Corporation is a tech giant in computer software and"
                        + "systems.\nMicrosoft has various daughter companies"
                        + "that are very successful on their own.");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 30% risk factor"
                        + "while investing in "+names[1]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //Apple
            case 2:
            {
                System.out.println("\nApple Inc. is an American multinational "
                        + "corporation and technology\ncompany headquartered in "
                        + "Cupertino, California, in Silicon Valley.\n"
                        + "It designs, develops, and sells consumer electronics,"
                        + " computer software, and online services.");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock believes that Apple is the most"
                        + " dominant in technological products in North America."
                        + "\nStill, it lacks influence in the third world market"
                        + ", making it lack international relevence");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 40% risk factor"
                        + "while investing in "+names[2]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //chevron
            case 3:
            {
                System.out.println("\nChevron Corporation is an American "
                        + "multinational energy\ncorporation predominantly "
                        + "specializing in oil and gas.\nhe second-largest "
                        + "direct descendant of Standard Oil, and originally "
                        + "known as the Standard\nOil Company of California,"
                        + "\nit is headquartered in San Ramon, California, "
                        + "and active in more than 180 countries.");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock believes that Chevron.Inc is a "
                        + "global superpower in energy and oil soultions.\n"
                        + "Its global size and impact ensures it's stability"
                        + " on the market.");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 10% risk factor"
                        + "while investing in "+names[3]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //enbridge
            case 4:
            {
                System.out.println("\nEnbridge Inc. is a Canadian multinational "
                        + "pipeline and energy company headquartered in "
                        + "Calgary, Alberta, Canada.\nEnbridge owns and "
                        + "operates pipelines\nthroughout Canada and the "
                        + "United States, transporting crude oil,\nnatural gas, "
                        + "and natural gas liquids, and also generates renewable "
                        + "energy.");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock believes that Enbridge Gas is a "
                        + "leader is energy\ndistibution throughout North"
                        + "America.\nHowever even with domination in North "
                        + "America, Enbridge arent able to compete with major "
                        + "companies internationally.");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 45% risk factor"
                        + "while investing in "+names[4]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //devon
            case 5:
            {
                System.out.println("\nDevon Energy Corporation is an energy "
                        + "company engaged in \nhydrocarbon exploration in the "
                        + "United States.\nIt is organized in Delaware and "
                        + "its corporate operative headquarters are in the\n"
                        + "50-story Devon Energy Center in Oklahoma City, "
                        + "Oklahoma. ");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock believes that Devon Energy Corp"
                        + "\nis an uprising corporation in energy research.\n"
                        + "However, they're still a fairly new company. Some "
                        + "risk must be taken to invest.");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 60% risk factor"
                        + "while investing in "+names[5]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //ford motor
            case 6:
            {
                System.out.println("\nFord Motor Company is an American "
                        + "multinational automobile\nmanufacturer headquartered "
                        + "in Dearborn, Michigan, United States.\nIt was founded "
                        + "by Henry Ford and incorporated on June 16, 1903. "
                        + "The company sells automobiles\nand commercial vehicles "
                        + "under the Ford brand, and luxury cars under "
                        + "its Lincoln brand.");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock believes that Ford Motor"
                        + " Company is the American giant in automotive "
                        + "manufacturing.\nIt's international influence on its "
                        + "heavy duty reliable automobiles allows it to have"
                        + " connections with various corporations.");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 20% risk factor"
                        + "while investing in "+names[6]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //tesla
            case 7:
            {
                System.out.println("\nTesla, Inc. is an American multinational "
                        + "automotive and clean energy company headquartered in "
                        + "Austin, Texas, United States.\nwhich designs, "
                        + "manufactures and sells battery electric vehicles, "
                        + "stationary battery energy storage devices from home "
                        + "to grid-scale,\nsolar panels and solar shingles, "
                        + "and related products and services.");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock believes that Telsa broke the"
                        + " barrier for electric\nsolutions that were once "
                        + "dominated by non renewable energy resources.\nTesla"
                        + " has been backed by thegovernment in recent years "
                        + "and has now been\nmore affordsable for the North"
                        + "American community.");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 30% risk factor"
                        + "while investing in "+names[7]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //general motor
            case 8:
            {
                System.out.println("\nGeneral Motors is an American multinational "
                        + "automotive manufacturing\ncompany headquartered in "
                        + "Detroit, Michigan, United States.\nThe company is"
                        + " most known for owning and manufacturing four "
                        + "automobile brands,\nChevrolet, GMC, Cadillac and Buick.");
                
                //telling the user smart stock's opinion on the stock
                //using a loading screen for added effect
                System.out.println("\nJust a moment while the software loads "
                        + "the SmartStock Analyisis feature."
                        + "\nSmartStock Anaylsis: Stock Analysis Data "
                        + "Construction in Progress...");
                
                //loading software
                //importing "throws InterruptedException" to use Thread.sleep();
                //using Thread.sleep(x); where x is time delayed in milliseconds
                Thread.sleep(500);
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.println("");
        
                System.out.print("\nLoading");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(500);
        
                System.out.println("");
                System.out.println("\nDone!");
                
                //telling user the result of the analysis
                System.out.println("\nSmartStock believes that General Motors"
                        + " is one of or even the biggest automotive manufacurer"
                        + "of the United States.\nTheir ownership of four "
                        + "companies allows them\nto diversify their products and"
                        + " select their markets.");
                
                //Smart stock percentage calculator
                System.out.println("SmartStock says there is a 40% risk factor"
                        + "while investing in "+names[8]+".");
                
                //break so switch does not run through all cases
                break;
            }
            
            //breaking loop
            case 9:
            {
                System.out.println("Stock viewing complete.");
                break;
            }
            
        }
            
        }while(usrInput!=9);
       
    }
    
    /*
    Method - viwing module
    displays the choices of stocks to user choose the stock they would like to 
    invest in
    @param price - drops down array price
    @param name - drops down the array name
    @return number - returns the choice of stoc the user wants to onvest in
    */
    
    public static int viewingModule(double [] price, String [] names) 
    {
        //Creating new scanner for users input
        Scanner scanN3 = new Scanner(System.in);

        //creating new decimal formatter for the share prices
        DecimalFormat dec1 = new DecimalFormat("$00.00");
        
        //indroducing the stock list
        System.out.println("\nHere is a list of the available stocks in their"
                + " respective category");
        
        //using printf to fromat the stocks into a table
        //formatting the table by cateogory name and price
        //using array number to print the stock and stock price at the point in
        //the array
        
        /*
        Explaining the table
        I used arrays starting from 0 instead of writing the names
        The array price has and "s" instead of "f" since its decimal formatted
        */
        System.out.printf("\n%-10s%15s%25s%20s", "Stock NO.", "Category", 
                "Corporation", "Share Price");
        
        System.out.printf("%n%n%-10s%15s%25s%20s", "0.", "Tech", names[0], 
                dec1.format(price[0]));
        System.out.printf("%n%-10s%15s%25s%20s", "1.", "Tech", names[1], 
                dec1.format(price[1]));
        System.out.printf("%n%-10s%15s%25s%20s", "2.", "Tech", names[2], 
                dec1.format(price[2]));
        System.out.printf("%n%-10s%15s%25s%20s", "3.", "Energy", names[3], 
                dec1.format(price[3]));
        System.out.printf("%n%-10s%15s%25s%20s", "4.", "Energy", names[4], 
                dec1.format(price[4]));
        System.out.printf("%n%-10s%15s%25s%20s", "5.", "Energy", names[5], 
                dec1.format(price[5]));
        System.out.printf("%n%-10s%15s%25s%20s", "6.", "Automotive", 
                names[6], dec1.format(price[6]));
        System.out.printf("%n%-10s%15s%25s%20s", "7.", "Automotive", 
                names[7], dec1.format(price[7]));
        System.out.printf("%n%-10s%15s%25s%20s", "8.", "Automotive", 
                names[8], dec1.format(price[8]));
        
        //asking user what stock they want to invest in
        System.out.println("\n\nPlease enter the stock number that you would "
                + "like to invest in.");
        
        //using scanner to initlaize users choice
        int stockChoice = scanN3.nextInt();
        
        return stockChoice;
    }
    
    /*
    Method - investing odule
    allows the user to onvest in the stock of their choice
    @param stock choice takes the stock number that the user chose and allows
    user to invest in it
    @param price - drops down array price
    @param name - drops down the array name
    @return returns how many shares theu wnat to purchase
    */
    
    public static int investingModule(int x, double y, double [] price, 
            String [] names)
    {
        //creating new scanner object
        Scanner scanN4 = new Scanner(System.in);
        
        //telling user what stock they chose
        System.out.println("\nYou chose the stock "+names[x]+" at the share "
                + "price of "+price[x]+".");
        
        //initialising outside to use in while condition
        int shareNum;
        
        //using do while to allow user to try again if balance is not sufficient
        do
        {
            //asking user how many shares they want
            System.out.println("How many shares of "+names[x]+" do you want to buy?"
                + "\nPartial shares are not available for investments.");
        
            //scanning users input
            shareNum = scanN4.nextInt();
        
            //making if stament to make sure user has enough funds to invest in stock
            if(y<shareNum*price[x])
            {
                System.out.println("\nYou do not have enough money to buy that "
                    + "many shares.");
            }
            else
            {
            //letting user know what they invested
            System.out.println("\nYou have selected "+shareNum+" of "+names[x]+".");
            }
            
        }while(y<shareNum*price[x]);
        
        return shareNum;
    }
    
    /*
    Method - simulation module
    allows the user to invest in the stock of their choice
    @param stock choice takes the stock number that the user chose and allows
    user to invest in it
    @param price - drops down array price
    @param name - drops down the array name
    @param stock holdings - dropping down the holdings array
    */
    
    public static double stockSimulation(double [] prices, String [] names, 
            double holdings, int x, int y) throws InterruptedException
    {
        //creating scanner object
        Scanner scanS = new Scanner(System.in);
        
        //creating new decimal formatter
        DecimalFormat dec3 = new DecimalFormat("$00.00");
        
        //telling user about the simulation of the stocks
        System.out.println("\nNow we will do a 1 day simulation of your "
                + "invested stocks.\nAfter the 1 day you will se the value of"
                + " your shares.");
        
        //initializing variavle that will be used for return statement
        double finalPrice = 0;
        
            //creating a switch statement to sort through
            switch(x)
            {
                case 0: 
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[0]+" simulation. Inital share price "
                        +dec3.format(prices[0])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    double factor, factStock, factStock2;
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    String ans;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.002);
                                factStock = factor*prices[0];
                                factStock2 = prices[0]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.002);
                                factStock = factor*prices[0];
                                factStock2 = prices[0]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[0]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 0;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");
                            
                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[0]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
                
                case 1:
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[1]+" simulation. Inital share price "
                        +dec3.format(prices[1])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.003);
                                factStock = factor*prices[1];
                                factStock2 = prices[1]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.003);
                                factStock = factor*prices[1];
                                factStock2 = prices[1]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[1]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 1;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");

                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[1]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
                
                case 2:
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[2]+" simulation. Inital share price "
                        +dec3.format(prices[2])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.004);
                                factStock = factor*prices[2];
                                factStock2 = prices[2]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.004);
                                factStock = factor*prices[2];
                                factStock2 = prices[2]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[2]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 1;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");
                            
                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[2]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
                
                case 3:
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[3]+" simulation. Inital share price "
                        +dec3.format(prices[3])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.001);
                                factStock = factor*prices[3];
                                factStock2 = prices[3]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.001);
                                factStock = factor*prices[3];
                                factStock2 = prices[3]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[3]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 1;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");
                            
                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[3]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
                
                case 4:
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[4]+" simulation. Inital share price "
                        +dec3.format(prices[4])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.0045);
                                factStock = factor*prices[4];
                                factStock2 = prices[4]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.0045);
                                factStock = factor*prices[4];
                                factStock2 = prices[4]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[4]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 1;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");
                            
                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[4]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
                
                    //break so switch dfoes not go through all cases
                case 5:
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[5]+" simulation. Inital share price "
                        +dec3.format(prices[5])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.006);
                                factStock = factor*prices[5];
                                factStock2 = prices[5]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.006);
                                factStock = factor*prices[5];
                                factStock2 = prices[5]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[5]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 1;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");
                            
                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[5]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
                
                case 6:
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[6]+" simulation. Inital share price "
                        +dec3.format(prices[6])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.002);
                                factStock = factor*prices[6];
                                factStock2 = prices[6]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.002);
                                factStock = factor*prices[6];
                                factStock2 = prices[6]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[6]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 1;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");
                            
                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[6]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
                
                case 7:
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[7]+" simulation. Inital share price "
                        +dec3.format(prices[7])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.003);
                                factStock = factor*prices[7];
                                factStock2 = prices[7]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.003);
                                factStock = factor*prices[7];
                                factStock2 = prices[7]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[7]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 1;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");

                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[7]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
                
                case 8:
                    //telling the user their holdings and their stock invested in
                    System.out.println(names[8]+" simulation. Inital share price "
                        +dec3.format(prices[8])+".\nYour holdings are "+
                        dec3.format(holdings));
                    //initializing outside to user outside for loop
                    factor = 0;
                    factStock = 0;
                    factStock2 = 0;
                    
                    do
                    {
                        //using for loop to simulate 1 day = 6.5 hours 
                        //=390min = 23400s per 5 secinds change = 4680 iterarions
                        for (int i = 1; i <= 4680; i++) 
                        {
                            //using math.random to see if stock goes down or up
                            int upDown = (int)(1*Math.random()*100);
        
                            //initializing outside
                            boolean up;
        
                            //using if statement to see if it goes up or down
                            //up = stock goes up, down = stock goes down
                            if(upDown>=50)
                            {
                            up = true;
                            }else
                            {
                            up = false;
                            }
                        
                            //using math.random to create the random factor
                            //using 0.0001 - 0.002 as a percentage
                            //range depends on risk factor of the stock
                            //subtracting if up = true and adding if up = false
                            //if its up stock goes up if its down stock goes down
                            if(up==true)
                            {
                                factor = (0.0001+Math.random()*0.004);
                                factStock = factor*prices[8];
                                factStock2 = prices[8]-factStock;
                            }else if(up==false)
                            {
                                factor = (0.0001+Math.random()*0.004);
                                factStock = factor*prices[8];
                                factStock2 = prices[8]+factStock;
                            }
                            //upDown variable will change every iteration as well
                            //as the range of fluctuation of the stock
                        }
                        
                        //calculating final price of the stock
                        finalPrice = factStock2*y;
                        
                        //telling user the result of the simulation
                        System.out.println("\nAfter simulation of "+names[8]+". "
                                + "The share "
                            + "price is "+dec3.format(factStock2)+".\nTherefore your "
                            + "holdings in the stock is "+dec3.format(finalPrice));
                    
                        //asking the user if they want to sell the stock or simulate
                        System.out.println("\nWould you like to sell your shares now."
                            + "\nOr would you like to simulate again. (Y/N)");
                    
                        //scanning user input
                        ans = scanS.nextLine();
                    
                        //creating counter to see how many days user simulated
                        int count = 1;
                        
                        //using if statement to tell user about their choice
                        if (ans.equalsIgnoreCase("y")) 
                        {
                            System.out.println("\nSimulation Software Processing...");
                            //loading software
                            //importing "throws InterruptedException" to use 
                            //Thread.sleep();
                            //using Thread.sleep(x); where x is time delayed in 
                            //milliseconds
                            Thread.sleep(500);
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.println("");
        
                            System.out.print("\nLoading");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
        
                            System.out.println("");
                            System.out.println("\nDone!");
                            
                        }else
                        {
                            System.out.println("\nYou have sold your shares of "+
                                    names[8]+".\nThe share price is "+dec3.
                                    format(factStock2)+". Your holdings are now "
                                    +dec3.format(finalPrice)+".");
                        }
                        
                    }while(ans.equalsIgnoreCase("y"));
                    //break so switch dfoes not go through all cases
                    break;
               
        }
        
        return finalPrice;
    }
}
