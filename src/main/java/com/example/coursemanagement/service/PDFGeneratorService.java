package com.example.coursemanagement.service;

import com.example.coursemanagement.model.Course;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class PDFGeneratorService {

    public ByteArrayInputStream generateCoursePDF(Course course) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(out);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        // Titre du document
        Paragraph title = new Paragraph("Fiche du Cours")
                .setTextAlignment(TextAlignment.CENTER)
                .setFontSize(18)
                .setBold();
        document.add(title);

        // Tableau des informations
        float[] columnWidths = {1, 2};
        Table table = new Table(columnWidths);
        
        // En-tête du tableau
        table.addHeaderCell(new Paragraph("Information").setBold());
        table.addHeaderCell(new Paragraph("Détails").setBold());
        
        // Contenu du tableau
        addRow(table, "Titre", course.getTitle());
        addRow(table, "Code", course.getCode());
        addRow(table, "Niveau", course.getLevel());
        addRow(table, "Enseignant", course.getTeacher());
        addRow(table, "Durée", course.getDuration());
        addRow(table, "Étudiants", String.valueOf(course.getStudents()));
        addRow(table, "Horaire", course.getSchedule());
        addRow(table, "Salle", course.getRoom());
        addRow(table, "Statut", course.getStatus().toString());
        
        document.add(table);

        // Description
        Paragraph descriptionTitle = new Paragraph("Description:").setBold();
        document.add(descriptionTitle);
        
        Paragraph description = new Paragraph(course.getDescription());
        document.add(description);

        document.close();
        return new ByteArrayInputStream(out.toByteArray());
    }

    private void addRow(Table table, String label, String value) {
        table.addCell(new Paragraph(label).setBold());
        table.addCell(new Paragraph(value != null ? value : ""));
    }
}