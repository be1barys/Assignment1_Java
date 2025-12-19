import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Rectangle a = new Rectangle();
    Rectangle b = new Rectangle(12,8);
    System.out.println(b.getWidth());
    System.out.println(b.getHeight());
    a.setHeight(5);
    a.setWidth(4);
    System.out.println(a.findArea());
    System.out.println(a.perimetr());
    System.out.println(a.getHeight());
    System.out.println(a.toString());
}
