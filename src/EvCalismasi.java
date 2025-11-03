import java.util.*;

public class EvCalismasi {

    // Türkiye'nin ilk 10 plaka koduna sahip şehirleri ve kodları
    private static final Map<String, String> TUM_SEHIRLER_MAP = new LinkedHashMap<>();
    static {
        TUM_SEHIRLER_MAP.put("01", "Adana");
        TUM_SEHIRLER_MAP.put("02", "Adıyaman");
        TUM_SEHIRLER_MAP.put("03", "Afyonkarahisar");
        TUM_SEHIRLER_MAP.put("04", "Ağrı");
        TUM_SEHIRLER_MAP.put("05", "Amasya");
        TUM_SEHIRLER_MAP.put("06", "Ankara");
        TUM_SEHIRLER_MAP.put("07", "Antalya");
        TUM_SEHIRLER_MAP.put("08", "Artvin");
        TUM_SEHIRLER_MAP.put("09", "Aydın");
        TUM_SEHIRLER_MAP.put("10", "Balıkesir");
    }

    public static void main(String[] args) {

        // 1. Rasgele Şehir Seçimi ve Listesi Oluşturma
        String[] rastgeleSehirler = rastgeleSehirListesiOlustur(TUM_SEHIRLER_MAP, 10);
        System.out.println("--- 1. Rasgele 10 Şehir Listesi (Dizi) ---");
        listeleDizi(rastgeleSehirler);

        // Not: 3D Dizi Konsepti (Gereksinimi karşılamak için basit bir gösterim)
        System.out.println("\n--- 1. 3D Dizi Örneği (String[2][1][5]) ---");
        String[][][] ucBoyutluDizi = ucBoyutluDiziOlustur(rastgeleSehirler);
        listele3D(ucBoyutluDizi);


        // 2. Map İçine Şehirleri ve Plaka Kodlarını Ekleme ve Yazdırma
        Map<String, String> sehirPlakaMap = sehirPlakaMapOlustur(rastgeleSehirler, TUM_SEHIRLER_MAP);
        System.out.println("\n--- 2. Şehir-Plaka Map (Plaka Kodu: Şehir Adı) ---");
        yazdirMap(sehirPlakaMap);

        // 3. Sıralama Algoritması (Bubble Sort - Şehir İsimlerine Göre)
        System.out.println("\n--- 3. Sıralama Algoritması (Bubble Sort ile Sıralanmış Şehirler) ---");
        String[] siraliSehirler = Arrays.copyOf(rastgeleSehirler, rastgeleSehirler.length); // Orijinal diziyi korumak için kopyala
        siralaBubbleSort(siraliSehirler);
        listeleDizi(siraliSehirler);

        // 4. Arama Algoritması (Lineer Search)
        String aranacakSehir = rastgeleSehirler[new Random().nextInt(rastgeleSehirler.length)]; // Rastgele bir şehir seç
        System.out.println("\n--- 4. Arama Algoritması (Lineer Search) ---");
        int index = araLineerSearch(rastgeleSehirler, aranacakSehir);
        if (index != -1) {
            System.out.println("Aranan şehir: *" + aranacakSehir + "* - Dizideki indeksi: *" + index + "*");
        } else {
            System.out.println("Aranan şehir: *" + aranacakSehir + "* - Dizide bulunamadı.");
        }
    }

    // --- Fonksiyonlar ---

    /** 1.1 Rasgele şehir listesi oluşturur. */
    public static String[] rastgeleSehirListesiOlustur(Map<String, String> tumSehirler, int adet) {
        List<String> sehirler = new ArrayList<>(tumSehirler.values());
        Collections.shuffle(sehirler); // Listeyi karıştır

        String[] rastgeleSecilenler = new String[Math.min(adet, sehirler.size())];
        for (int i = 0; i < rastgeleSecilenler.length; i++) {
            rastgeleSecilenler[i] = sehirler.get(i);
        }
        return rastgeleSecilenler;
    }

    /** 1.2 Basit bir 3D dizi oluşturma. */
    public static String[][][] ucBoyutluDiziOlustur(String[] sehirler) {
        // [2 katman][1 satır][5 sütun] şeklinde basit bir 3D dizi yapısı
        String[][][] dizi = new String[2][1][5];
        int k = 0;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 1; j++) {
                for (int l = 0; l < 5; l++) {
                    if (k < sehirler.length) {
                        dizi[i][j][l] = sehirler[k++];
                    } else {
                        dizi[i][j][l] = "BOŞ";
                    }
                }
            }
        }
        return dizi;
    }

    /** 1.3 Diziyi listeleme fonksiyonu. */
    public static void listeleDizi(String[] dizi) {
        for (int i = 0; i < dizi.length; i++) {
            System.out.println((i + 1) + ". " + dizi[i]);
        }
    }

    /** 1.4 3D diziyi listeleme fonksiyonu. */
    public static void listele3D(String[][][] dizi) {
        for (int i = 0; i < dizi.length; i++) {
            System.out.println("Katman " + (i + 1) + ":");
            for (int j = 0; j < dizi[i].length; j++) {
                System.out.print("  [");
                for (int k = 0; k < dizi[i][j].length; k++) {
                    System.out.print(dizi[i][j][k] + (k < dizi[i][j].length - 1 ? ", " : ""));
                }
                System.out.println("]");
            }
        }
    }

    /** 2. Şehir-Plaka Map'i oluşturma. */
    public static Map<String, String> sehirPlakaMapOlustur(String[] sehirler, Map<String, String> tumSehirler) {
        Map<String, String> map = new HashMap<>();
        for (String sehir : sehirler) {
            // Plaka kodunu bulmak için ana listede arama yap
            for (Map.Entry<String, String> entry : tumSehirler.entrySet()) {
                if (entry.getValue().equals(sehir)) {
                    map.put(entry.getKey(), sehir); // Plaka kodu anahtar, şehir değer
                    break;
                }
            }
        }
        return map;
    }

    /** 2. Map içeriğini yazdırma fonksiyonu. */
    public static void yazdirMap(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println("Plaka Kodu *" + entry.getKey() + "*: " + entry.getValue());
        }
    }

    /** 3. Sıralama Algoritması (Bubble Sort). */
    public static void siralaBubbleSort(String[] dizi) {
        int n = dizi.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Şehir isimlerini alfabetik olarak karşılaştır
                if (dizi[j].compareTo(dizi[j + 1]) > 0) {
                    // Takas et
                    String temp = dizi[j];
                    dizi[j] = dizi[j + 1];
                    dizi[j + 1] = temp;
                }
            }
        }
    }

    /** 4. Arama Algoritması (Lineer Search). */
    public static int araLineerSearch(String[] dizi, String hedef) {
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i].equalsIgnoreCase(hedef)) {
                return i; // Bulundu, indeksi döndür
            }
        }
        return -1; // Bulunamadı
    }
}