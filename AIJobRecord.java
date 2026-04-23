package CS215Project;

public class AIJobRecord {
	private double prodChange;
	private String adoptionLevel;
	private int autoRisk;
	private String jobRole;
	private String industry;
	
	public AIJobRecord(double prodChange, String adoptionLevel, int autoRisk, String jobRole, String industry) {
		this.prodChange = prodChange;
		this.adoptionLevel = adoptionLevel;
		this.autoRisk = autoRisk;
		this.jobRole = jobRole;
		this.industry = industry;
	}
	
	public int getAutoRisk() {
		return autoRisk;
	}
	
	public void printRecord() {
		System.out.println("Industry: " + industry);
		System.out.println("Job Role: " + jobRole);
		System.out.println("AI Adoption Level: " + adoptionLevel);
		System.out.println("Productivity Change with AI: " + prodChange + "%");
		System.out.println("AI Automation Risk: " + autoRisk);
		System.out.println();
	}
}
