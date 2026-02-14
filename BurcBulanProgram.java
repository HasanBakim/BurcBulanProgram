import java.util.Scanner;
public class BurcBulanProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int month, day;

        System.out.print("Doğduğunuz Ayı Rakamlar ile Giriniz:");
        month = input.nextInt();

        System.out.print("Doğduğunuz Günü Rakamlar ile Giriniz:");
        day = input.nextInt();

        switch(month){
            case 1:
                if((day >= 1) && (day <= 31 )){
                    if((day >= 1) && (day <= 21)){
                        System.out.print("Oğlak Burcu");
                    } else{
                        System.out.print("Kova Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz!");
                }
                break;
            case 2:
                if((day >= 1) && (day <= 28)){
                    if((day >= 1) && (day <= 19)){
                        System.out.print("Kova Burcu");
                    } else{
                        System.out.print("Balık Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz!");
                }
                break;
            case 3:
                if((day >= 1) && (day <= 31)){
                    if((day >= 1) && (day <= 20)){
                        System.out.print("Balık Burcu");
                    } else{
                        System.out.print("Koç Burcu");
                    }
                }else {
                    System.out.print("Geçersiz Bir Gün Girdiniz!");
                }
                break;
            case 4:
                if((day >= 1) && (day <= 30)){
                    if((day >= 1) && (day <= 20)){
                        System.out.print("Koç Burcu");
                    } else{
                        System.out.print("Boğa Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz!");
                }
                break;
            case 5:
                if((day >= 1) && (day <= 31)){
                    if((day >= 1) && (day <= 21)){
                        System.out.print("Boğa Burcu");
                    } else{
                        System.out.print("İkizler Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz");
                }
                break;
            case 6:
                if((day >= 1) && (day <= 30)){
                    if((day >= 1) && (day <= 22)){
                        System.out.print("İkizler Burcu");
                    } else{
                        System.out.print("Yengeç Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz");
                }
                break;
            case 7:
                if((day >= 1) && (day <= 31)){
                    if((day >= 1) && (day <= 22)){
                        System.out.print("Yengeç Burcu");
                    } else{
                        System.out.print("Aslan Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz");
                }
                break;
            case 8:
                if((day >= 1) && (day <= 31)){
                    if((day >= 1) && (day <= 22)){
                        System.out.print("Aslan Burcu");
                    } else{
                        System.out.print("Başak Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz");
                }
                break;
            case 9:
                if((day >= 1) && (day <= 30)){
                    if((day >= 1) && (day <= 22)){
                        System.out.print("Başak Burcu");
                    } else{
                        System.out.print("Terazi Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz!");
                }
                break;
            case 10:
                if((day >= 1) && (day <= 31)){
                    if((day >= 1) && (day <= 22)){
                        System.out.print("Terazi Burcu");
                    } else{
                        System.out.print("Akrep Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz!");
                }
                break;
            case 11:
                if((day >= 1) && (day <= 30)){
                    if((day >= 1) && (day <= 21)){
                        System.out.print("Akrep Burcu");
                    } else{
                        System.out.print("Yay Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz!");
                }
                break;
            case 12:
                if((day >= 1) && (day <= 31)){
                    if((day >= 1) && (day <= 21)){
                        System.out.print("Yay Burcu");
                    } else{
                        System.out.print("Oğlak Burcu");
                    }
                } else{
                    System.out.print("Geçersiz Bir Gün Girdiniz!");
                }
                break;
            default:
                System.out.print("Geçersiz Bir Ay Girdiniz!");
                

        }
    }
    
}
