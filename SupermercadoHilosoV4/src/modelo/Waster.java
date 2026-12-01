package modelo;

import java.util.Random;

public class Waster {

		public static void wasteTime(int minimo, int maximo) {
			Random random = new Random();
			double calculo = 0;
			for (int i = 0; i <random.nextInt(minimo, maximo); i++) {
				calculo += Math.sin(i) * Math.cos(i);
			}
		}
}
