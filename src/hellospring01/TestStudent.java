package hellospring01;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestStudent {

	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Student st= (Student)context.getBean("st");
		
		System.out.println(st.getSid());
        System.out.println(st.getSname());
        System.out.println(st.getSage());
		
		
//       Student s1=new Student();
//       s1.setSid(23);
//       s1.setSname("kavya");
//       s1.setSage(21);
//       
//       System.out.println(s1.getSid());
//       System.out.println(s1.getSname());
//       System.out.println(s1.getSage());
//       
	
	}

}
