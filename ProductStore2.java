import java.util.*;
public class ProductStore2 {
    public static void main(String[] args){
        Scanner Var2=new Scanner(System.in);
        System.out.println("-----Welecome to our Shop.-----");
        System.out.println("How may i help you:");
        System.out.println("Our Product Categories:");
        System.out.println("Electronic");
        System.out.println("Furniture");
        System.out.println("Home applinances");
        System.out.println("Eco-friendlly products");
        System.out.println("Travel accessories");

        System.out.println("Choose your product category:");

        Integer SelectedProductCategory=Var2.nextInt();


        
        switch(SelectedProductCategory){
            case 1:
                System.out.println("You choose Electronic category.");
                System.out.println("Electronic Products");
                System.out.println("Laptop");
                System.out.println("Television");
                System.out.println("Referigerator");
                System.out.println("Monitor");
                System.out.println("Tablet");

                System.out.println("Choose your Product:");
                Integer SelectedProduct=Var2.nextInt();

                switch (SelectedProduct) {
                    case 1:
                        System.out.println("You choose Laptop");
                        double LaptopPrice=30000;
                        System.out.println("Laptop:"+LaptopPrice);
                        double firstproduct=ProductDiscount();
                        break;

                    case 2:
                        System.out.println("You choose Television");
                        double TelevisionPrice=45000; 
                        System.out.println("Television:"+TelevisionPrice);
                        double secondproduct=ProductDiscount();
                        break;

                    case 3:
                        System.out.println("You choose Referigerator");
                        double ReferigeratorPrice=35000;
                        System.out.println("Refeigerator:"+ReferigeratorPrice);
                        double thirdproduct=ProductDiscount();
                        break;

                    case 4:
                        System.out.println("You choose Monitor");
                        double MonitorPrice=20000;
                        System.out.println("Monitor:"+MonitorPrice);
                        double fourthproduct=ProductDiscount();
                        break;

                    case 5:
                        System.out.println("You choose Tablet");
                        double TabletPrice=15000;
                        System.out.println("Tablet:"+TabletPrice);
                        double fifthproduct=ProductDiscount();
                        break;
                    default:
                        System.out.println("Product is not available.");
                        break;
                }
                break;

            case 2:
                System.out.println("You choose Furniture category");
                System.out.println("Furniture Products:");
                System.out.println("Shelf");
                System.out.println("Drawer");
                System.out.println("Mattress");
                System.out.println("Sofa");
                System.out.println("Wardrobe");

                System.out.println("Choose your Product:");
                Integer SelectedProduct2=Var2.nextInt();

                switch(SelectedProduct2){
                    case 1:
                        System.out.println("You choose Shelf.");
                        double ShelfPrice=25000;
                        System.out.println("Shelf:"+ShelfPrice);
                        double firstproduct=ProductDiscount();
                        break;
                    case 2:
                        System.out.println("You choose Drawer.");
                        double DrawerPrice=30000;
                        System.out.println("Drawer:"+DrawerPrice);
                        double secondproduct=ProductDiscount();
                        break;
                    case 3:
                        System.out.println("You choose Mattress.");
                        double MattressPrice=50000;
                        System.out.println("Mattress:"+MattressPrice);
                        double thirdproduct=ProductDiscount();
                        break;
                    case 4:
                        System.out.println("You choose Sofa.");
                        double SofaPrice=70000;
                        System.out.println("Sofa:"+SofaPrice);
                        double fourthproduct=ProductDiscount();
                        break;
                    case 5:
                        System.out.println("You choose Wardrobe.");
                        double WardrobePrice=32000;
                        System.out.println("Wardrobe:"+WardrobePrice);
                        double fifthproduct=ProductDiscount();
                        break;
                    default:
                        System.out.println("Product is not available.");

                }
                break;
            
            case 3:
                System.out.println("You choose Home-appliances category.");
                System.out.println("Home-appliances Products");
                System.out.println("Water cooler");
                System.out.println("Oven");
                System.out.println("Air conditoner(AC)");
                System.out.println("Water Purifier");
                System.out.println("Mop");

                System.out.println("Choose your product:");
                Integer SelectedProduct3=Var2.nextInt();

                switch(SelectedProduct3){
                    case 1:
                        System.out.println("You choose Water cooler.");
                        double WatercoolerPrice=2500;
                        System.out.println("WaterCooler:"+WatercoolerPrice);
                        double firstproduct=ProductDiscount();
                        break;
                    case 2:
                        System.out.println("You choose Oven.");
                        double OvenPrice=1849;
                        System.out.println("Oven:"+OvenPrice);
                        double secondproduct=ProductDiscount();
                        break;
                    case 3:
                        System.out.println("You choose Air conditoner(AC).");
                        double AirConditionerPrice=26000;
                        System.out.println("Air conditoner(AC):"+AirConditionerPrice);
                        double thirdproduct=ProductDiscount();
                        break;
                    case 4:
                        System.out.println("You choose Water Purifier.");
                        double WaterpurifierPrice=20000;
                        System.out.println("Water purifier:"+WaterpurifierPrice);
                        double fourthproduct=ProductDiscount();
                        break;
                    case 5:
                        System.out.println("You choose Mop.");
                        double MopPrice=1441;
                        System.out.println("Mop:"+MopPrice);
                        double fifthproduct=ProductDiscount();
                    default:
                        System.out.println("Product is not available.");



                }
                break;

            case 4:
                System.out.println("You choose Eco-friendlly Products.");
                System.out.println("Eco-friendlly Products");
                System.out.println("Reusable Shopping Bags");
                System.out.println("Bamboo cutting boards");
                System.out.println("Dishwashing Liquid");
                System.out.println("Floor Cleaner");
                System.out.println("Bamboo Toothbrushes");

                System.out.println("Choose your product:");
                Integer SelectedProduct4=Var2.nextInt();

                switch(SelectedProduct4){
                    case 1:
                        System.out.println("Reusable Shopping Bags");
                        double ShoppingBagsPrice=500;
                        System.out.println("ShoppingBags:"+ShoppingBagsPrice);
                        double firstproduct=EcofriendllyProducts();
                        break;
                    case 2:
                        System.out.println("Bamboo cutting boards");
                        double BamboocuttingboardPrice=250;
                        System.out.println("Bamboo cutting boards:"+BamboocuttingboardPrice);
                        double secondproduct=EcofriendllyProducts();
                        break;
                    case 3:
                        System.out.println("Dishwashing Liquid");
                        double DishwashingliquidPrice=210;
                        System.out.println("Dishwashing Liquid:"+DishwashingliquidPrice);
                        double thirdproduct=EcofriendllyProducts();
                        break;
                    case 4:
                        System.out.println("Floor Cleaner");
                        double FloorcleanerPrice=175;
                        System.out.println("Floor Cleaner:"+FloorcleanerPrice);
                        double fourthproduct=EcofriendllyProducts();
                        break;
                    case 5:
                        System.out.println("Bamboo toothbrushes");
                        double BambootoothbrushesPrice=250;
                        System.out.println("Bamboo toothbrushes:"+BambootoothbrushesPrice);
                        double fifthproduct=EcofriendllyProducts();
                        break;
                    default:
                        System.out.println("Product is not available.");
                
                }
                break;
            case 5:
                System.out.println("You choose travel accessories.");
                System.out.println("Travel Accessoires");
                System.out.println("Neck Pillow");
                System.out.println("TravelPackaging Organizer");
                System.out.println("Mobile device Universal charger");
                System.out.println("Universal Travel adapter");
                System.out.println("Wireless Headphones");

                System.out.println("Choose your Product:");
                Integer SelectedProduct5=Var2.nextInt();

                switch(SelectedProduct5){
                    case 1:
                        System.out.println("You choose Neck Pillow");
                        double NeckpillowPrice=600;
                        System.out.println("Neck Pillow:"+NeckpillowPrice);
                        double firstproduct=ProductDiscount();
                        break;
                    case 2:
                        System.out.println("You choose TravelPackaging Organizer.");
                        double TravelPackagingOrganizerPrice=1000;
                        System.out.println("Travel Packaging Organizer:"+TravelPackagingOrganizerPrice);
                        double secondproduct=ProductDiscount();
                        break;
                    case 3:
                        System.out.println("You choose Mobile device Universal charger.");
                        double MobiledeviceUniversalchargerPrice=5000;
                        System.out.println("Mobile device Universal charger:"+MobiledeviceUniversalchargerPrice);
                        double thirdproduct=ProductDiscount();
                        break;
                    case 4:
                        System.out.println("You choose Universal Travel adapter.");
                        double UniversaltraveladapterPrice=259;
                        System.out.println("Universal travel adapter:"+UniversaltraveladapterPrice);
                        double fourthproduct=ProductDiscount();
                        break;
                    case 5:
                        System.out.println("You choose wireless Headphone.");
                        double WirelessheadphonePrice=29500;
                        System.out.println("Wireless Headphone:"+WirelessheadphonePrice);
                        double fifthproduct=ProductDiscount();
                    default:
                        System.out.println("This Product is not available.");
                }
            default:
                System.out.println("This Category is not found.");



        }

       Var2.close();
    }
    public static double ProductDiscount(){
        
        Scanner Var2=new Scanner(System.in);
        System.out.println("Selected Product Price");
        Integer SelectedProductPrice=Var2.nextInt();
        if (SelectedProductPrice>25000){
            double Discount=SelectedProductPrice*0.10;
            System.out.println("Discount on Product:"+Discount);
            double GST=SelectedProductPrice*0.18;
            System.out.println("GST:"+GST);
            Integer TotalAmount=(int) (SelectedProductPrice+GST);
            System.out.println("Total Amount:"+TotalAmount);
            
            double SGST=SelectedProductPrice*0.09;
            System.out.println("SGST:"+SGST);
            double CGST=SelectedProductPrice*0.09;
            System.out.println("CSGT:"+CGST);

        }else{
            double Discount=SelectedProductPrice*0.05;
            System.out.println("Discount on Product:"+Discount);
            double GST=SelectedProductPrice*0.18;
            System.out.println("GST:"+GST);
            Integer TotalAmount=(int) (SelectedProductPrice+ GST);
            System.out.println("Total Amount:"+TotalAmount);

            double SGST=SelectedProductPrice*0.09;
            System.out.println("SGST:"+SGST);
            double CGST=SelectedProductPrice*0.09;
            System.out.println("CGST:"+CGST);
        }
        return SelectedProductPrice;
    }

    public static double EcofriendllyProducts(){
        Scanner Var2=new Scanner(System.in);
        System.out.println("Selected Product Price:");
        Integer SelectedProductPrice=Var2.nextInt();
        if (SelectedProductPrice>=500){
            double Discount=SelectedProductPrice*0.10;
            System.out.println("Discount on Product:"+Discount);
            double GST=SelectedProductPrice*0.05;
            System.out.println("GST:"+GST);
            Integer TotalAmount=(int) (SelectedProductPrice+GST);
            System.out.println("Total Amount:"+TotalAmount);

            double SGST=SelectedProductPrice*0.025;
            System.out.println("SGST:"+SGST);
            double CGST=SelectedProductPrice*0.025;
            System.out.println("CGST:"+CGST);
        }else{
            double Discount=SelectedProductPrice*0.05;
            System.out.println("Discount on Product:"+Discount);
            double GST=SelectedProductPrice*0.05;
            System.out.println("GST:"+GST);
            Integer TotalAmount=(int) (SelectedProductPrice+GST);
            System.out.println("Total Amount:"+TotalAmount);

            double SGST=SelectedProductPrice*0.025;
            System.out.println("SGST:"+SGST);
            double CGST=SelectedProductPrice*0.025;
            System.out.println("CGST:"+CGST);
        }
        return SelectedProductPrice;
        
    }
   
}


    

