package ht.fds.mbds.ayoubfariat.tp2;

/** Test direct de l'outil météo, sans appel au LLM. */
public class TestMeteo {
    public static void main(String[] args) {
        MeteoTool tool = new MeteoTool();
        System.out.println(tool.previsionsPluie(48.85, 2.35, 3));
        System.out.println("Pluie prévue au-dessus du seuil : " + tool.isPluiePrevue(48.85, 2.35, 3));
        System.out.println(tool.geolocaliser("Paris,France"));
    }
}
