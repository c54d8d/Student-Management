


		for (int i = 0; i < students.size(); i++) {
			if (students.get(i).id == 101) {
				students.remove(i);

		}
		}

		System.out.println(students.size());

		double total = 0;
		for (int i = 0; i < students.size(); i++) {
		total += students.get(i).gpa;

		}

		double average = 0;
		if (students.size() > 0) {
			average = total / students.size();
			System.out.printf(average);
		} else {
		System.out.println("0");
		}
			
 }
}

