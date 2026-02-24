package app;
/*
 *  Container Program for tea making application ie PartTimeApplication
 *  Developer : Raj Kolhe
 *  Date : 2021
 *  Dept : SCCPL
 */
public class Ramlal {
    public void order(String teaName) throws Exception {
    	Class cl = Class.forName(teaName);
    	Object o= cl.newInstance();   //upcasting
    	Tea tea =(Tea)o;              //downcasting
    	tea.steps();
    	tea.benefits();
    	
    }
	

}
