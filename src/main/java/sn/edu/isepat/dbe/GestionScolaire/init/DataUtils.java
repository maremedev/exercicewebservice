package sn.edu.isepat.dbe.GestionScolaire.init;

import java.util.Random;

public class DataUtils {

    public static String[] noms_senegalais = {
            "Ndiaye", "Diop", "Sow", "Ba", "Diouf", "Fall", "Gaye", "Sy", "Diallo", "Kane",
            "Diagne", "Gueye", "Mbaye", "Touré", "Sarr", "Seck", "Thiam", "Sane", "Sagna", "Ndao",
            "Lo", "Ba", "Cisse", "Faye", "Niang", "Niane", "Ndoye", "Diatta", "Diene",
            "Samb", "Ndour", "Tall", "Sakho", "Dione", "Gning", "Coly", "Ngom",
            "Balde", "Barry", "Fofana", "Bah", "Camara", "Keita", "Traore",
            "Sissokho", "Doucoure", "Diakhate", "Diarra", "Dabo"
    };

    public static String[] noms_africains = {
            "Diallo", "Traore", "Keita", "Camara", "Kone", "Coulibaly",
            "Ouattara", "Kouame", "Yao", "Mensah", "Boateng", "Adebayo",
            "Okafor", "Balogun", "Nwankwo", "Abiola", "Zuma", "Nkosi",
            "Dlamini", "Moyo", "Ndlovu", "Sissoko", "Fofana", "Barry",
            "Bah", "Sylla", "Bangoura", "Conde", "Sanogo"
    };

    public static String[] prenoms_filles_senegalais = {
            "Awa", "Fatou", "Aminata", "Khady", "Astou", "Ndeye", "Coumba", "Mariama",
            "Ramatoulaye", "Sokhna", "Aissatou", "Bineta", "Hawa", "Fanta", "Mame",
            "Nafi", "Seynabou", "Yacine", "Adja", "Nafissatou", "Djeneba", "Rokia",
            "Kadiatou", "Bintou", "Zeyna", "Aicha", "Fatimata", "Khaira"
    };

    public static String[] prenoms_filles_africains = {
            "Amina", "Fatou", "Awa", "Zainab", "Halima", "Salma", "Khadija",
            "Yasmina", "Nour", "Imane", "Sara", "Aya", "Mariam", "Dalia",
            "Hanan", "Amal", "Safia", "Malika", "Zohra", "Latifa"
    };

    public static String[] prenoms_garcons_senegalais = {
            "Mamadou", "Ousmane", "Ibrahima", "Cheikh", "Pape", "Babacar",
            "Modou", "Lamine", "Alioune", "Abdoulaye", "Amadou", "Oumar",
            "Moussa", "Boubacar", "Khadim", "Birame", "Moustapha",
            "Samba", "Assane", "Mor", "Tidiane", "Sidy", "Adama"
    };

    public static String[] prenoms_garcons_africains = {
            "Ibrahim", "Issa", "Ali", "Youssouf", "Souleymane", "Idrissa",
            "Mahmoud", "Hassan", "Djibril", "Seydou", "Alassane",
            "Kwame", "Kofi", "Kojo", "Chinedu", "Emeka", "Obinna",
            "Nnamdi", "Thabo", "Sipho", "Nkosi", "Jabari"
    };

    public static String getRandom(String[] tab) {
        Random r = new Random();
        return tab[r.nextInt(tab.length)];
    }
}