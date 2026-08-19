package csd_sjc;

public class Apptest {
	@Test
	Run|Debug
	public void testlogin()
	{
		App myapp=new App();
		{
			Assert.assertEquals(0,myapp.testlogin("abc","abc2104"));
		}
		@Test
		Run|Debug
		public void testlogin()
		{
			App myapp=new App();
			{
				Assert.assertEquals(1,myapp.testlogin("abc","abc2104"));
			}
		}
	}
}
