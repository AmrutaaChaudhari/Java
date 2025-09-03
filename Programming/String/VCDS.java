class VCDS 
{
	public static void main(String[] args) 
	{///TPJAVAEXP31
		String s="svgvg776#22uu";
		int vowel=0;
		int conso=0;
		int digit=0;
		int sp=0;
		
		for (int i=0;i<s.length() ;i++ )
		{
			char ch=s.charAt(i);
			if (ch>='A'&& ch<='Z' || ch>='a'&& ch<='z')
			{
				switch (ch)
				{
				case 'a','e','i','o','u','A','E','I','O','U':
					{
					vowel++;
					break;
			        }
					default:
					{
						conso++;
					}
				}	
			}
			else if (ch>='0' && ch<='9')
			{
				digit++;
			}
			else
				sp++;
		}
		System.out.println("Number Of Vowels"+vowel);
		System.out.println("Number Of Consonants"+conso);
		System.out.println("Number Of Digits"+digit);
		System.out.println("Number Of Special characters"+sp);
	}
}
