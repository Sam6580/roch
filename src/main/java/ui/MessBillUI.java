package ui;

import client.MessClient;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;

public class MessBillUI extends JFrame {
	private JTextField txtName;
	private JButton btnAnalyze;
	private JPanel chartPanel;

	public MessBillUI() {
		setTitle("Mess Bill Analyzer");
		setLayout(new BorderLayout());
		setSize(800, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel topPanel = new JPanel();
		txtName = new JTextField(15);
		btnAnalyze = new JButton("Analyze");
		topPanel.add(new JLabel("Student Name:"));
		topPanel.add(txtName);
		topPanel.add(btnAnalyze);

		chartPanel = new JPanel(new BorderLayout());
		add(topPanel, BorderLayout.NORTH);
		add(chartPanel, BorderLayout.CENTER);

		btnAnalyze.addActionListener(e -> showChart());
	}

	private void showChart() {
		String name = txtName.getText().trim();
		if (name.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter a student name.");
			return;
		}

		String data = MessClient.getBillData(name);
		if (data == null || data.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No data found!");
			return;
		}

		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		String[] records = data.split(",");
		for (String record : records) {
			if (record == null || record.isBlank()) continue;
			String[] parts = record.split(":");
			if (parts.length == 2) {
				try {
					double amt = Double.parseDouble(parts[1]);
					dataset.addValue(amt, "Amount", parts[0]);
				} catch (NumberFormatException ignored) {}
			}
		}

		JFreeChart chart = ChartFactory.createBarChart(
			"Monthly Mess Bill", "Month", "Amount", dataset
		);
		ChartPanel cPanel = new ChartPanel(chart);
		chartPanel.removeAll();
		chartPanel.add(cPanel, BorderLayout.CENTER);
		chartPanel.revalidate();
		chartPanel.repaint();
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new MessBillUI().setVisible(true));
	}
}

