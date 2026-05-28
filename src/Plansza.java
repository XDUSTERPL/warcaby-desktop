import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class Plansza extends JFrame implements ActionListener {


	private int szerokosc = 725, wysokosc = 785;//szerokość i wysokość okna
	private JButton graj; //przycisk graj
	static protected Pole[][] pola;//pola
	protected static JLabel gracz1, gracz2; //etykiety wyświetlające pozostałe pionki i turę w hud
	static protected int tura=2;//tura gry
	JPanel panelGlowny, planszaPanel, panelGraj; //panele

	// kolory
	protected static Color kol_plan1 = new Color(182, 182, 182);
    protected static Color kol_plan2 = new Color(63, 63, 63);

	//ikony pionków
	ImageIcon pionek_czarny = new ImageIcon(getClass().getClassLoader().getResource("czarny_pionek.png"));
	ImageIcon pionek_bialy = new ImageIcon(getClass().getClassLoader().getResource("bialy_pionek.png"));

	public Plansza() {
		super("Warcaby");
		pola = new Pole[8][8]; //tworzy macierz pól
		setSize(szerokosc, wysokosc);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		//utworzenie paneli
		panelGlowny = new JPanel(new BorderLayout());//główny panel do którego finalnie będzie wszystko przypisane
		panelGraj = new JPanel(); //panel przycisku graj aby przycisk był wyśrodkowany
		planszaPanel = new JPanel(new GridLayout(8, 8));//panel planszy na grid
		JPanel panelPodstawowy = new JPanel(new BorderLayout());//panel do ladnego wyswietlania rzeczy nad planszą


		//utowrzenie etykiet aby wyświetlać na hud ilość pozostałych pionków
		gracz1=new JLabel();
		gracz2=new JLabel();

		//utworzenie przycisku i przypisanie zdarzenia
		graj = new JButton("Graj");
		graj.addActionListener(this);


		//dodanie wszystkiego do poszczególnych paneli
		panelGraj.add(graj);
		panelPodstawowy.add(panelGraj);
		panelPodstawowy.add(gracz1, BorderLayout.WEST);
		panelPodstawowy.add(gracz2, BorderLayout.EAST);
		panelGlowny.add(panelPodstawowy, BorderLayout.NORTH);

		setContentPane(panelGlowny);//ustawienie panelu w oknie
		setVisible(true);

	}


	public static void aktualizuj_label(int a, int b)
	{
		//zmienia ilość pionków na hud
		gracz1.setText("Czarne pionki: "+a);
		gracz2.setText("Białe pionki: "+b);
		//w zależności od tury zmienia kolory na hud
		if(tura==2)
		{
			gracz1.setForeground(Color.BLACK);
			gracz2.setForeground(Color.RED);
		} else if (tura==1) {
			gracz2.setForeground(Color.BLACK);
			gracz1.setForeground(Color.RED);
		}
	}

	public void pokoloruj() { //ustawienie kolorów planszy i wyłączenie białych pól
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				if ((i + j) % 2 == 0) {
					pola[i][j].setBackground(kol_plan1); //ustawia kolor
					pola[i][j].setEnabled(false);  // wyłącza białe pola
				} else {
					pola[i][j].setBackground(kol_plan2);//ustawia kolor

				}
			}
		}
	}

	public void ustaw()//tworzy pola, dodaje je do planszy, ustawia wartości podstawowe do każdego pola (współrzędne w macierzy, kolor pionka, typ pionka)
	{
		planszaPanel.removeAll();//reset planszy
		tura=2;//ustawia turę na pionki białe
		for (int i = 0; i < 8; i++) { //dodawanie pól od razu z podstawowym ułożeniem
			for (int j = 0; j < 8; j++) {
				Pole pole = new Pole(this); //tworzy pola
				//ustawia wartości podstawowe do każdego pola
				if((i==0&&j%2==1)||(i==1&&j%2==0)||(i==2&&j%2==1)) { //pionki czarne
					pole.setActionCommand(String.valueOf(i) + String.valueOf(j)+ String.valueOf(1)+"0");//współrzędne w macierzy, kolor pionka, typ pionka
					pole.setIcon(pionek_czarny);
				} else if ((i==5&&j%2==0)||(i==6&&j%2==1)||(i==7&&j%2==0)) {//pionki białe
					pole.setActionCommand(String.valueOf(i) + String.valueOf(j)+ String.valueOf(2)+"0");//współrzędne w macierzy, kolor pionka, typ pionka
					pole.setIcon(pionek_bialy);
				} else {//wolne pole
					pole.setActionCommand(String.valueOf(i) + String.valueOf(j)+ String.valueOf(0)+"0");//współrzędne w macierzy, kolor pionka, typ pionka
				}
				pola[i][j] = pole;//dodaje do tablicy
				planszaPanel.add(pola[i][j]);//dodaje pola do panelu
			}
		}
	}



	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if(o==graj){//jesli przycisk graj zostanie naciśnięty
			panelGlowny.add(planszaPanel, BorderLayout.CENTER);//dodanie planszy do głownego panelu
			panelGlowny.revalidate();//odświeżenie panelu głównego
			ustaw();//ustawia pionki
			pokoloruj();//koloruje planszy
			aktualizuj_label(12,12);//ustawia początkową wartość pionków na hud
		}
	}
}
