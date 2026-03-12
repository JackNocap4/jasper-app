package gr.aueb.cf.service;

import gr.aueb.cf.model.Person;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import javax.enterprise.context.ApplicationScoped;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class ReportService {

    public byte[] generatePersonsPdf(List<Person> persons) throws Exception {

        InputStream template = getClass()
                .getResourceAsStream("/reports/persons_report.jrxml");

        if (template == null) {
            throw new RuntimeException("Template not found!");
        }

        JasperReport jasperReport = JasperCompileManager.compileReport(template);

        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(persons);

        Map<String, Object> params = new HashMap<>();
        params.put("reportTitle", "Λίστα Ατόμων");

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}