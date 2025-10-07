import business.Carte;
import service.CroupierService;
import service.impl.CroupierServiceImpl;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static CroupierService croupierService = new CroupierServiceImpl();

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        croupierService.constituerJeu();

        //https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html
        System.out.println("Welcome to poker !");
        croupierService.melangerCartes();
        ArrayList<Carte> main = croupierService.distribuerCartes(5);
        System.out.println(main);
        System.out.println(croupierService.analyserMain(main));
        System.out.println(croupierService.analyserMainStream(main));
    }


}











