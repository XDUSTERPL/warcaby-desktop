import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.*;

public class Pole extends JButton implements MouseListener {
    public Pole(Frame frame) { //f- parametr JFrame - główne okno aplikacji,
        addMouseListener(this);
    }
    //ikony pionków
    ImageIcon pionek_czarny = new ImageIcon(getClass().getClassLoader().getResource("czarny_pionek.png"));
    ImageIcon pionek_bialy = new ImageIcon(getClass().getClassLoader().getResource("bialy_pionek.png"));
    ImageIcon pionek_czarny_damka = new ImageIcon(getClass().getClassLoader().getResource("czarny_pionek_damka.png"));
    ImageIcon pionek_bialy_damka = new ImageIcon(getClass().getClassLoader().getResource("bialy_pionek_damka.png"));


    static ArrayList<Pole> mozliwe_ruchy =new ArrayList<Pole>();  //lista z możliwymi ruchami dla wciśniętego pola
    static Pole pierwsze_wcisniete_pole; //wybrany pionek którym chcemy ruszyć
    static int zbite_pionki_czarne=0, zbite_pionki_biale=0;//zbite pionki

    @Override
    public void mouseEntered(MouseEvent e) {

    }


    @Override
    public void mouseClicked(MouseEvent e) {
    }


    @Override
    public void mouseExited(MouseEvent e) {
    }


    @Override
    public void mousePressed(MouseEvent e) {

        //ponowne kolorowanie planszy po kliknięciu na pole
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (!((i + j) % 2 == 0)) {
                    Plansza.pola[i][j].setBackground(Plansza.kol_plan2);
                }
            }
        }

        //określanie współrzędnych, koloru i typu wciśniętego pola
        String buttonText = getActionCommand();
        String i = buttonText.substring(0, 1);
        String j = buttonText.substring(1, 2);
        String k = buttonText.substring(2, 3);
        String t = buttonText.substring(3, 4);
        int _y = Integer.parseInt(i);
        int _x = Integer.parseInt(j);
        int _k = Integer.parseInt(k);
        int _t = Integer.parseInt(t);

        if (_k == 1&&Plansza.tura==1) //jesli naciśniemy na czarny pionek
        {
            mozliwe_ruchy.clear(); //czyścimy żeby wyzerować ruchy z poprzedniego ruchu

            if (_t == 1) //jeśli naciśniemy na damkę czarną
            {
                //ruch damki w lewą górę
                for (int l = 0; l < 7; l++) {
                    //zmienne potrzebne do ograniczeń
                    int a = _y - (1 + l);
                    int b = _x - (1 + l);
                    if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7))) //ograniczenie planszy, jeśli dojdzie do krańca przerywa pętle
                    {
                        pierwsze_wcisniete_pole = this; //zapisanie współrzędnego wciśniętego pola
                        if (Integer.parseInt(Plansza.pola[_y - (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 0) //jeśli jest wolne pole dodaje do listy ruchów pola i je podświetla
                        {
                            Plansza.pola[_y - (1 + l)][_x - (1 + l)].setBackground(Color.YELLOW);
                            mozliwe_ruchy.add(Plansza.pola[_y - (1 + l)][_x - (1 + l)]);
                        } else if (Integer.parseInt(Plansza.pola[_y - (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 1) {//jeśli pole jest zajęte przez pionek czarny, przerwanie pętli
                            break;
                        } else if ((Integer.parseInt(Plansza.pola[_y - (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 2) &&
                                ((((_y - (2 + l)) >= 0 && ((_y - (2 + l))) <= 7) && ((_x - (2 + l)) >= 0 && ((_x - (2 + l)) <= 7))) &&
                                        (Integer.parseInt(Plansza.pola[_y - (2 + l)][_x - (2 + l)].getActionCommand().substring(2, 3)) == 2))) {//jeśli dwa pola są zajęte przez pionki białe, przerwanie pętli
                            break;
                        }
                    } else {
                        break;
                    }
                }
                //ruch damki w prawą górę
                for (int l = 0; l < 7; l++) {
                    //zmienne potrzebne do ograniczeń
                    int a = _y - (1 + l);
                    int b = _x + (1 + l);
                    if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)))//ograniczenie planszy, jeśli dojdzie do krańca przerywa pętle
                    {
                        pierwsze_wcisniete_pole = this;//zapisanie współrzędnego wciśniętego pola
                        if (Integer.parseInt(Plansza.pola[_y - (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 0)//jeśli jest wolne pole dodaje do listy ruchów pola i je podświetla
                        {
                            Plansza.pola[_y - (1 + l)][_x + (1 + l)].setBackground(Color.YELLOW);
                            mozliwe_ruchy.add(Plansza.pola[_y - (1 + l)][_x + (1 + l)]);
                        } else if (Integer.parseInt(Plansza.pola[_y - (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 1) {//jeśli pole jest zajęte przez pionek czarny, przerwanie pętli
                            break;
                        } else if ((Integer.parseInt(Plansza.pola[_y - (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 2) &&
                                ((((_y - (2 + l)) >= 0 && ((_y - (2 + l))) <= 7) && ((_x + (2 + l)) >= 0 && ((_x + (2 + l)) <= 7))) &&
                                        (Integer.parseInt(Plansza.pola[_y - (2 + l)][_x + (2 + l)].getActionCommand().substring(2, 3)) == 2))) {//jeśli dwa pola są zajęte przez pionki białe, przerwanie pętli
                            break;
                        }
                    } else {
                        break;
                    }
                }
                //ruch damki w prawy dół
                for (int l = 0; l < 7; l++) {
                    //zmienne potrzebne do ograniczeń
                    int a = _y + (1 + l);
                    int b = _x + (1 + l);
                    if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)))//ograniczenie planszy, jeśli dojdzie do krańca przerywa pętle
                    {
                        pierwsze_wcisniete_pole = this;//zapisanie współrzędnego wciśniętego pola
                        if (Integer.parseInt(Plansza.pola[_y + (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 0)//jeśli jest wolne pole dodaje do listy ruchów pola i je podświetla
                        {
                            Plansza.pola[_y + (1 + l)][_x + (1 + l)].setBackground(Color.YELLOW);
                            mozliwe_ruchy.add(Plansza.pola[_y + (1 + l)][_x + (1 + l)]);
                        } else if (Integer.parseInt(Plansza.pola[_y + (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 1) {//jeśli pole jest zajęte przez pionek czarny, przerwanie pętli
                            break;
                        } else if ((Integer.parseInt(Plansza.pola[_y + (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 2) &&
                                ((((_y + (2 + l)) >= 0 && ((_y + (2 + l))) <= 7) && ((_x + (2 + l)) >= 0 && ((_x + (2 + l)) <= 7))) &&
                                        (Integer.parseInt(Plansza.pola[_y + (2 + l)][_x + (2 + l)].getActionCommand().substring(2, 3)) == 2))) {//jeśli dwa pola są zajęte przez pionki białe, przerwanie pętli
                            break;
                        }
                    } else {
                        break;
                    }
                }
                //ruch damki w lewy dół
                for (int l = 0; l < 7; l++) {
                    //zmienne potrzebne do ograniczeń
                    int a = _y + (1 + l);
                    int b = _x - (1 + l);
                    if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)))//ograniczenie planszy, jeśli dojdzie do krańca przerywa pętle
                    {
                        pierwsze_wcisniete_pole = this;//zapisanie współrzędnego wciśniętego pola
                        if (Integer.parseInt(Plansza.pola[_y + (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 0)//jeśli jest wolne pole dodaje do listy ruchów pola i je podświetla
                        {
                            Plansza.pola[_y + (1 + l)][_x - (1 + l)].setBackground(Color.YELLOW);
                            mozliwe_ruchy.add(Plansza.pola[_y + (1 + l)][_x - (1 + l)]);
                        } else if (Integer.parseInt(Plansza.pola[_y + (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 1) {//jeśli pole jest zajęte przez pionek czarny, przerwanie pętli
                            break;
                        } else if ((Integer.parseInt(Plansza.pola[_y + (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 2) &&
                                ((((_y + (2 + l)) >= 0 && ((_y + (2 + l))) <= 7) && ((_x - (2 + l)) >= 0 && ((_x - (2 + l)) <= 7))) &&
                                        (Integer.parseInt(Plansza.pola[_y + (2 + l)][_x - (2 + l)].getActionCommand().substring(2, 3)) == 2))) {//jeśli dwa pola są zajęte przez pionki białe, przerwanie pętli
                            break;
                        }
                    } else {
                        break;
                    }
                }

            } else//jeśli klikniemy na pionek czarny
            {
                if (_x == 7)//kraniec prawy ograniczenie
                {
                    if (Integer.parseInt(Plansza.pola[_y + 1][_x - 1].getActionCommand().substring(2, 3)) == 0) //jeśli lewy w dół jest wolne (na krańcu)
                    {
                        Plansza.pola[_y + 1][_x - 1].setBackground(Color.YELLOW);
                        pierwsze_wcisniete_pole = this; //zapisuje pole które wybrałem żeby później usunąc ikone z pola
                        mozliwe_ruchy.add(Plansza.pola[_y + 1][_x - 1]); //dodaje możliwy ruch dla wybranego pionka

                    }
                    //jeśli lewy w dół jest zajęty przez biały (na krańcu)
                    for (int i_ = 0; i_ < 7; i_ += 2) {
                        //zmienne potrzebne do ograniczeń
                        int c = _y + 1 + i_;
                        int d = _x - (1 + i_);
                        if (((c >= 0 && c <= 7) && (d >= 0 && d <= 7)) && (Integer.parseInt(Plansza.pola[_y + 1 + i_][_x - (1 + i_)].getActionCommand().substring(2, 3)) == 2))//ograniczenie planszy i sprawdzenie czy pole jest zajęte przez biały
                        {
                            pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                            //zmienne potrzebne do dalszych ograniczeń
                            int a = _y + 2 + i_;
                            int b = _x - (2 + i_);

                            if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)) && (Integer.parseInt(Plansza.pola[_y + 2 + i_][_x - (2 + i_)].getActionCommand().substring(2, 3)) == 0)) {//sprawdzenie czy pole jest wolne po zajętym białym i czy mieści się w planszy
                                Plansza.pola[_y + 2 + i_][_x - (2 + i_)].setBackground(Color.YELLOW);
                                mozliwe_ruchy.add(Plansza.pola[_y + 2 + i_][_x - (2 + i_)]);//dodaje możliwy ruch dla wybranego pionka
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }

                } else if (_x == 0)//kraniec lewy ograniczenie
                {
                    if (Integer.parseInt(Plansza.pola[_y + 1][_x + 1].getActionCommand().substring(2, 3)) == 0) //jeśli prawy w dół jest wolne (na krańcu)
                    {
                        Plansza.pola[_y + 1][_x + 1].setBackground(Color.YELLOW);
                        pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                        mozliwe_ruchy.add(Plansza.pola[_y + 1][_x + 1]);//dodaje możliwy ruch dla wybranego pionka
                    }
                    //jeśli prawy w dół jest zajęty przez biały (na krańcu)
                    for (int i_ = 0; i_ < 7; i_ += 2) {
                        //zmienne potrzebne do ograniczeń
                        int c = _y + 1 + i_;
                        int d = _x + 1 + i_;
                        if (((c >= 0 && c <= 7) && (d >= 0 && d <= 7)) && (Integer.parseInt(Plansza.pola[_y + 1 + i_][_x + 1 + i_].getActionCommand().substring(2, 3)) == 2))//ograniczenie planszy i sprawdzenie czy pole jest zajęte przez biały
                        {
                            pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                            //zmienne potrzebne do dalszych ograniczeń
                            int a = _y + 2 + i_;
                            int b = _x + 2 + i_;

                            if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)) && (Integer.parseInt(Plansza.pola[_y + 2 + i_][_x + 2 + i_].getActionCommand().substring(2, 3)) == 0)) {//sprawdzenie czy pole jest wolne po zajętym białym i czy mieści się w planszy
                                Plansza.pola[_y + 2 + i_][_x + 2 + i_].setBackground(Color.YELLOW);
                                mozliwe_ruchy.add(Plansza.pola[_y + 2 + i_][_x + 2 + i_]);//dodaje możliwy ruch dla wybranego pionka
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }

                } else {//jeśli pionki nie są na krańcu planszy
                    if (Integer.parseInt(Plansza.pola[_y + 1][_x + 1].getActionCommand().substring(2, 3)) == 0) //jeśli prawy w dół jest wolne
                    {
                        Plansza.pola[_y + 1][_x + 1].setBackground(Color.YELLOW);
                        pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                        mozliwe_ruchy.add(Plansza.pola[_y + 1][_x + 1]);//dodaje możliwy ruch dla wybranego pionka
                    }


                    if ((Integer.parseInt(Plansza.pola[_y + 1][_x - 1].getActionCommand().substring(2, 3)) == 0)) {//jeśli lewy w dół jest wolne
                        Plansza.pola[_y + 1][_x - 1].setBackground(Color.YELLOW);
                        pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                        mozliwe_ruchy.add(Plansza.pola[_y + 1][_x - 1]);//dodaje możliwy ruch dla wybranego pionka
                    }
                    //jeśli lewy w dół jest zajęty przez biały
                    for (int i_ = 0; i_ < 7; i_ += 2) {
                        //zmienne potrzebne do ograniczeń
                        int c = _y + 1 + i_;
                        int d = _x - (1 + i_);
                        if (((c >= 0 && c <= 7) && (d >= 0 && d <= 7)) && (Integer.parseInt(Plansza.pola[_y + 1 + i_][_x - (1 + i_)].getActionCommand().substring(2, 3)) == 2))//ograniczenie planszy i sprawdzenie czy pole jest zajęte przez biały
                        {
                            pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                            //zmienne potrzebne do dalszych ograniczeń
                            int a = _y + 2 + i_;
                            int b = _x - (2 + i_);

                            if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)) && (Integer.parseInt(Plansza.pola[_y + 2 + i_][_x - (2 + i_)].getActionCommand().substring(2, 3)) == 0)) {//sprawdzenie czy pole jest wolne po zajętym białym i czy mieści się w planszy
                                Plansza.pola[_y + 2 + i_][_x - (2 + i_)].setBackground(Color.YELLOW);
                                mozliwe_ruchy.add(Plansza.pola[_y + 2 + i_][_x - (2 + i_)]);//dodaje możliwy ruch dla wybranego pionka
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    //jeśli prawy w dół jest zajęty przez biały
                    for (int i_ = 0; i_ < 7; i_ += 2) {
                        //zmienne potrzebne do ograniczeń
                        int c = _y + 1 + i_;
                        int d = _x + 1 + i_;
                        if (((c >= 0 && c <= 7) && (d >= 0 && d <= 7)) && (Integer.parseInt(Plansza.pola[_y + 1 + i_][_x + 1 + i_].getActionCommand().substring(2, 3)) == 2))//ograniczenie planszy i sprawdzenie czy pole jest zajęte przez biały
                        {
                            pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                            //zmienne potrzebne do dalszych ograniczeń
                            int a = _y + 2 + i_;
                            int b = _x + 2 + i_;

                            if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)) && (Integer.parseInt(Plansza.pola[_y + 2 + i_][_x + 2 + i_].getActionCommand().substring(2, 3)) == 0)) {//sprawdzenie czy pole jest wolne po zajętym białym i czy mieści się w planszy
                                Plansza.pola[_y + 2 + i_][_x + 2 + i_].setBackground(Color.YELLOW);
                                mozliwe_ruchy.add(Plansza.pola[_y + 2 + i_][_x + 2 + i_]);//dodaje możliwy ruch dla wybranego pionka
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }

        } else if (_k == 2&&Plansza.tura==2) //jesli naciśniemy na biały pionek
        {
            mozliwe_ruchy.clear(); //czyścimy żeby wyzerować ruchy z poprzedniego ruchu
            if (_t == 1)//jeśli naciśniemy na damkę białą
            {
                //ruch damki w lewą górę
                for (int l = 0; l < 7; l++) {
                    //zmienne potrzebne do ograniczeń
                    int a = _y - (1 + l);
                    int b = _x - (1 + l);
                    if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)))//ograniczenie planszy, jeśli dojdzie do krańca przerywa pętle
                    {
                        pierwsze_wcisniete_pole = this;//zapisanie współrzędnego wciśniętego pola
                        if (Integer.parseInt(Plansza.pola[_y - (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 0)//jeśli jest wolne pole dodaje do listy ruchów pola i je podświetla
                        {
                            Plansza.pola[_y - (1 + l)][_x - (1 + l)].setBackground(Color.YELLOW);
                            mozliwe_ruchy.add(Plansza.pola[_y - (1 + l)][_x - (1 + l)]);
                        } else if (Integer.parseInt(Plansza.pola[_y - (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 2) {//jeśli pole jest zajęte przez pionek biały, przerwanie pętli
                            break;
                        } else if ((Integer.parseInt(Plansza.pola[_y - (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 1) &&
                                ((((_y - (2 + l)) >= 0 && ((_y - (2 + l))) <= 7) && ((_x - (2 + l)) >= 0 && ((_x - (2 + l)) <= 7))) && (Integer.parseInt(Plansza.pola[_y - (2 + l)][_x - (2 + l)].getActionCommand().substring(2, 3)) == 1))) {//jeśli dwa pola są zajęte przez pionki czarne, przerwanie pętli
                            break;
                        }
                    } else {
                        break;
                    }
                }
                //ruch damki w prawą górę
                for (int l = 0; l < 7; l++) {
                    //zmienne potrzebne do ograniczeń
                    int a = _y - (1 + l);
                    int b = _x + (1 + l);
                    if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)))//ograniczenie planszy, jeśli dojdzie do krańca przerywa pętle
                    {
                        pierwsze_wcisniete_pole = this;//zapisanie współrzędnego wciśniętego pola
                        if (Integer.parseInt(Plansza.pola[_y - (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 0)//jeśli jest wolne pole dodaje do listy ruchów pola i je podświetla
                        {
                            Plansza.pola[_y - (1 + l)][_x + (1 + l)].setBackground(Color.YELLOW);
                            mozliwe_ruchy.add(Plansza.pola[_y - (1 + l)][_x + (1 + l)]);
                        } else if (Integer.parseInt(Plansza.pola[_y - (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 2) {//jeśli pole jest zajęte przez pionek biały, przerwanie pętli
                            break;
                        } else if ((Integer.parseInt(Plansza.pola[_y - (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 1) &&
                                ((((_y - (2 + l)) >= 0 && ((_y - (2 + l))) <= 7) && ((_x + (2 + l)) >= 0 && ((_x + (2 + l)) <= 7))) && (Integer.parseInt(Plansza.pola[_y - (2 + l)][_x + (2 + l)].getActionCommand().substring(2, 3)) == 1))) {//jeśli dwa pola są zajęte przez pionki czarne, przerwanie pętli
                            break;
                        }
                    } else {
                        break;
                    }
                }
                //ruch damki w prawy dół
                for (int l = 0; l < 7; l++) {
                    //zmienne potrzebne do ograniczeń
                    int a = _y + (1 + l);
                    int b = _x + (1 + l);
                    if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)))//ograniczenie planszy, jeśli dojdzie do krańca przerywa pętle
                    {
                        pierwsze_wcisniete_pole = this;//zapisanie współrzędnego wciśniętego pola
                        if (Integer.parseInt(Plansza.pola[_y + (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 0)//jeśli jest wolne pole dodaje do listy ruchów pola i je podświetla
                        {
                            Plansza.pola[_y + (1 + l)][_x + (1 + l)].setBackground(Color.YELLOW);
                            mozliwe_ruchy.add(Plansza.pola[_y + (1 + l)][_x + (1 + l)]);
                        } else if (Integer.parseInt(Plansza.pola[_y + (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 2) {//jeśli pole jest zajęte przez pionek biały, przerwanie pętli
                            break;
                        } else if ((Integer.parseInt(Plansza.pola[_y + (1 + l)][_x + (1 + l)].getActionCommand().substring(2, 3)) == 1) &&
                                ((((_y + (2 + l)) >= 0 && ((_y + (2 + l))) <= 7) && ((_x + (2 + l)) >= 0 && ((_x + (2 + l)) <= 7))) && (Integer.parseInt(Plansza.pola[_y + (2 + l)][_x + (2 + l)].getActionCommand().substring(2, 3)) == 1))) {//jeśli dwa pola są zajęte przez pionki czarne, przerwanie pętli
                            break;
                        }
                    } else {
                        break;
                    }
                }
                //ruch damki w lewy dół
                for (int l = 0; l < 7; l++) {
                    //zmienne potrzebne do ograniczeń
                    int a = _y + (1 + l);
                    int b = _x - (1 + l);
                    if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)))//ograniczenie planszy, jeśli dojdzie do krańca przerywa pętle
                    {
                        pierwsze_wcisniete_pole = this;//zapisanie współrzędnego wciśniętego pola
                        if (Integer.parseInt(Plansza.pola[_y + (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 0)//jeśli jest wolne pole dodaje do listy ruchów pola i je podświetla
                        {
                            Plansza.pola[_y + (1 + l)][_x - (1 + l)].setBackground(Color.YELLOW);
                            mozliwe_ruchy.add(Plansza.pola[_y + (1 + l)][_x - (1 + l)]);
                        } else if (Integer.parseInt(Plansza.pola[_y + (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 2) {//jeśli pole jest zajęte przez pionek biały, przerwanie pętli
                            break;
                        } else if ((Integer.parseInt(Plansza.pola[_y + (1 + l)][_x - (1 + l)].getActionCommand().substring(2, 3)) == 1) &&
                                ((((_y + (2 + l)) >= 0 && ((_y + (2 + l))) <= 7) && ((_x - (2 + l)) >= 0 && ((_x - (2 + l)) <= 7))) && (Integer.parseInt(Plansza.pola[_y + (2 + l)][_x - (2 + l)].getActionCommand().substring(2, 3)) == 1))) {//jeśli dwa pola są zajęte przez pionki czarne, przerwanie pętli
                            break;
                        }
                    } else {
                        break;
                    }
                }

            } else {//jeśli naciśniemy na pionek biały

                if (_x == 7)//kraniec prawy ograniczenie
                {
                    if (Integer.parseInt(Plansza.pola[_y - 1][_x - 1].getActionCommand().substring(2, 3)) == 0) //jeśli lewy w góre jest wolne (przy krańcu)
                    {
                        Plansza.pola[_y - 1][_x - 1].setBackground(Color.YELLOW);
                        pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                        mozliwe_ruchy.add(Plansza.pola[_y - 1][_x - 1]);//dodaje możliwy ruch dla wybranego pionka
                    }
                    //jeśli lewy w góre jest zajęty przez czarny (przy krańcu)
                    for (int i_ = 0; i_ < 7; i_ += 2) {
                        //zmienne potrzebne do ograniczeń
                        int c = _y - (1 + i_);
                        int d = _x - (1 + i_);
                        if (((c >= 0 && c <= 7) && (d >= 0 && d <= 7)) && (Integer.parseInt(Plansza.pola[_y - (1 + i_)][_x - (1 + i_)].getActionCommand().substring(2, 3)) == 1))//ograniczenie planszy i sprawdzenie czy pole jest zajęte przez czarny
                        {
                            pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                            //zmienne potrzebne do dalszych ograniczeń
                            int a = _y - (2 + i_);
                            int b = _x - (2 + i_);

                            if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)) && (Integer.parseInt(Plansza.pola[_y - (2 + i_)][_x - (2 + i_)].getActionCommand().substring(2, 3)) == 0)) {//sprawdzenie czy pole jest wolne po zajętym czarnym i czy mieści się w planszy
                                Plansza.pola[_y - (2 + i_)][_x - (2 + i_)].setBackground(Color.YELLOW);
                                mozliwe_ruchy.add(Plansza.pola[_y - (2 + i_)][_x - (2 + i_)]);//dodaje możliwy ruch dla wybranego pionka
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }

                } else if (_x == 0)//kraniec lewy ograniczenie
                {
                    if (Integer.parseInt(Plansza.pola[_y - 1][_x + 1].getActionCommand().substring(2, 3)) == 0) //jeśli prawy w góre jest wolne (przy krańcu)
                    {
                        Plansza.pola[_y - 1][_x + 1].setBackground(Color.YELLOW);
                        pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                        mozliwe_ruchy.add(Plansza.pola[_y - 1][_x + 1]);//dodaje możliwy ruch dla wybranego pionka
                    }
                    //jeśli prawy w góre jest zajęty przez czarny (przy krańcu)
                    for (int i_ = 0; i_ < 7; i_ += 2) {
                        //zmienne potrzebne do ograniczeń
                        int c = _y - (1 + i_);
                        int d = _x + 1 + i_;
                        if (((c >= 0 && c <= 7) && (d >= 0 && d <= 7)) && (Integer.parseInt(Plansza.pola[_y - (1 + i_)][_x + 1 + i_].getActionCommand().substring(2, 3)) == 1)) {//ograniczenie planszy i sprawdzenie czy pole jest zajęte przez czarny
                            pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                            //zmienne potrzebne do dalszych ograniczeń
                            int a = _y - (2 + i_);
                            int b = _x + 2 + i_;

                            if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)) && (Integer.parseInt(Plansza.pola[_y - (2 + i_)][_x + 2 + i_].getActionCommand().substring(2, 3)) == 0)) {//sprawdzenie czy pole jest wolne po zajętym czarnym i czy mieści się w planszy
                                Plansza.pola[_y - (2 + i_)][_x + 2 + i_].setBackground(Color.YELLOW);
                                mozliwe_ruchy.add(Plansza.pola[_y - (2 + i_)][_x + 2 + i_]);//dodaje możliwy ruch dla wybranego pionka
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }

                } else {//jeśli pionki nie są na krańcu planszy
                    if (Integer.parseInt(Plansza.pola[_y - 1][_x + 1].getActionCommand().substring(2, 3)) == 0)//jeśli prawa w góre jest wolne
                    {
                        Plansza.pola[_y - 1][_x + 1].setBackground(Color.YELLOW);
                        pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                        mozliwe_ruchy.add(Plansza.pola[_y - 1][_x + 1]);//dodaje możliwy ruch dla wybranego pionka
                    }
                    if (Integer.parseInt(Plansza.pola[_y - 1][_x - 1].getActionCommand().substring(2, 3)) == 0)//jeśli lewa w góre jest wolne
                    {
                        Plansza.pola[_y - 1][_x - 1].setBackground(Color.YELLOW);
                        pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                        mozliwe_ruchy.add(Plansza.pola[_y - 1][_x - 1]);//dodaje możliwy ruch dla wybranego pionka
                    }
                    //jeśli prawy w góre jest zajęty przez czarny
                    for (int i_ = 0; i_ < 7; i_ += 2) {
                        //zmienne potrzebne do ograniczeń
                        int c = _y - (1 + i_);
                        int d = _x + 1 + i_;
                        if (((c >= 0 && c <= 7) && (d >= 0 && d <= 7)) && (Integer.parseInt(Plansza.pola[_y - (1 + i_)][_x + 1 + i_].getActionCommand().substring(2, 3)) == 1)) {//ograniczenie planszy i sprawdzenie czy pole jest zajęte przez czarny
                            pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                            //zmienne potrzebne do dalszych ograniczeń
                            int a = _y - (2 + i_);
                            int b = _x + 2 + i_;

                            if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)) && (Integer.parseInt(Plansza.pola[_y - (2 + i_)][_x + 2 + i_].getActionCommand().substring(2, 3)) == 0)) {//sprawdzenie czy pole jest wolne po zajętym czarnym i czy mieści się w planszy
                                Plansza.pola[_y - (2 + i_)][_x + 2 + i_].setBackground(Color.YELLOW);
                                mozliwe_ruchy.add(Plansza.pola[_y - (2 + i_)][_x + 2 + i_]);//dodaje możliwy ruch dla wybranego pionka
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    //jeśli lewy w góre jest zajęty przez czarny
                    for (int i_ = 0; i_ < 7; i_ += 2) {
                        //zmienne potrzebne do ograniczeń
                        int c = _y - (1 + i_);
                        int d = _x - (1 + i_);
                        if (((c >= 0 && c <= 7) && (d >= 0 && d <= 7)) && (Integer.parseInt(Plansza.pola[_y - (1 + i_)][_x - (1 + i_)].getActionCommand().substring(2, 3)) == 1)) {//ograniczenie planszy i sprawdzenie czy pole jest zajęte przez czarny
                            pierwsze_wcisniete_pole = this;//zapisuje pole które wybrałem żeby później usunąc ikone z pola
                            //zmienne potrzebne do dalszych ograniczeń
                            int a = _y - (2 + i_);
                            int b = _x - (2 + i_);

                            if (((a >= 0 && a <= 7) && (b >= 0 && b <= 7)) && (Integer.parseInt(Plansza.pola[_y - (2 + i_)][_x - (2 + i_)].getActionCommand().substring(2, 3)) == 0)) {//sprawdzenie czy pole jest wolne po zajętym czarnym i czy mieści się w planszy
                                Plansza.pola[_y - (2 + i_)][_x - (2 + i_)].setBackground(Color.YELLOW);
                                mozliwe_ruchy.add(Plansza.pola[_y - (2 + i_)][_x - (2 + i_)]);//dodaje możliwy ruch dla wybranego pionka
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        } else if (_k == 0) {
            if (mozliwe_ruchy.contains(this)) //sprawdza czy wolne pole na który chcemy przesunąc pionek jest w liście możliwych ruchów
            {
                pierwsze_wcisniete_pole.setIcon(null); //usuwa ikone z poprzedniego pola

                String buttonText2 = pierwsze_wcisniete_pole.getActionCommand();
                //współrzędne, kolor i typ poprzedniego pola
                String y2 = buttonText2.substring(0, 1);
                String x2 = buttonText2.substring(1, 2);
                String k2 = buttonText2.substring(2, 3);
                String t2 = buttonText2.substring(3, 4);
                pierwsze_wcisniete_pole.setActionCommand(y2 + x2 + "0" + t2); //zaktualizowanie koloru i typu poprzedniego pola


                if (k2.equals("2")) //equals to jest to samo co k2=="2" bo to w java nie jest poprawne
                {
                    if (_y == 0 || t2.equals("1")) {
                        //damka biała
                        Plansza.pola[_y][_x].setIcon(pionek_bialy_damka);//dodaje pionek do nowego pola
                        Plansza.pola[_y][_x].setActionCommand(String.valueOf(i) + String.valueOf(j) + k2 + "1");//aktualizuje kolor i typ nowego pola
                    } else {
                        //normalny pionek biały
                        Plansza.pola[_y][_x].setIcon(pionek_bialy);//dodaje pionek do nowego pola
                        Plansza.pola[_y][_x].setActionCommand(String.valueOf(i) + String.valueOf(j) + k2 + "0");//aktualizuje kolor i typ nowego pola
                    }

                } else {
                    if (_y == 7 || t2.equals("1")) {
                        //damka czarna
                        Plansza.pola[_y][_x].setIcon(pionek_czarny_damka);//dodaje pionek damki do nowego pola
                        Plansza.pola[_y][_x].setActionCommand(String.valueOf(i) + String.valueOf(j) + k2 + "1");//aktualizuje kolor i typ nowego pola
                    } else {
                        //normalny pionek czarny
                        Plansza.pola[_y][_x].setIcon(pionek_czarny);//dodaje pionek do nowego pola
                        Plansza.pola[_y][_x].setActionCommand(String.valueOf(i) + String.valueOf(j) + k2 + "0");//aktualizuje kolor i typ nowego pola
                    }
                }

                int d_y, d_x, pop_y, pop_x;
                pop_y = Integer.parseInt(y2);
                pop_x = Integer.parseInt(x2);
                d_x = pop_x - _x;//d_x=(współrzędne x pola z którego przesunelismy pionek) - (współrzędne x pola na które przesunelismy pionek)
                d_y = pop_y - _y;//d_x=(współrzędne y pola z którego przesunelismy pionek) - (współrzędne y pola na które przesunelismy pionek)
                //określenie w którą stronę ma iść pętla zbijająca pionki
                if (d_x > 0 && d_y > 0) {//prawy dół
                    d_x = 1;
                    d_y = 1;
                } else if (d_x < 0 && d_y > 0) {//lewy dół
                    d_x = -1;
                    d_y = 1;
                } else if (d_x < 0 && d_y < 0) {//lewa góra
                    d_x = -1;
                    d_y = -1;
                } else if (d_x > 0 && d_y < 0) {//prawa góra
                    d_x = 1;
                    d_y = -1;
                }

                int l = pop_x;
                int o = pop_y;
                //pętla wykonuje się do momentu aż współrzędne poprzedniego pola nie będzię równe współrzędnemu pola na które przesuneliśmy pionek
                while (l != _x && o != _y) {
                    if (Integer.parseInt(Plansza.pola[o][l].getActionCommand().substring(2, 3)) != _k) {//jeśli przesuwamy biały zbijamy czarne, jeśli przesuwamy czarne zbijamy białe
                        if (Integer.parseInt(Plansza.pola[o][l].getActionCommand().substring(2, 3)) == 1) {//jeśli zbijamy czarny dodajemy pionki do zbitych pionków czarnych
                            zbite_pionki_czarne++;
                        } else if (Integer.parseInt(Plansza.pola[o][l].getActionCommand().substring(2, 3)) == 2) {//jeśli zbijamy biały dodajemy pionki do zbitych pionków białych
                            zbite_pionki_biale++;
                        }
                        Plansza.pola[o][l].setIcon(null);//usunięcie pionka
                        Plansza.pola[o][l].setActionCommand(String.valueOf(o) + String.valueOf(l) + "0" + "0");//aktualizuje kolor i typ pola z którego usunieliśmy pionka
                    }
                    //dekrementacja warunków pętli
                    l -= d_x;
                    o -= d_y;
                }
                //zmiana tury gry (2-tura białych, 1-tura czarnych)
                if (Plansza.tura==2)
                {
                    Plansza.tura=1;
                } else if (Plansza.tura==1) {

                    Plansza.tura=2;
                }
            }
        }

        Plansza.aktualizuj_label(12-zbite_pionki_czarne,12-zbite_pionki_biale);//aktualizowanie ilości pozostałych pionków na hud u góry planszy
        if (zbite_pionki_czarne == 12) {//jeśli wszystkie czarne pionki zostaną zbite
            JOptionPane.showMessageDialog(this, "Wygrywają pionki białe");//wygrana białych
            zbite_pionki_czarne = 0;//zerowanie zmiennej pod nową grę

        } else if (zbite_pionki_biale == 12) {//jeśli wszystkie białe pionki zostaną zbite
            JOptionPane.showMessageDialog(this, "Wygrywają pionki czarne");//wygrana czarnych
            zbite_pionki_biale = 0;//zerowanie zmiennej pod nową grę
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }
}