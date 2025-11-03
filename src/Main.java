import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
    list.addOrOverride(1);
    list.addOrOverride(2);
    list.addOrOverride(3);
    list.addOrOverride(4);
    list.addOrOverride(1);

   list.remove(1);
   list.remove(1);
   list.remove(1);

    IO.print(list.get(1));
}

