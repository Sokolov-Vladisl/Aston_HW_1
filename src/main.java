



public class main {

    public static void main(String[] args) {
    MyHashMap<String, Integer> map = new MyHashMap<>();


//--------/ Playground /--------

    map.put("one", 1);
    map.put("two", 2);
    map.put("three", 3);
    map.put("four", 4);
    map.put("five", 5);
    System.out.println(map.get("one"));
    map.remove("two");
    System.out.println(map.get("two"));

    map.put("twotwotwo", 222);
    System.out.println(map.get("twotwotwo"));
//------------------------------


    }
}
