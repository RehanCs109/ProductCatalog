import java.util.Scanner;
class Product{
    private int num;
    Product(){
        System.out.println("Press 1 = > Cloth");
        System.out.println("Press 2 = > Shoes");
        System.out.println("Press 3 = > Perfumes");
        System.out.println("Press 4 = > Exit");
    }
    public void setchoice(int num){
        this.num=num;
    }
    public int getChoice(){
        return num;
    }
    public void showBrand(){
        boolean a=true;
        if(a){
            switch(num){
                case 1: {
                    System.out.println("___++++____++++____++++____");
                    System.out.println("____Clothing brands_____");
                    System.out.println("1_Gul E AHMAD");
                    System.out.println("2_GRACE");
                    System.out.println("3_BOSKI");
                    System.out.println("4_ KHADI");
                    System.out.println("Etc.....");
                    System.out.println("___++++____++++____++++____");
                    break;
                }
                case 2: {
                    System.out.println("___++++____++++____++++____");
                    System.out.println("____Shoes Brand_____");
                    System.out.println("1_NIKE");
                    System.out.println("2_PUMA");
                    System.out.println("3_SCATCHER");
                    System.out.println("4_ ADIDAS");
                    System.out.println("Etc.....");
                    System.out.println("___++++____++++____++++____");
                    break;
                }
                case 3: {
                    System.out.println("___++++____++++____++++____");
                    System.out.println("____Perfume brands_____");
                    System.out.println("1_JANAN");
                    System.out.println("2_MURSHID");
                    System.out.println("3_DE_BLUE");
                    System.out.println("4_GUCCII");
                    System.out.println("Etc.....");
                    System.out.println("___++++____++++____++++____");
                    break;
                }
                case 4:{
                    System.out.println("Exiting....");
                    break;

                }
            }
        }
    }
}
class ProductRate extends Product{
    boolean b =true;
    @Override
    public void showBrand(){
        int a=getChoice();
        System.out.println("price list of each product");
        switch(a){
            case 1:{
                System.out.println("GUL AHMAD -----> 5000Rs");
                System.out.println("GRACE -------> 4350Rs");
                System.out.println("BOSKI -------> 15000Rs");
                System.out.println("KHADI --------> 7000Rs") ;
                break;
            }
            case 2:{
                System.out.println("NIKE --------> 24050Rs");
                System.out.println("PUMA ---------> 4950Rs");
                System.out.println("SCATCHER ------> 2300Rs");
                System.out.println("ADIDAS - ----> 12000Rs") ;
                break;
            }
            case 3:{
                System.out.println("JANAN -------> 5480Rs");
                System.out.println("MURSHID ------> 2550Rs");
                System.out.println("DE BLUE  -----> 1000Rs");
                System.out.println("GUCCI ---------> 4500Rs") ;
                break;
            }
            case 4:{
                System.out.println("Exiting...");
                break;
            }
            default:{
                System.out.println("Invalid choice : ");
            }
        }
    }
}
class BuyItems extends ProductRate{
    String[] boughtItems;
    int [] itemPrices=new int [10];

    private String name;
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void buy(String arr[]){
        boughtItems=arr;
    }

    public void setPrices(int prices[]){
        itemPrices=prices;
    }
}
class GeneralReciept extends BuyItems{
    int total=0;
    public void reciept(){
        System.out.println("____+++___+++___+++___+++____+++___");
        System.out.println("=====____====____====____====____====");
        System.out.println("======== USER RECIEPT =========");
        System.out.println("CUSTOMER NAME ====> "+getName());
        System.out.println("BOUGHT ITEMS ===>");
        for(int i=0;i<boughtItems.length;i++){
            total += itemPrices[i];
            System.out.println(boughtItems[i] + " =====> " + itemPrices[i]);
        }
        System.out.println("TOTAL AMOUNT =====> "+total);
    }
}
public class Assignment1 {
    public static void main(String[]args){
        //  BuyItems obj=new GeneralReciept();
    /* Jaisa kai jb mai parentclas ka reference daikr child class ka
    object bnaonga to wo method call krskoon jo ya to parent class mai hoo ya to dono ho
     agr parent class mai nhi hai too mai usko aisai call nhi krskta jiski waja
     sai mujhai dosra object banana praiga child class ka refenrence daikr
     jis ki madad sai mai koi bhi method call krskta hooon kisi bhi class mai hoo
      aor agr mai do object bana ta hooon aik wo jis mai parent class ka refenrece ho dsora
      wo jis mai child class ka refenrece ho aor object bhi child class ka hoga obviously
      to merai pass constructor bana hoa parent class mai hai  wo do mrtaba bnaiga jo kai messy lgaiga jis 
      ki waja sai code over hojaiga
       */
        GeneralReciept obj=new GeneralReciept();
        System.out.print("Enter your choice: ");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        sc.nextLine();
        obj.setchoice(num);
        obj.showBrand();
        System.out.print("Enter your name: ");
        String name=sc.nextLine();
        System.out.print("Enter number of items that you have bought: ");
        int item=sc.nextInt();
        sc.nextLine();
        String[] shopping= new String[item];
        for(int i=0;i<shopping.length;i++){
            shopping[i]=sc.nextLine();
        }
        System.out.print("Enter the amount ");
        int priceList[]=new int[item];
        for(int i=0;i<priceList.length;i++){
            priceList[i]=sc.nextInt();
        }
        obj.setName(name);
        obj.buy(shopping);
        obj.setPrices(priceList);
        obj.reciept();
    }
}