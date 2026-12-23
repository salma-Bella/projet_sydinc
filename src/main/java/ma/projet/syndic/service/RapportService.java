package ma.projet.syndic.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class RapportService {

    // Export CSV simple
    public void exporterCSV(List<String[]> lignes, String cheminFichier) throws IOException {
        try (FileWriter writer = new FileWriter(cheminFichier)) {
            for (String[] ligne : lignes) {
                writer.write(String.join(",", ligne));
                writer.write("\n");
            }
        }
    }

    // Export PDF basique
    public void exporterPDF(String titre, List<String> lignesTexte, String cheminFichier) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream content = new PDPageContentStream(document, page)) {
                content.setFont(PDType1Font.HELVETICA_BOLD, 18);
                content.beginText();
                content.newLineAtOffset(50, 750);
                content.showText(titre);
                content.endText();

                content.setFont(PDType1Font.HELVETICA, 12);
                float y = 720;
                for (String ligne : lignesTexte) {
                    content.beginText();
                    content.newLineAtOffset(50, y);
                    content.showText(ligne);
                    content.endText();
                    y -= 15;
                }
            }

            document.save(cheminFichier);
        }
    }

    // Exemple : Rapport de situation de trésorerie
    public void genererTresorierPDF(String residence, LocalDate date, List<String[]> donnees, String chemin) throws IOException {
        List<String> lignes = new java.util.ArrayList<>();
        lignes.add("Rapport de trésorerie");
        lignes.add("Résidence : " + residence);
        lignes.add("Date du rapport : " + date);
        lignes.add("----------------------------------------");
        lignes.add(String.format("%-15s %10s %10s", "Compte", "Dépenses", "Solde"));
        for (String[] d : donnees) {
            lignes.add(String.format("%-15s %10s %10s", d[0], d[1], d[2]));
        }

        exporterPDF("Situation de trésorerie", lignes, chemin);
    }
}