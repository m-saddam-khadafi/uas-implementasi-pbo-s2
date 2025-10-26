import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimplePdfExporterConfiguration;

import java.sql.Connection;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

public class ReportGenerator {

    public void generateStudentListPdf(Integer minId, Integer maxId) {
        Connection conn = null;
        FileOutputStream outputStream = null;

        try {
            System.out.println("=== Starting PDF Generation ===");
            System.out.println("  - Min Student ID: " + minId);
            System.out.println("  - Max Student ID: " + maxId);

            conn = DatabaseConnector.getConnection();
            System.out.println("✓ Database connection established.");

            String reportSrcFile = "src/reports/student_report.jrxml";
            File jrxmlFile = new File(reportSrcFile);

            if (!jrxmlFile.exists()) {
                System.err.println("✗ ERROR: File JRXML tidak ditemukan di: " + jrxmlFile.getAbsolutePath());
                return;
            }
            System.out.println("✓ JRXML file found: " + jrxmlFile.getAbsolutePath());

            System.out.println("⏳ Compiling report...");
            JasperReport jasperReport = JasperCompileManager.compileReport(reportSrcFile);
            System.out.println("✓ Report compiled successfully.");

            Map<String, Object> parameters = new HashMap<>();
            parameters.put("MIN_STUDENT_ID", minId);
            parameters.put("MAX_STUDENT_ID", maxId);

            System.out.println("⏳ Filling report with data...");
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);
            System.out.println("✓ Report filled with data.");
            System.out.println("  - Total pages: " + jasperPrint.getPages().size());
            System.out.println("  - Report name: " + jasperPrint.getName());

            String destPdfFile = "src/reports/studentList.pdf";
            File pdfFile = new File(destPdfFile);

            File parentDir = pdfFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
                System.out.println("✓ Created directory: " + parentDir.getAbsolutePath());
            }

            if (pdfFile.exists()) {
                boolean deleted = pdfFile.delete();
                System.out.println("✓ Deleted old PDF file: " + deleted);
            }

            System.out.println("⏳ Exporting to PDF...");
            outputStream = new FileOutputStream(pdfFile);

            JRPdfExporter exporter = new JRPdfExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));

            SimplePdfExporterConfiguration configuration = new SimplePdfExporterConfiguration();
            configuration.setMetadataAuthor("University Management System");
            configuration.setMetadataTitle("Student Directory Report");

            System.setProperty("net.sf.jasperreports.export.pdf.force.svg.shapes", "true");

            exporter.setConfiguration(configuration);

            exporter.exportReport();

            outputStream.flush();
            outputStream.close();
            outputStream = null;

            System.out.println("✓ PDF exported successfully!");
            System.out.println("✓ PDF file size: " + pdfFile.length() + " bytes");
            System.out.println("✓ PDF location: " + pdfFile.getAbsolutePath());
            System.out.println("=== PDF Generation Complete ===");

        } catch (JRException e) {
            System.err.println("✗ JasperReports Error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("✗ General Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                    System.out.println("✓ Output stream closed.");
                } catch (Exception e) {
                    System.err.println("✗ Error closing output stream: " + e.getMessage());
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("✓ Database connection closed.");
                } catch (Exception e) {
                    System.err.println("✗ Error closing database connection: " + e.getMessage());
                }
            }
        }
    }
}