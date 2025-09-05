import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        /*Задача 1
Объявите три массива:
Целочисленный массив, заполненный тремя цифрами — 1, 2 и 3 — с помощью ключевого слова new.
Подсказка: Объявление массива из 12 элементов, заполненного нулями:
int [] weight = new int [12];
Массив, в котором можно хранить три дробных числа — 1.57, 7.654, 9.986. Массив сразу заполните значениями.
Подсказка: Объявление целочисленного массива, заполненного 12 элементами:
int [] weight = {90, 91, 93, 92, 85, 87, 84, 83, 0, 0, 0, 0};
Произвольный массив. Тип и количество данных определите сами. Самостоятельно выберите способ создания массива:
с помощью ключевого слова или сразу заполненный элементами.*/
        // массив №1:
        int [] first = new int[3];
        first[0] = 1;
        first[1] = 2;
        first[2] = 3;
        // массив №2:
        double [] second = {1.57, 7.654, 9.986};
        // массив №3:
        int [] third = {2, 6, 4, 6, 10, 15, 21, 65, 125};
        /*Задача 2
Распечатайте на отдельной строчке элементы каждого массива по порядку через запятую. В конце строки запятую ставить не надо.*/
        for (int index1 = 0; index1 < first.length; index1++) {
            if (index1 == first.length - 1) {
                System.out.println(first[index1]);
                break;
            }
            System.out.print((first[index1]) + " ");
        }
        for (int index2 = 0; index2 < second.length; index2++) {
            if (index2 == second.length - 1) {
                System.out.println(second[index2]);
                break;
            }
            System.out.print((second[index2]) + " ");
        }
        for (int index3 = 0; index3 < third.length; index3++) {
            if (index3 == third.length - 1) {
                System.out.println(third[index3]);
                break;
            }
            System.out.print((third[index3]) + " ");
        }
        /*Задача 3
Распечатайте на отдельной строчке элементы каждого массива в обратном порядке через запятую. В конце строки запятую ставить не надо.
Если в задаче 2 в консоль у вас вывелся результат:
1, 2, 3
1.57, 7.654, 9.986
// Произвольные элементы третьего массива
то в этой задаче результат должен быть таким:
3, 2, 1
9.986, 7.654, 1.57
// Произвольные элементы третьего массива в обратном порядке*/
        System.out.println();
        for (int index1 = first.length - 1; index1 >= 0; index1--) {
            System.out.print(first[index1]);
            if (index1 > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int index2 = second.length - 1; index2 >= 0; index2--) {
             System.out.print(second[index2]);
             if (index2 > 0) {
                 System.out.print(", ");
             }
         }
        System.out.println();
        for (int index3 = third.length - 1; index3 >= 0 ; index3--) {
            System.out.print(third[index3]);
            if (index3 > 0) {
                System.out.print(", ");
            }
        }
         /*Задача 4
Пройдитесь по первому целочисленному массиву и все нечетные числа в нем сделайте четными (нужно прибавить 1).
Важно: код должен работать с любым целочисленным массивом, поэтому для решения задания используйте циклы.
Распечатайте результат преобразования в консоль.
Подсказка
Если формат вывода элементов массива в консоль не важен, то распечатайте элементы массива с помощью метода
Arrays.toString ().
Для этого после объявления и инициализации массива напишите команду
System.out.println, внутри нее — Arrays.toString, в круглых скобках которого укажите имя массива:
int [] arr = {1, 2, 3};
System.out.println(Arrays.toString(arr));
Метод выводит элементы массива одной строчкой через запятую в квадратных скобках:
[1, 2, 3]
Подробнее о методе
Arrays.toString рассказывается в конспекте.*/
        System.out.println();
        for (int index1 = 0; index1 < first.length; index1++) {
            if (first[index1] % 2 != 0) {
                first[index1] = first[index1] + 1;
            }
        }
        System.out.println(Arrays.toString(first));
    }
}