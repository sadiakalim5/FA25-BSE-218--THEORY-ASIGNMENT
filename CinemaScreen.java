public class CinemaScreen {
    String name;
 String type;
 Seat[][] seats;
  Movie movie;

    public CinemaScreen(String name, String type, Movie movie) {
     this.name = name;
    this.type = type;
      this.movie = movie;

        seats = new Seat[5][]; 
        seats[0] = new Seat[10]; 
        seats[1] = new Seat[11]; 
        seats[2] = new Seat[12];
        seats[3] = new Seat[13]; 
        seats[4] = new Seat[14]; 
      char rowChar = 'A';
      int seatCounter = 0;

        for (int i = 0; i < seats.length; i++) {
            SeatType typeRow;
         if (i == 0) typeRow = SeatType.Regular;
           else if (i == 1 || i == 2) typeRow = SeatType.Premium;
        else typeRow = SeatType.VIP;

            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = new Seat(typeRow, String.valueOf(rowChar), seatCounter++);
            }
            rowChar++;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nScreen:  " + name + " Type: " + type + "\n");
        sb.append("\nMovie:  " + movie + "\n");
        sb.append("\nSeats:\n");
        for (int i = 0; i < seats.length; i++) {
                      for (int j = 0; j < seats[i].length; j++) {
                sb.append(seats[i][j] + " | ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}           




