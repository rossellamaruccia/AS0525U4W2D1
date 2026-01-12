void main() {

  Scanner sc = new Scanner(System.in);

  try {

    System.out.println("Enter a number: ");

    while (sc.nextInt() != 0) {
      int[] randomNumbers = new int[5];
      for (int i = 0; i < randomNumbers.length; i++) {
        randomNumbers[i] = (int) (Math.random() * 10);
        System.out.println(randomNumbers[i]);
      }
      System.out.println(Arrays.toString(randomNumbers));
      System.out.println("Enter a number: ");
    }
  } catch (InputMismatchException exception){
    System.out.println("This is not an integer");
  }
}
