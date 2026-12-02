import java.util.Comparator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class TestClass
{
	
	public static void main(String[] args) 
	{
		 
		 Hosptial h1= new Hosptial(10, "sanika");
		 Hosptial h2=new Hosptial(11, "priyanka");
		 Hosptial h3= new Hosptial(12, "bob");
		 
		 Set s= new TreeSet();
		 s.add(h1);
		 s.add(h2);
		 s.add(h3);
		 
		 System.out.println(s);
		 
		 
		 Hosptial h4=new Hosptial(14, "jhon");
		 Hosptial h5= new Hosptial(1, "pratik");
		 Hosptial h6=new Hosptial(18, "komal");
		 
		 idComparator ic= new idComparator();
		   
		 Set s1=new TreeSet();
		 s1.add(h4);
		 s1.add(h5);
		 s1.add(h6);
		 System.out.println(s1);
		 
	}

}

class idComparator implements Comparator<Hosptial>
{

	

	@Override
	public int compare(Hosptial o1, Hosptial o2) {
		// TODO Auto-generated method stub
		return o1.getId()-o2.getId();
	}
	
	
}

class Hosptial implements Comparable<Hosptial>
{
	private int id;
	private String Name;

	@Override
	public int compareTo(Hosptial s) {
		// TODO Auto-generated method stub
		return id-s.getId();
	}

	@Override
	public String toString() {
		return "Hosptial [id=" + id + ", Name=" + Name + "]";
	}
	public Hosptial(int id, String name) {
		super();
		this.id = id;
		Name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
		

}