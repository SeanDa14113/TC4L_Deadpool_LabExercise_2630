package view;

import controller.OpportunityController;
import model.*;
import java.util.List;
import java.awt.*;
import javax.swing.*;
import static view.CoordinatorDashboard.button;

public class OpportunityScreen extends JPanel {
    private final OpportunityController controller = new OpportunityController();
    private List<Company> companies;
    private List<Opportunity> jobs;
    private final JComboBox<String> company = new JComboBox<>();
    private final JComboBox<String> job = new JComboBox<>();
    private final JComboBox<String> employer = new JComboBox<>();
    private final JTextField companyId = new JTextField(), name = new JTextField();
    private final JTextField jobId = new JTextField(), position = new JTextField();
    private final JSpinner capacity = new JSpinner(new SpinnerNumberModel(1,1,Integer.MAX_VALUE,1));
    private final JLabel message = new JLabel("Choose an existing record to edit it.");

    public OpportunityScreen() {
        super(new BorderLayout(0,12));
        JPanel forms = new JPanel(new GridLayout(1,2,20,0));
        JPanel left = form("Company"), right = form("Opportunity");
        field(left,"Record",company);
        field(left,"Company ID",companyId);
        field(left,"Name",name);
        left.add(button("Save company",this::saveCompany));
        field(right,"Record",job);
        field(right,"Opportunity ID",jobId);
        field(right,"Employer",employer);
        field(right,"Position",position);
        field(right,"Slots",capacity);
        right.add(button("Save opportunity",this::saveOpportunity));
        forms.add(left);
        forms.add(right);
        add(forms);
        add(message,BorderLayout.SOUTH);
        company.addActionListener(e -> {
            int i = company.getSelectedIndex()-1;
            companyId.setEditable(i<0);
            companyId.setText(i<0 ? "" : companies.get(i).getId());
            name.setText(i<0 ? "" : companies.get(i).getName());
        });
        job.addActionListener(e -> {
            int i = job.getSelectedIndex()-1;
            Opportunity o = i<0 ? null : jobs.get(i);
            jobId.setEditable(i<0);
            jobId.setText(o==null ? "" : o.getId());
            position.setText(o==null ? "" : o.getPosition());
            capacity.setValue(o==null ? 1 : o.getCapacity());
            employer.setSelectedIndex(o==null ? -1 : companies.indexOf(o.getCompany()));
        });
        showCompanies();
        showOpportunities();
    }

    private JPanel form(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        return panel;
    }

    private void field(JPanel panel,String title,JComponent input) {
        JPanel row = new JPanel(new BorderLayout(8,0));
        row.setAlignmentX(LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE,38));
        JLabel label = new JLabel(title);
        label.setPreferredSize(new Dimension(115,28));
        row.add(label,BorderLayout.WEST);
        row.add(input);
        panel.add(row);
        panel.add(Box.createVerticalStrut(8));
    }

    public void showCompanies() {
        companies = controller.listCompanies();
        int selected = employer.getSelectedIndex();
        company.removeAllItems();
        employer.removeAllItems();
        company.addItem("New company");
        for (Company c : companies) {
            String text = c.getId()+" - "+c.getName();
            company.addItem(text);
            employer.addItem(text);
        }
        employer.setSelectedIndex(selected);
    }

    public void showOpportunities() {
        jobs = controller.listOpportunities();
        job.removeAllItems();
        job.addItem("New opportunity");
        for (Opportunity o : jobs) job.addItem(o.getId()+" - "+o.getPosition()+" ("+o.getCapacity()+")");
    }

    public void saveCompany() {
        int i = company.getSelectedIndex()-1;
        if (i<0) controller.createCompany(companyId.getText(),name.getText());
        else controller.editCompany(companies.get(i),name.getText());
        message.setText("Saved company "+companyId.getText());
        showCompanies();
    }

    public void saveOpportunity() {
        int i = job.getSelectedIndex()-1;
        if (employer.getSelectedIndex()<0) throw new IllegalArgumentException("Select an employer.");
        Company c = companies.get(employer.getSelectedIndex());
        try { capacity.commitEdit(); }
        catch (java.text.ParseException ex) { throw new IllegalArgumentException("Enter a positive whole number."); }
        int slots = (Integer)capacity.getValue();
        if (i<0) controller.createOpportunity(jobId.getText(),c,position.getText(),slots);
        else controller.editOpportunity(jobs.get(i),c,position.getText(),slots);
        message.setText("Saved opportunity "+jobId.getText());
        showOpportunities();
    }
}
