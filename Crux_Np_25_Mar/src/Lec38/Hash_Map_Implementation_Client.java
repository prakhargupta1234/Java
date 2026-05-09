package Lec38;

public class Hash_Map_Implementation_Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hash_Map_Implementation<String, Integer> map = new Hash_Map_Implementation<>(100);
		map.put("RAM",1000000);
		map.put("SHAYAM",1000000);
		map.put("HARI",1000000);
		map.put("KRISHNA",1000000);
		map.put("GOVING",1000000);
		map.put("HARISH",1000000);
		map.put("SOMESH",1000000);
		map.put("HARISH",1000000);
		//map.put(null,1000000);
		System.out.println(map);
	}

}
