package com.bongster.jobListing.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "jobPost")
public class JobPost {

    private String profile;
    private String desc;
    private int exp;
    private String[] techstack;

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }

    public String[] getTechstack() {
        return techstack;
    }

    public void setTechstack(String[] techstack) {
        this.techstack = techstack;
    }

    @Override
    public String toString() {
        return "JobPost{" +
                "profile='" + profile + "'" +
                ", desc='" + desc + "'" +
                ", exp=" + exp +
                ", techstack=" + java.util.Arrays.toString(techstack) +
                '}';
    }
}