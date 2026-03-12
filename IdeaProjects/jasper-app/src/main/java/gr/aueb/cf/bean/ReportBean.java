package gr.aueb.cf.bean;

import gr.aueb.cf.model.Person;
import gr.aueb.cf.service.ReportService;

import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

@Named
@RequestScoped
public class ReportBean {

    @Inject
    private ReportService reportService;

    private List<Person> getPersons() {
        List<Person> list = new ArrayList<>();
        list.add(new Person("Δημήτρης Μπαλντούμης", "jimmy@example.com", "6901234567"));
        list.add(new Person("Μαρία Παπαδοπούλου",   "maria@example.com", "6912345678"));
        list.add(new Person("Νίκος Γεωργίου",       "nikos@example.com", "6923456789"));
        list.add(new Person("Ελένη Κωνσταντίνου",   "eleni@example.com", "6934567890"));
        list.add(new Person("Κώστας Αντωνίου",      "kostas@example.com","6945678901"));
        return list;
    }

    public void downloadPdf() {
        try {
            byte[] pdf = reportService.generatePersonsPdf(getPersons());

            FacesContext fc = FacesContext.getCurrentInstance();
            ExternalContext ec = fc.getExternalContext();

            ec.responseReset();
            ec.setResponseContentType("application/pdf");
            ec.setResponseContentLength(pdf.length);
            ec.setResponseHeader("Content-Disposition",
                    "attachment; filename=\"persons_report.pdf\"");

            OutputStream out = ec.getResponseOutputStream();
            out.write(pdf);
            out.flush();

            fc.responseComplete();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}