package org.wahid.observer;

public class JobOpen implements Subscribable{
    private String jobNam;


    public String getJobNam() {
        return jobNam;
    }

    public JobOpen(String jobNam) {
        this.jobNam = jobNam;
    }

    @Override
    public String toString() {
        return "JobOpen{" +
                "jobNam='" + jobNam + '\'' +
                '}';
    }

    @Override
    public String getNotificationMessage() {
        return "This Job is now opening: " + this;
    }
}
