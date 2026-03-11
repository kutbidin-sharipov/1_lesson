
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


       Car car = new Car();
     car.name="Mers";
     car.model="Sprinter" ;
     car.colour="White";
     car.price=15000;
     car.volume=5.5;
        System.out.println("Name:"+car.name+ "\n Model: "+car.model+"\nColour:"+car.colour+"\nPrice :"
                +car.price+"\nVolume:"+car.volume);




    }

}






















        /*
        Scanner scanner = new Scanner(System.in);
     int san = scanner.nextInt();
        for (int i = 1; i < san ; i++) {
            if (i %1==0){
                System.out.println(i); */


        /*
        multiplicationMethod(4,6);



    }  public static void multiplicationMethod(int start , int end ){
        for (int i = start; i <= end ; i++) {
      System.out.println("Кобойтуу таблица чыгар:" +i);
            for (int j = 1; j <=10; j++) {
                System.out.println(i+ "*" + j + "=" + (i*j));
            }


        }*/






















/*  20- задание

        int[] numbers = {1, 2, 9, 3, 5};

        System.out.println(checkNine(numbers));

    }

    public static boolean checkNine(int[] array) {

        int limit = Math.min(4, array.length);

        for (int i = 0; i < limit; i++) {

            if (array[i] == 9) {
                return true;

            }
        }
        return false;  */



/*  19-задание
  int[] nambers ={1,2,3,4,4,4,5,5,5};
  System.out.println(checkThree(nambers));

    }  public static boolean checkThree(int[] array){
        for (int i = 0; i < array.length -2; i++) {
            if (array[i] == array[i + 1] && array[i] == array[i+2]){
                return true;
            }
        }
        return false; */



/*  18-задание

System.out.println(repeatWord("салам ",4));
    }

    public static String repeatWord(String woid,int n){
        String result = " ";
        for (int i = 0; i < n; i++) {
            result = result + woid;
        }
        return result;  */


        /* 17задание
        int[] numbers = {5,12,43,55};
        System.out.println(jupNumber(numbers));

    }  public static boolean jupNumber (int[]array){
        for (int i = 0; i < array.length; i++) {
            if (array[i] <=0){
                return false;
            }

        }
        return true; */

        /*  //16-задание

    String[] names = {"Кутбидин", "Aзиз", "Жоодар", "Бека", "Амантур"};
System.out.println(checkName(names,"аман" ));

}
public static boolean checkName(String[] array, String name) {

    for (int i = 0; i < array.length; i++) {

        if (array[i].equals(name)) {
        }
        if (i % 2 == 0) {
            return true;

        }
    }

    return false;   */

   // 15-задание
        /*  System.out.println(gegDay(4));
        System.out.println(gegDay(3));
        System.out.println(gegDay(8));
        System.out.println(gegDay(7));
    }  public static String gegDay(int number){
        switch (number){
            case 1 :
                return "Пониделник";
            case 2 :
                return "Вторник";
            case 3:
                return "Среда";
            case 4:
                return "Чертверт";
            case 5:
                return "Пиятнитца";
            case 6 :
                return "Субота";
            case 7:
                return "Васкрисения";
            default:
                return "Мындай кун жок";
        }*/







   // 14-зфдание

  /*     int [] numbers = {1,2,3,4,5,6,};
        int []result = getEvenNamber(numbers);
        for (int n : result){
            System.out.println(n+"");
        }

    }

      public static int []getEvenNamber(int[] array) {
       int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                count++;
            }
        }

        int[] evenNumbers = new int[count];
        int index = 0;
       for (int i = 0; i < array.length; i++) {
           if (array[i] % 2 == 0) {
                evenNumbers[index] = array[i];
                index++;
            }
        }
       return evenNumbers;


    }


}

// 14-задание

        //  int[] numser = {5,10,15,20,25};
        // int result = sumBeforeK(numser,3);
  //System.out.println(result);
*/

    //} public static int sumBeforeK(int[] array,int k){
      //  int sum = 0;
        // for (int i = 0; i < k; i++) {
       // sum += array[i];
      //  }
         // return sum;




// 12-задание

    // int[] san = new int[20];
   //  Random random = new Random();
    //    for (int i = 0; i < san.length; i++) {
    //        san[i] = random.nextInt(50)+1;
         //   System.out.print(san[i] + " ");
       // }

   // }  public static void metodNamber(int[] san, int n){
    //    int num = 0;
   //     for (int i = 0; i < san.length; i++) {
    //        if (san[i] == n){
       //         num++;
      //      }
      //  }


        // 11-задание

      //  Random random = new Random();
       // int[] numbers = new int[10];
       // for (int i = 0; i < numbers.length; i++) {
   //         numbers[i] = random.nextInt(50) + 1;
      //  }
   //     myMetod(numbers);

   // }
   // public static void myMetod(int[] array) {

      //  System.out.println("20 дан чоң сандар:");

      //  for (int i = 0; i < array.length; i++) {
       //     if (array[i] > 20) {
     //           System.out.print(array[i] + " ");
     //       }
    //    }









// 10-задание
      //  boolean[] a = {true, false, true, true, false,true,};
     //  metodTrue(a);

    // } public static void metodTrue (boolean[] array  ){
    //    int san = 0;
    //    for (int i = 0; i < array.length; i++) {
    //        if (array[i]){
    //            san++;
    //        }
    //    }
     //   System.out.println("True элементтердин саны :" + san);
  //  }



      // 9-задание

   // int [] number = {3,7,9,0,2};
  //  System.out.println(teksherArray(number,5));
     //   System.out.println(teksherArray(number,10));

   // }     public static boolean teksherArray (int[] array ,int number) {

   //     for (int element : array) {
   //         if (element >= number) {
   //             return true;
       //     }
      //  } return false;





      // 8- задание

     //   Scanner scanner = new Scanner(System.in);
    //    System.out.print("Билеттердин саны : ");
     // int biletter = scanner.nextInt();
     // int igiliktuu = 0;
    //  int igiliksizBoluu = 0;
    //  while (biletter > 0){
    //      System.out.print("канча билет аласыз?  ");
    //      int otunuch = scanner.nextInt();

     //     if (otunuch <= biletter){
   //           biletter -= otunuch;
    //          igiliktuu++;
    //      }
    //      else {
    //          igiliksizBoluu++;
     //     }
    //  }
  //    System.out.println("Билеттерди алган адамдар :" + igiliktuu);
        //     System.out.println("Отказ кылган адамдар: " + igiliksizBoluu);






// 7 - задание

      //  Scanner sc = new Scanner(System.in);

      //  int a = sc.nextInt();
       // int b = sc.nextInt();

      //  while (a != b) {
       //     System.out.println("Сандар барабар эмес, кайра киргизиңиз:");
    //        a = sc.nextInt();
    //        b = sc.nextInt();
      //  }

      //  System.out.println("Сандар барабар болду!");




// 6- задание

       // Scanner sc = new Scanner(System.in);

       // int x = sc.nextInt();

      //  while (x > 0) {
      //      int number = sc.nextInt();
     //       x -= number;
      //  }

     //   System.out.println("Программа токтоду. x = " + x);


// 5-задание

    //    Scanner sc = new Scanner(System.in);

  //      int a = sc.nextInt();
  //      int b = sc.nextInt();
    //    int c = sc.nextInt();

     //   int temp;

   //     if (a > b) {
    //        temp = a;
    //        a = b;
    //        b = temp;
      //  }

      //  if (a > c) {
         //   temp = a;
        //    a = c;
      //      c = temp;
    //    }

      //  if (b > c) {
      //      temp = b;
       //     b = c;
       //     c = temp;
      //  }

       // System.out.println(a + " " + b + " " + c);


// 5- задание
    //    Scanner sc = new Scanner(System.in);

    //    int number = sc.nextInt();

    //    int bir = number % 10;
    //    int on = (number / 10) % 10;
       // int juz = number / 100;

      //  int sum = juz + on + bir;

     //   System.out.println(juz + " + " + on + " + " + bir + " = " + sum);


// 4- задание


      //  Scanner sc = new Scanner(System.in);

        // int number = sc.nextInt();

      //  if (number > 0) {
      //      System.out.println(number * 2);
     //   } else {
      //      System.out.println(number);
      //  }





// 3- задание


    //    Scanner scanner = new Scanner(System.in);
    //    System.out.println("uch orunduu san ber:");
     //   int number = scanner.nextInt();
    //    int bir = number % 10;
    //    int on = (number / 10) % 10;
     //   int juz = number / 100;
     //  System.out.println(((juz * 100) + " + " + (on * 10) + " + " + bir));



// 2- задание
     // Scanner scanner = new Scanner(System.in);

   // int number = scanner.nextInt();
    //    int a = number % 10;
     //   int b = (number / 10) % 10;
       // int c = number / 100;

 //  System.out.println(a + " " + b +" " + c);






  // 1- задание

      //  System.out.println(contains(5, 1, 2, 3, 4, 5));
  //  }

       // static boolean contains(int a, int... varargs) {
         //   for (int number : varargs) {
           //     if (number == a) {
         //           return true;
        //        }
//}
         //   return false;








//     int[] numbers = {10, 20, 30, 40};
//    double average = chislo(numbers);
//    System.out.println("Орточо мааниси: " + average);


//  }  static double chislo (int ... nambers) {
//    int sum = 0;
//    for (int n : nambers){
//        sum += n ;
//      }
//     return (double) sum / nambers.length;





// static void juptak (int ... san){
//   int jup = 0 ;
//   int tak = 0 ;
//    for (int n : san){
//       if (n %2 == 0){
//          jup++;
//      }else {
//      tak++;
//       }
//  }

// System.out.println("jup"+jup);
//   System.out.println("tak"+tak);
// }











    //    Scanner sc = new Scanner(System.in);

      //  System.out.print("Сөз жазыңыз: ");
   //     String input = sc.nextLine();

    //    String result = tekshir(input);

    //    System.out.println("Жыйынтык: " + result);

  //  }

     //   public static String tekshir (String soz){

        //    soz = soz.trim();

      //      soz = soz.toUpperCase();

       //     if (soz.contains("A")) {

        //        int index = soz.indexOf("A");

       //         return soz.substring(0, index);

        //    } else {
        //        return "Жок";
        //    }
       // }

















    //    Scanner scanner = new Scanner(System.in);
      //  System.out.print(" san kirgiz:");
    //    int namder = scanner.nextInt();

   //   if (namder > 0 && namder < 10000){
     //     namder = namder - 1;
    //  }

   //System.out.println(namder);

 //   }



















   //     System.out.println(totalAmount(3, 250, 10));
 //   }

  //  public static double totalAmount(int quantity, double price, double servicePercent) {
    //    double base = quantity * price;
     //   double service = base * servicePercent / 100;
   //     return base + service;
  //  }

//}






  // public static void main(String[] args) {
     //   int total = calculateCost(5, 2);
   //     System.out.println("Жалпы баа: " + total + " сом");
    //  }
 //   public static int calculateCost(int days, int roomType) {
  //      int pricePerDay = 0;

    //    if (roomType == 1) {
    //        pricePerDay = 5000;
    //    } else if (roomType == 2) {
    //        pricePerDay = 8000;
    //    } else if (roomType == 3) {
    //        pricePerDay = 15000;
    //    } else {
    //        System.out.println("Туура эмес палатанын түрү!");
         //   return 0;
      //  }

    //    return days * pricePerDay;
        //   }












    //   public static void main(String[] args) {
 //  Scanner scanner = new Scanner(System.in);
  // int[] array = new int[10];
 //  System.out.println("10 san ber:");
    //       for (int i = 0; i < array.length; i++) {
      //         array[i] = scanner.nextInt();
       //    }
       //    int minVale = myMetod(array);
      //     System.out.println("minVale"+minVale);
        //   System.out.println("Square"+(minVale*minVale));
   // }

   //    public static int myMetod(int[] array) {
      //  int min = array[0];
    //    for (int i = 0; i < array.length; i++) {
     //       if (array[0] < min) {
     //           min = array[i];
      //      }
     //   }
      //  return min;
        //  }



   // public static void main(String[] args) {

     //   int[] massiv = {10,20,30};

    //    int[] natija = koboituu(massiv);

       // System.out.println(Arrays.toString(natija));
 //   }


 //   public static int[] koboituu(int[] neim) {


     //   int[] janyMassiv = new int[neim.length];

     //   for (int i = 0; i < neim.length; i++) {
   //         janyMassiv[i] = neim[i] * 2;
   //     }

   //     return janyMassiv;
  //  }
















    // public static double ortocho(double a, double b) {
      //  return (a + b) / 2;
  //  }

   // public static void main(String[] args) {
    //    double natija = ortocho(10, 20);
    //    System.out.println("Орточо мааниси: " + natija);
  //  }









   //public static void main(String[] args) {
//    word("Kutbidin");
// }
   // public static void word (String word){
     // String words = "Kutbidin";
     //   for (int i = words.length() - 1; i >= 0 ; i--) {
      //      System.out.print(word.charAt(i));
      //  }
  //  }







   // public static void findMax(int a, int b, int c) {
     //   int max = a;

     //   if (b > max) {
     //       max = b;
     //   }

   //     if (c > max) {
     //       max = c;
     //   }

       // System.out.println("Эң чоң сан: " + max);
 //   }

  //  public static void main(String[] args) {
  //      findMax(15, 9, 3);
   // }





 //   public static void printWord(int number, String word) {
     //   for(int i = 0; i < number; i++) {
     //       System.out.println(word);
     //   }
 //   }

  //  public static void main(String[] args) {
     //   printWord(3, "Салам");
        //  }







       // public static double calculateAverage(double a, double b, double c) {
        //    return (a + b + c) / 3;
       // }

       // public static void main(String[] args) {

          //  Scanner scanner = new Scanner(System.in);

          //  System.out.print("Санды киргизиңиз: ");
          //  double num1 = scanner.nextDouble();

           // System.out.print("Санды киргизиңиз: ");
           // double num2 = scanner.nextDouble();

           // System.out.print("Санды киргизиңиз: ");
         //   double num3 = scanner.nextDouble();

          //  double average = calculateAverage(num1, num2, num3);

         //   System.out.println("Орточо маани " + average);
       // }



















    //    checkNumberIsPositiveOrNegative(0);
  //  }

   // public static void checkNumberIsPositiveOrNegative(int nam1) {
      //  if (nam1 > 0) {
      //      System.out.println("On san : ");
        // } else if (nam1 < 0) {
       //     System.out.println("Ters san :");
      //  } else {
      //      System.out.println("Nol:");
   //     }


 //   }
















     //   Scanner scanner = new Scanner(System.in);
     //   System.out.print("Сөздү киргизиңиз: ");
     //   String word = scanner.nextLine();

   //     myMetod(word);
   // }public static void myMetod(String soz){

     //   int soth = 0;

      //  String vowels = "аеёиоуөүыэюяАЕЁИОУӨҮЫЭЮЯ";

      //  for (int i = 0; i < soz.length(); i++) {

        //    char ch = soz.charAt(i);

        //    if (vowels.indexOf(ch) != -1) {
       //         soth++;
      //      }
    //    }

      //  System.out.println("Создогу ундуу тамгалардын саны: " + soth);
        // }






















   //     int[] baloo = {3, 4, 4, 5, 5,};
     //   myMetod(baloo);
   // }
    //public static void myMetod(int[] baloo){
      //  int nam3 = 0;
       // int nam4 = 0;
     //   int nam5 = 0;
    //for (int sum : baloo){
      //  if (sum == 3){
     //       nam3++;
        //} else if (sum == 4) {
         //   nam4++;
      //  } else if (sum == 5) {
        //    nam5++;
  //      }
 //   }
  //System.out.print("Баалар :");
  //  if (nam3 > 0 ) System.out.print("3  ");
  //  if (nam4 > 0 ) System.out.print("4  ");
   // if (nam5 > 0 ) System.out.print("5  ");

  //  System.out.println("Саны = 3 -" + nam3 + " , 4 -" + nam4 + " , 5 -" + nam5);

































   //   Scanner scanner = new Scanner(System.in)  ;
    //  System.out.println("Эки орундуу сан киргиз: ");
    //  int nam = scanner.nextInt();
    //  int a = nam / 10;
    //  int b = nam % 10;
    //  int reversed = b * 10 +a;
    //  int result = reversed + 8;
    //  System.out.println("Жыйынтык:"+ result);



      //  Scanner scanner = new Scanner(System.in)  ;
        //   System.out.println("уч орундуу сан киргиз:");
       //   int san = scanner.nextInt();
       //    int a = san % 10;
        //  int b = (san / 10 ) % 10;
       //   int c = san /100;
        //   System.out.println(a+"+ "+ b + " +"+c);





    //  Scanner scanner = new Scanner(System.in)  ;
   //   System.out.println("эки орундуу сан киргиз:");
    //  int san = scanner.nextInt();
   //   int a = san % 10;
    //  int b = (san / 10 ) * 10;
    //  System.out.println(a+"+"+b);


 //  Scanner scanner = new Scanner(System.in) ;
  // System.out.println("уч орундуу сан киргиз:");
 //  int nam = scanner.nextInt();
  // int a = nam % 10 ;
//   int b = (nam / 10 ) % 10;
  // int c = nam / 100 ;
 //  System.out.println(a+" "+ b+" " + c);



      //  Random random = new Random();

      //  int[] array1 = new int[5];
       // int[] array2 = new int[5];

      //  int sum1 = 0;
      //  int sum2 = 0;

       // for (int i = 0; i < 5; i++) {
        //    array1[i] = random.nextInt(6);
        //    array2[i] = random.nextInt(6);

        //    sum1 += array1[i];
        //    sum2 += array2[i];
      //  }

     //   System.out.println("Массив 1: " + Arrays.toString(array1));
      //  System.out.println("Массив 2: " + Arrays.toString(array2));
    //    double average1 = (double) sum1 / 5;
      //  double average2 = (double) sum2 / 5;

      //  System.out.println("Среднее массива 1: " + average1);
      //  System.out.println("Среднее массива 2: " + average2);
      //  if (average1 > average2) {
        //    System.out.println("Среднее арифметическое больше у массива 1");
      //  } else if (average2 > average1) {
          //  System.out.println("Среднее арифметическое больше у массива 2");
            //  } else {
        //    System.out.println("Средние арифметические равны");
            //   }












      // Random random = new Random();
     // int[] san = new int[15];
     //   for (int i = 0; i < san.length; i++) {
      //      san[i] = random.nextInt(1, 100);
      //  }
      //  System.out.println(Arrays.toString(san));
      //  int max = san[0];
      //  for (int i = 0; i < san.length; i++) {
        //    if (max < san[i]) {
        //        max = san[i];
       //     }
      //  }
       // System.out.println(max);
       // for (int i = 0; i < san.length; i++) {
       //     san[i] = random.nextInt(1, 100);
       // }
       // System.out.println(Arrays.toString(san));
       // int min = san[0];
       // for (int i = 0; i < san.length; i++) {
      //      if (min > san[i]) {
       //         min = san[i];
       //     }
      //  }
       // System.out.println(min);



      //  Random random = new Random();
       // int[] san1 = new int[15];
      //  int nam = 0;
      //  int tak = 0;
      //  for (int i = 0; i < san1.length; i++) {
      //      san1[i] = random.nextInt(1,11);
      //  }
       // for (int i = 0; i < san1.length; i++) {
       //     System.out.println(san1[i]);
      //  }



        //   int[] numbers = new int[10];

       // for (int i = 0; i < numbers.length; i++) {
       //     numbers[i] = i + 1 ;
      //  }
      //  for (int num : numbers) {
       //     System.out.println("Таблица умножения для числа " + num + ":");

      //      for (int i = 1; i <= 10; i++) {
       //         System.out.println(num + " x " + i + " = " + (num * i));
       //     }

       //     System.out.println();
      //  }












       // Scanner scanner = new Scanner(System.in);
      //  System.out.print("Балды киргиз (0-100)");
     // int nam = scanner.nextInt();
       // int gradeCategory = nam / 10;

     //   switch (gradeCategory) {
       //     case 10:
        //    case 9:
         //       System.out.println("Жыйынтык баа: A");
            //    break;
           // case 8:
            //    System.out.println("Жыйынтык баа: B");
           //     break;
         //   case 7:
              //  System.out.println("Жыйынтык баа: C");
             //   break;
           // case 6:
                // System.out.println("Жыйынтык баа: D");
             //   break;
          //  default:
            //    System.out.println("Жыйынтык баа: F");
                // }






        //    Scanner scanner = new Scanner(System.in);

        // System.out.print("Жашынды киргиз: ");
      //  int age = scanner.nextInt();

      //  if (age < 13) {
       //     System.out.println("Ребёнок");
       //} else if (age >= 13 && age <= 19) {
       //     System.out.println("Подросток");
       //} else {
      //      System.out.println("Взрослый");
      // }




      //  Scanner scanner = new Scanner(System.in);
      //  Random random = new Random();

      //  int randomNumber = random.nextInt(10) + 1;
      //  System.out.print("1-ден 10-го чейн: ");
      //  int userGuess = scanner.nextInt();

      //  if (userGuess == randomNumber) {
       //     System.out.println("Правильно!");
      //  } else {
      //      System.out.println("Неправильно! Загаданное число было " + randomNumber);
            // }







        // Random rondom = new Random() ;
        //  int[] nambers =  new int[10];
        // int sum = 0;
        //  for (int i = 0; i < nambers.length; i++) {
        //     nambers[i] = rondom.nextInt(1, 11);
        //      sum+= nambers[i];
        //  }
        //   System.out.println("sandar:"+ Arrays.toString(nambers));
        // System.out.println("ortoch arximetikalyk san" + );















        //     Scanner scanner = new Scanner(System.in);
        //char[] san = {'Ж','Ы','Л','А','Н'};
   //  char[]  tablo = {'■', '■', '■', '■', '■'};
 // int attempts = 0;
 //  int maxAttemts = 0;
//   boolean wordОpend = false;
 //  System.out.println("Табышмак : Узун,;жылмакай, жормолойт .Бул эмне:" );
 //  while ( attempts < maxAttemts && !wordОpend){
      // System.out.print("Тамга киргиз:");
  // } char letter = scanner.next().toUpperCase().charAt(0);
  // boolean found = false;
    //    for (int i = 0; i < san.length; i++) {
   //         if (san[i] == letter) {
   //             tablo[i] = letter;
   //             found = true;
    //        }
   //     } if (found){
   //System.out.println("Туура!");
   //     } else {
   //         System.out.println("Мындай тамга жок!");
   //     }  System.out.print("Азыркы абал: ");
   //     for (int i = 0; i < tablo.length; i++) {
   //         System.out.print(tablo[i] + " ");
    //    } wordОpend=true;
    //    for (int i = 0; i < tablo.length; i++) {
    //if(tablo[i] =='■'){
      //  wordОpend = false;
   //     break;
   //         }
      //  } System.out.println("Аракеттер:"+attempts+"/" + maxAttemts);
     //  if (wordОpend){
    //       System.out.println("Куттуктайм! Сөздү таптыңыз!");
    //   } else {
           //    System.out.println("Оюн бүттү! Сөз: ЖЫЛАН");
     //  }




       // Random random = new Random();
       // Scanner scanner= new Scanner(System.in);
      //  int size = scanner.nextInt();
       // int[] nambers = new int[10];
    //  int i = 0 ;





      // Random rondom = new Random() ;
     //  int[] nambers =  new int[10];
     // int sum = 0;
      //  for (int i = 0; i < nambers.length; i++) {
       //     nambers[i] = rondom.nextInt(1, 11);
      //      sum+= nambers[i];
            //  }
     //   System.out.println("sandar:"+ Arrays.toString(nambers));
       // System.out.println("ortoch arximetikalyk san" + );






    //    int[] massive ={1,2,3,4,5,};
     //   System.out.println(Arrays.toString(massive));



   // int[]  massive = {1,2,3,4,5}  ;
     //   for (int i = 0; i < massive.length; i++) {
    //        System.out.println(massive[i]);
   //     }


     //   int[] namber = new int[5];
  //     namber[0] = 1;
   //    namber[1] = 2;
        //   namber[2] = 3;
    //   namber[3] = 4;
   //    namber[4] = 5;
  //  System.out.println(namber[2]);







        //  Scanner scanner = new Scanner(System.in);
    // System.out.println("Ввидите кол-во чисел:");
    // int start = scanner.nextInt();
   //  int onSan = 0;
   //  int tersSan = 0;
   //  int nolSan = 0;
   //     for (int i = 1; i <=start ; i++) {
    //     System.out.println("Ввидите число :" + i);
    //        int a = scanner.nextInt();
    //        if (a > 0){
     //    ++onSan;
     //       } else if (a < 0) {
     //           ++tersSan;
     //       }else {
     //           ++nolSan;
     //       }

     //   }  System.out.println("onSan :"+onSan);
     //   System.out.println("tersSan :"+ tersSan);
     //   System.out.println("nolSan :"+ nolSan);


        //    for (int i = 1; i <=9 ; i++) {
    //        for (int b = 1; b <=9 ; b++) {
     //  System.out.println(i+ "*" + b + "+" +(i*b));
      //      }
     //  System.out.println();
     //   }





       // Scanner scanner = new Scanner(System.in);
      //  System.out.println("start  cан киргиз ");
      // int n = scanner.nextInt();
      // System.out.println("And токтонуз");
     //  int j = scanner.nextInt();
    //    for (int i = n; i <= j; i++) {
       //     System.out.println(i);
     //   }










      //for (int i = 100; i >= 1 ; i--) {

         // System.out.println(i);

     // }



        //  String text = " Hello ";
 //   for (int i = text.length() -1; i >= 0 ; i--) {
   //     System.out.println(text.charAt(i));
   // }


//  Scanner scanner = new Scanner(System.in);
  //int n = scanner.nextInt();  //колдонучудан сан алыныз
   //     int sum = 0;
   //     for (; n > 0; n=n / 10) {
     //       sum+=n%10;  // акыркы цифраны алыныз
  //      } System.out.println(sum);





   // Random random = new Random();
 //  int sum = 0 ;
   //for (int i = 1 ; i <=10 ; i++){
    //   int number = random.nextInt(100) +1; // 1 den 100do chein
    //   System.out.println("San : " + number);
       //sum+=number;
 //  }  System.out.println("Summasy" + sum);


       // Scanner scanner = new Scanner(System.in);
      //  int count = 0;
     //   int sum = 0;
     //   int number;
     //   while (true){
      //      System.out.println("сан жаз : " );
       //     number = scanner.nextInt();
        //    if (count == 0){
         //       break;
         //   } sum += number;
          //  count++;
       // } System.out.println("жазылган сандын каличиствосу : " + count);
       //   System.out.println("сумма : " + sum);
         // if (count  != 0){
           //   double avarage = (double) sum/count;
           //   System.out.println("Орточо архиметикалык сан : " +avarage);
       // } else {
          //    System.out.println("Орточо архиметикалык сан : ");
        //  }


       // for (int i = 1; i <= 5; i++) {
       //     int result = 1;
        //    System.out.print("2^" + i + "=");
           // for (int j = 1; j <= i; j++) {
             //   result *= 2;
               // System.out.print("2");
              //  if (j < i) {
               //     System.out.print(" * ");

          //      }

         //   System.out.println("=" + result);
     //   }

    //}



       // for (int i  = 0; i < 3 ; i++  ){
           // System.out.println("Работает внешней цикл -" + i);
          //  for (int j = 0; j < 2; j++) {
          // System.out.println("Работает внутренний цикл -" + j);
        //    }
      //  }


       // Scanner scanner = new Scanner(System.in);
      //  System.out.println("San kirgiz :  ");
      //  int n = scanner.nextInt();
      //   int sum = 0 ;
     //    for (int i = 1 ; i < n ; i++) {
     //        if (i % 2 == 0) {
               //  System.out.print(i + " ");
               //  sum += i;
             // }
             // } System.out.println("=" + sum);



        //  Scanner scanner = new Scanner(System.in);
       // System.out.println("San kirgiz:");
       // int n = scanner.nextInt();
       // for (int i = 1; i <= 10; i++) {
        //    System.out.println(n + "*" + i + "=" + (n * i));
      //  }




   //     Scanner scanner = new Scanner(System.in);
  // System.out.print("san kirgiz : ");
// int n = scanner.nextInt();
 // for ( int i = 1; i <=n ; i++){
//    System.out.print("*");
  // }



       // int i = 0 ;
       //int y = 10;
      //  int x;
       // while (i<=4) {
          //  x = 1;
           // while (x <= y) {
        //System.out.print("*");
        // x++;
        //   }
         //   System.out.println();
         //  i++;
       // }

       // int a = 1 ;
       // while ( a <= 5){
       //     int b = 1;
        //    while (b<=a){
         //       System.out.print("* ");
          //      b++;
          // } System.out.println();
          //  a++;
       // }

       //  int b = 1;
    // while ( b <= 5 )   {
     //    int c = 1 ;
        // while ( b <=c ){
        //     System.out.print("    ");
        //     b--;
        // }
        // int d = 1;
        // while ( d <= 5){
        //    int e = 1;
        //    while (d <= e) {
          //      System.out.print("*");
         //       d++;
        //    }System.out.println();
       //     e++;
     //    }
    // }




    // Random random = new Random();
   // System.out.println("Random san ;  ");
    //int randomSan = random.nextInt( 1, 10);
   // Scanner scanner = new Scanner(System.in);
   // int san = scanner.nextInt();
  //  while (true) {
   //     if (randomSan > san) {
     //       System.out.println("Берилген сан random cагдан кичине , Карйра аракет кылыныз:  ");
   //     } else if (randomSan == san) {
        //    System.out.println("barabar");
       // }
       // break;
//  }

        // int i = 1 ;
      //  do {
     //   if (i % 3 == 0 && i % 5 == 0)
      //  {
      //      System.out.println(i);
      //  }
      //  i++;
    //} while (i <=100);


       // Scanner scanner2 = new Scanner(System.in);
      //  System.out.print("Ввидите число :  ");
      //  int nam = scanner2.nextInt();
       // int i =1;
       // int onSan=0;
       // int tersSan=0;
        //int nolSan = 0;
      //  while (i<=nam){
      //      System.out.println("Ввидите число:" + i);
          //  int a = scanner2.nextInt();
         //   if(a > 0){
       //         onSan++;
       //     }else if(a<0){
       //         tersSan++;
       //     }else {
      //          nolSan++;
      //      }
      //      i++;
      //  }
      //  System.out.println("On sandan kancha : " + onSan);
      //  System.out.println("ters sandan kancha : "+ tersSan);
       // System.out.println("nol sandan kancha : " + nolSan);













// Scanner scanner = new Scanner(System.in);
        // int num = scanner.nextInt();
        // int counter = 10;
        //  while (counter >=num){
        //   System.out.println(counter);
        //  counter--;
        // }





        // Scanner scanner = new Scanner(System.in);
        // System.out.print("Ввидите количесттво рабочий день: ");
        // int days = scanner.nextInt();
        // int i = 1 ;
        //int totalHoyrs = 0;
        //  while ( i <= days){
        // System.out.println("Видите часы за день " + i +":");
        // int hours  = scanner.nextInt();
        // totalHoyrs = totalHoyrs + hours;
        // i++;
        //  }



        //Scanner scanner = new Scanner(System.in);
       // int orderCount = 0;
       // String answer ;
        //do {
           // System.out.println("Видите название товара: ");
            // String product = scanner.next();
          //  if (product.isEmpty()){
              //  System.out.println("Ощибка! Название товара не может быть пустым" );
             //   continue;
           // }
            //System.out.println("Видите название товара: ");
           // String addres = scanner.nextLine();
          //  if (addres.isEmpty()){
              //  System.out.println("Oщибка ! Адрес не может быть пустым , ");
              //  continue;
            //}
           // orderCount++;
           // System.out.println("Заказ оформлен !");
           // System.out.println("Хотите оформит ещу один заказы ? (да/нет):");
         //   answer = scanner.nextLine();
        // } while
       // ( answer.equalsIgnoreCase("да") );
          //  System.out.println("Итого заказов :" + orderCount);
        //   scanner.close();


    //Scanner scanner = new Scanner(System.in);
  // System.out.print("Ввидите количесттво рабочий день: ");
 // int days = scanner.nextInt();
  // int i = 1 ;
   //int totalHoyrs = 0;
 //  while ( i <= days){
      // System.out.println("Видите часы за день " + i +":");
 // int hours  = scanner.nextInt();
 // totalHoyrs = totalHoyrs + hours;
 // i++;
 //  }


    // Scanner scanner = new Scanner(System.in);
    // int a = scanner.nextInt();
    // int b = scanner.nextInt();

    // do {
      //   System.out.println(a);
      //   a++;
    // }while (a < b);


        //Scanner scanner = new Scanner(System.in);
       // int num = scanner.nextInt();
       // int conter = 0 ;
       // while ( conter > num ) {
        //    if (conter % 2 == 0) ;
        //    System.out.println();
        //    conter++;
     //   }


 // Scanner scanner = new Scanner(System.in);
  // int num = scanner.nextInt();
  //  int counter = 10;
  //  while (counter >=num){
//System.out.println(counter);
    //   counter--;
  //  }

       //  Scanner scanner = new Scanner(System.in);
   // System.out.print("Суманы киргизиниз: ");
   // double amount = scanner.nextDouble();
    //double finalAmoynt ;
   // if (amount >= 1000){
       // System.out.println("10 % арзандатуу берилет");
      // finalAmoynt = amount-(amount * 0.10);
   // }   else {
      // System.out.println("Арзандатуу жок ");
       // finalAmoynt = amount;
 //   }
  // System.out.println("Толой турган сумма :" + finalAmoynt);


        //   Scanner scanner = new Scanner(System.in);
     //   boolean ison = false;
    //    int currentChannel = 1;
    //    System.out.println("1 - Куйгузуу");
     //   System.out.println("2 - Очуруу");
      //  System.out.println("3 - Канал алмаштыруу");
      //  System.out.println("4 - Учурдагы калалды корсотуу");
    //    System.out.println("5 - Чыгуу");
     //   System.out.println("Тандоо киргизиниз: ");
     //   int choice = scanner.nextInt();
       // if (choice == 1) {
        //    ison = true;
       //     System.out.println("Телевизор куйду ");
       // } else if (choice == 2) {
       //     ison = false;
       //     System.out.println("Телевизор очту ");
       // } else if (choice == 3) {
          //  if (ison) {
             //   System.out.print("Каналга номер киргизиниз (1-5 ):");
          //      int channel = scanner.nextInt();
         //       if (channel >= 1 && channel <= 5) {
          //          currentChannel = channel;
         //           System.out.println("Канал" +
        //                    currentChannel + "болуп озгорду ");
        //        } else {
        //            System.out.println("Мындайканал жок !");
        //        }
        //    } else {
        //        System.out.println("Адегенде телевизорду куйгуз !");
        //    }
       // } else if (choice == 4 ) {
        //    if (ison){
        //        System.out.println("Учурдагы канал: " + currentChannel);
        //    }else {
        //        System.out.println("Телевизор очук");
      //      }
    //    } else if (choice == 5 ){
     //       System.out.println("Праграмма токтоду");
       // } else {
          //  System.out.println("Тура эмес тандоо !");
            //}




        //   Scanner scanner = new Scanner(System.in);
      //  int num = scanner.nextInt();
        // System.out.println( num > 50 ?  "50 don ottunuz" : "50 don kaldynyz" );



  //  Scanner scanner = new Scanner(System.in);
  // String value = scanner.nextLine();
       //  switch (value){
        //     case "красный":
           //  System.out.println("Стой");
          //   break;
          //   case "желтый":
          //   System.out.println("Приготовься");
            // break;
            // case "зеленый":
            //     System.out.println("Может идти");
          //   break;
           // default:
             //   System.out.println("Error !!!");
                //  }


  //  Scanner scanner = new Scanner(System.in);
      //  Random random = new Random()  ;
   // System.out.println("1-Камень ");
 //   System.out.println("2- Ножницы ");
  //  System.out.println("3-Бумага ");

  //  System.out.println("Сан танданыз");
   // int user = scanner.nextInt();
   // int computer = random.nextInt(3) + 1;
   // System.out.println("Кампьютер тандады: + computer ");
   // if ((user == 1 && computer == 2) || (user == 2 && computer == 3 ) || (user ==3 && computer == 1) ){
      //  System.out.println("Сиз уктунуз! ");
     //   }else {
      //  System.out.println("Компьютер утту!");
   // }
    // scanner.close();





        // Scanner scanner = new Scanner(System.in);
 // System.out.print("Балды кыргизиниз (0-100) : ");
 // int ball = scanner.nextInt();
 //if (ball >= 90 && ball<= 100 ){
    // System.out.println("Отлично");
 //}else if (ball >= 75 && ball <=89){
    // System.out.println("Жакшы ");
 //} else if (ball >= 60 && ball  <= 74 ){
  //   System.out.println("Канааттандырлык ");
 //}else if (ball >= 0 && ball <= 59 ){
   //  System.out.println("Отподу ");
 //} else {
    // System.out.println("Ката! 0-100 арасында балл беририниз ");
 //}scanner.close();


     //   Scanner scanner = new Scanner(System.in);
        //  System.out.print("Саатты киргизиниз (0-23): ");
//int hour = scanner.nextInt();
//if (hour >= 6 && hour <= 11){
  //  System.out.println("Танкы убакыт ");
//} else if (hour >= 12 && hour <=17){
   // System.out.println("кундузгу убакыт ");
//} else if (hour>= 18 && hour <=21) {
 //  System.out.println("кечки убакыт ");
//} else if ((hour >= 22 && hour <=23 ) || (hour >=0 && hour <=5 )) {
//System.out.println("Тунку убакыт ");
//}else {
 //   System.out.println("Ката санды киргизилди !");
//} scanner.close();


        //  Scanner scanner=new Scanner(System.in);
  //System.out.print("телефондун зарияд пайызын киргизиниз (0-100) ");
//int percent = scanner .nextInt();
//if (percent >= 0 && percent <= 20 ){
 //   System.out.println("Заряд  аз ");
//} else if (percent >= 21 && percent <=50 ) {
   // System.out.println("орточо" );
//}else if (percent >= 51 && percent <= 80){
//System.out.println("жакшы");
//}else if (percent >= 81 && percent <=100 ){
  //  System.out.println("Толук ");
//}else {
 //   System.out.println("Ката пайыз киргизилди !");
//}



    //Scanner scanner = new Scanner(System.in);
//System.out.println("Колдонуучуну танда : ");
        //System.out.println("1 - Конок");
//System.out.println("2 - Кызматлер");
//System.out.println("3 - Администратор");

//int user = scanner.nextInt();
//System.out.println("Кайсы кабатка барасыз (1-15):");
//int floor = scanner.nextInt();
 //if (floor < 1 || floor >15 ) {
 //   System.out.println("Мындай кабат жок");

//}  boolean access = false;
//if (user == 1 && floor <= 5 ) access = true;
//if ( user == 2 && floor <= 10) access = true;
//if (user == 3 && floor <= 15)access = true;

//if (! access) {
    //System.out.println("Кирууго тыюу салынган");
//}else {
  //  if (floor == 1) {
    //    System.out.println("Биринчи кабат - чыгуу ");
  //  } else if (floor % 2 == 0) {
      //  System.out.println("Лифт жуп кабатка барат ");
   // } else {
      //  System.out.println("Лифт так кабатка барат");
  //  }

//scanner.close();



       // Scanner scanner = new Scanner(System.in) ;
   //  System.out.println("San 1: ");
     // int a = scanner.nextInt();
   //  System.out.println("San 2: ");
   //  int b = scanner.nextInt();
   //  System.out.println("San 3: ");
  //  int c = scanner.nextInt();
  //  if (a>b && a>c) {
  // System.out.println("En chon san A");
  //  }else if ( b>a && b>c) {
//System.out.println("En chon san B");
  //  }else {
 //  System.out.println("En chon san C" );




        // Scanner scanner = new
         //  Scanner(System.in);
//System.out.print("1 бутун санды киргиз ") ;
//int a = scanner .nextInt();
//System.out.print("2 бутун санды киргиз ");
//int b = scanner.nextInt();
//int max = Math.max(a, b);
//int min = Math.min (a, b);
//int aralyk =max-min;
//System.out.println("Эки сандын ортосундыггы аралык :" + aralyk);
//System.out.println("Максималдуу бутун сан:" + max);
//System.out.println("Минималдуу бутун сан:" + min);




        //Random random=new Random() ;
        //  int a= random.nextInt(1,11);
     //System.out.println(a);
      //  System.out.println("Квадрат: ");
        //System.out.println((int)(Math.pow(a,2)) );


      //int x = 5;
      //++x;
      //int a= (int)Math.pow(x,2); // 16.0 == 16
       // System.out.println(a);






























