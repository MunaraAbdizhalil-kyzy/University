//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
University university= new University();
university.name = "AIU";
university.yearOfTheFoundation = 1996;
university.student = 5000;
university.group = "SI-20";

    System.out.println(university.name);
    System.out.println(university.yearOfTheFoundation);
    System.out.println(university.student);
    System.out.println(university.group);


    University university2 = new University();
university2.name = "KNU";
university2.yearOfTheFoundation = 1925;
university2.student = 10000;
university2.group = "Translation" ;

    System.out.println(university2.name);
    System.out.println(university2.yearOfTheFoundation);
    System.out.println(university2.student);
    System.out.println(university2.group);


    University university3 = new University();
university3.name = "BGU";
university3.yearOfTheFoundation = 1919;
university3.student = 7000;
university3.group = "Management";

    System.out.println(university3.name);
    System.out.println(university3.yearOfTheFoundation);
    System.out.println(university3.student);
    System.out.println(university3.group);

}


