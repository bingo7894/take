public class Vibe2 {
    //		String senten = "I love coding";
//		String[] words = senten.split(" ");
//
//		for (int i = words.length-1; i >= 0; i--){
//			System.out.print(words[i] +" ");
//		}
//
//	}

//		String senten = "I am fullstack developer";
//		String[] words = senten.split(" ");
//		int max = 0;
//		int index =0;
//		for(int i = words.length-1; i >= 0; i--){
//			if(words[i].length()>=max){
//				max=words[i].length();
//				index= i;
//			}
//		}
//		System.out.println(words[index]);
//	}

//		List<User> list = Arrays.asList(
//				new User(1, "b",),
//				new User(2, "c")
//		);
//
//		User result = list.stream()
//				.findFirst()
//				.orElse(null);
//
//		System.out.println(result);
//	}

//		User u = new User();
//		u.setId(1);
//		u.setName("a");
//		u.setRole("USER");
//		User u1 = new User();
//		u1.setId(1);
//		u1.setName("b");
//		u1.setRole("ADMIN");
//
//		List<User> save = new ArrayList<>();
//		save.add(u);
//		save.add(u1);
//
//		List<User> result = new ArrayList<>();
//		for(int i=0; i<=1 ;i++){
//			if(save.get(i).getRole().equals("ADMIN")){
//				result.add(save.get(i));
//				System.out.println(result);
//			}
//		}

//		int input = 10;
//		List<Integer> numbers = new ArrayList<>();
//		for(int i=1; i<=10;i++){
//			if(i%2 == 0){
//				numbers.add(i);
//
//			}
//		}
//		System.out.print(numbestrs);

//		List<String> lists = List.of("adun.p","sapon.j");
//		String address = "@takeitsolution";
//
//		Map<String, Object> data = new HashMap<>();
//		for(int i=0;i<=1;i++){
//			data.put(lists.get(i),lists.get(i) +address);
//		}
//		System.out.println(data);

		String word = "fullack developer";
		int number = 0;
		for(int i=0;i<word.length();i++){
			if(word.charAt(i) == 'a' || word.charAt(i) == 'e'||word.charAt(i) == 'i'||word.charAt(i) == 'o'||word.charAt(i) == 'u'){
				number++;
			}
		}
		System.out.println(number);
	}
}
