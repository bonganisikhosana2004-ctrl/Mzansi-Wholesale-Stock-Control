import java.util.Random;
import java.util.Scanner;
import java.text.DecimalFormat;

public class StockControlApp
{
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args)
    {
        DecimalFormat df = new DecimalFormat("0.00");

        String[] productCodes = {"P101", "P102", "P103", "P104", "P105", "P106"};
        String[] productNames = {"Maize Meal 10kg", "Cooking Oil 2L", "Brown Bread",
                                  "Full Cream Milk 1L", "Rice 5kg", "Sugar 2.5kg"};
        double[] unitPrices = {119.99, 64.50, 18.00, 21.50, 89.00, 52.75};
        int[] daysTpExpiry = new int[productCodes.length];
        int[] quantities = new int[productCodes.length];
        String[] stockAction = new String[productCodes.length];

        populateDaysToExpiry(daysTpExpiry);
        populateQuantities(productCodes, quantities);
        determineStockAction(daysTpExpiry, quantities, stockAction);

        char option;
        do
        {
            option = Character.toUpperCase(getUserOption());

            switch(option)
            {
                case '1':
                case 'D':
                    displayAllProducts(productCodes, productNames, unitPrices,
                                       daysTpExpiry, quantities, stockAction);
                    break;

                case '2':
                case 'S':
                    System.out.print("Enter the product code to search for: ");
                    String code = input.next();
                    int index = searchProduct(code, productCodes);

                    if(index != -1)
                    {
                        System.out.println("Code\t: " + productCodes[index] +
                            "\nProduct\t: " + productNames[index] +
                            "\nDays\t: " + daysTpExpiry[index] +
                            "\nQuantity: " + quantities[index] +
                            "\nAction\t: " + stockAction[index]);
                    }
                    else
                    {
                        System.out.println("Product code " + code + " not found.");
                    }
                    break;

                case '3':
                case 'V':
                    double total = calculateStockValue(unitPrices, quantities);
                    System.out.println("Total Stock value: R" + df.format(total));
                    break;

                case '4':
                case 'O':
                    sortByPrice(productCodes, productNames, unitPrices,
                                daysTpExpiry, quantities, stockAction);
                    displayAllProducts(productCodes, productNames, unitPrices,
                                       daysTpExpiry, quantities, stockAction);
                    break;

                case '5':
                case 'L':
                    int lowestIndex = determineLowestQuantity(quantities);
                    int highestIndex = determineHighestQuantity(quantities);
                    System.out.println("\nLowest quantity: " + productNames[lowestIndex] +
                        " (" + quantities[lowestIndex] + " units)" +
                        "\nHighest quantity: " + productNames[highestIndex] +
                        " (" + quantities[highestIndex] + " units)");
                    break;

                case '6':
                case 'A':
                    double averageQuantity = calculateAverageQuantity(quantities);
                    System.out.println("Average quantity in stock: " +
                                       df.format(averageQuantity) + " units");
                    break;

                case '7':
                case 'X':
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1/D, 2/S, 3/V, " +
                                       "4/O, 5/L, 6/A or 7/X.");
            }
            System.out.println();
        }
        while(option != '7' && option != 'X');

        System.out.println("Goodbye!!!");
    }

    public static void populateDaysToExpiry(int[] daysTpExpiry)
    {
        Random rand = new Random();
        for(int i = 0; i < daysTpExpiry.length; i++)
        {
            daysTpExpiry[i] = rand.nextInt(30) + 1;
        }
    }

    public static void populateQuantities(String[] productCodes, int[] quantities)
    {
        for(int i = 0; i < productCodes.length; i++)
        {
            System.out.print("Enter the quantity in stock for " + productCodes[i] + ": ");
            int quantity = input.nextInt();

            while(!validateQuantity(quantity))
            {
                System.out.println("Invalid quantity. Please enter a value from 0 to 500.");
                System.out.print("Enter the quantity in stock for " + productCodes[i] + ": ");
                quantity = input.nextInt();
            }
            quantities[i] = quantity;
        }
    }

    private static boolean validateQuantity(int quantity)
    {
        return quantity >= 0 && quantity <= 500;
    }

    public static char getUserOption()
    {
        System.out.println("\n==== MZANSI WHOLESALE ====" +
            "\n1/D - Display all products" +
            "\n2/S - Search for a product" +
            "\n3/V - Display total stock value" +
            "\n4/O - Sort products by price" +
            "\n5/L - Display lowest and highest quantity" +
            "\n6/A - Display average quantity" +
            "\n7/X - Exit");
        System.out.print("Enter your option: ");
        return input.next().charAt(0);
    }

    public static void determineStockAction(int[] daysTpExpiry, int[] quantities,
                                            String[] stockAction)
    {
        for(int i = 0; i < daysTpExpiry.length; i++)
        {
            if(daysTpExpiry[i] <= 7 && quantities[i] >= 20)
                stockAction[i] = "Discount Sale";
            else if(daysTpExpiry[i] <= 7 && quantities[i] < 20)
                stockAction[i] = "Sell Normally";
            else if(daysTpExpiry[i] >= 8 && quantities[i] < 15)
                stockAction[i] = "Reorder";
            else if(daysTpExpiry[i] >= 8 && quantities[i] >= 15 && quantities[i] <= 100)
                stockAction[i] = "Sufficient";
            else
                stockAction[i] = "Overstocked";
        }
    }

    public static int searchProduct(String code, String[] productCodes)
    {
        int index = -1;
        for(int i = 0; i < productCodes.length; i++)
        {
            if(code.equalsIgnoreCase(productCodes[i]))
            {
                index = i;
                break;
            }
        }
        return index;
    }

    public static double calculateStockValue(double[] unitPrices, int[] quantities)
    {
        double total = 0.0;
        for(int i = 0; i < unitPrices.length; i++)
            total += unitPrices[i] * quantities[i];
        return total;
    }

    public static void displayAllProducts(String[] productCodes, String[] productNames,
                                          double[] unitPrices, int[] daysTpExpiry,
                                          int[] quantities, String[] stockAction)
    {
        System.out.println("Code\tProduct\t\t\tPrice (R)\tDays\tQty\tAction");
        for(int i = 0; i < productCodes.length; i++)
        {
            System.out.println(productCodes[i] + "\t" + productNames[i] + "\t\t" +
                unitPrices[i] + "\t\t" + daysTpExpiry[i] + "\t" +
                quantities[i] + "\t" + stockAction[i]);
        }
    }

    public static void sortByPrice(String[] productCodes, String[] productNames,
                                   double[] unitPrices, int[] daysTpExpiry,
                                   int[] quantities, String[] stockAction)
    {
        for(int i = 0; i < unitPrices.length - 1; i++)
        {
            for(int j = 0; j < unitPrices.length - 1 - i; j++)
            {
                if(unitPrices[j] > unitPrices[j + 1])
                {
                    double tempPrice = unitPrices[j];
                    unitPrices[j] = unitPrices[j + 1];
                    unitPrices[j + 1] = tempPrice;

                    String tempCode = productCodes[j];
                    productCodes[j] = productCodes[j + 1];
                    productCodes[j + 1] = tempCode;

                    String tempName = productNames[j];
                    productNames[j] = productNames[j + 1];
                    productNames[j + 1] = tempName;

                    int tempDays = daysTpExpiry[j];
                    daysTpExpiry[j] = daysTpExpiry[j + 1];
                    daysTpExpiry[j + 1] = tempDays;

                    int tempQuantity = quantities[j];
                    quantities[j] = quantities[j + 1];
                    quantities[j + 1] = tempQuantity;

                    String tempAction = stockAction[j];
                    stockAction[j] = stockAction[j + 1];
                    stockAction[j + 1] = tempAction;
                }
            }
        }
    }

    public static int determineLowestQuantity(int[] quantities)
    {
        int lowestIndex = 0;
        for(int i = 1; i < quantities.length; i++)
            if(quantities[lowestIndex] > quantities[i])
                lowestIndex = i;
        return lowestIndex;
    }

    public static int determineHighestQuantity(int[] quantities)
    {
        int highestIndex = 0;
        for(int i = 1; i < quantities.length; i++)
            if(quantities[highestIndex] < quantities[i])
                highestIndex = i;
        return highestIndex;
    }

    public static double calculateAverageQuantity(int[] quantities)
    {
        double totalQuantity = 0.0;
        for(int i = 0; i < quantities.length; i++)
            totalQuantity += quantities[i];
        return totalQuantity / quantities.length;
    }
}
