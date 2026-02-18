package report.service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;

import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;

public class ReportService {

	
	   public byte[] generateWordReport() throws Exception {

	        InputStream reportStream =
	                getClass().getResourceAsStream("/jasper/main.jrxml");

	        JasperReport jasperReport =
	                JasperCompileManager.compileReport(reportStream);

	        JasperPrint jasperPrint =
	                JasperFillManager.fillReport(
	                        jasperReport,
	                        new HashMap<>(),
	                        new JREmptyDataSource()
	                );

	        ByteArrayOutputStream boas = new ByteArrayOutputStream();

	        JRDocxExporter exporter = new JRDocxExporter();
	        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
	        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(boas));
	        exporter.exportReport();

	        return boas.toByteArray();
	    }
}
