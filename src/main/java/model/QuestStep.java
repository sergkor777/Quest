package model;

import java.util.Objects;

public class QuestStep {
    private String id;
    private String text;
    private String option1;
    private String option2;
    private String nextStepId1String;
    private String nextStepId2String;

    public QuestStep() {
    }

    public QuestStep(String id, String text) {
        this.id = id;
        this.text = text;
    }

    public QuestStep(String id, String text, String option1, String option2, String nextStepId1String, String nextStepId2String) {
        this.id = id;
        this.text = text;
        this.option1 = option1;
        this.option2 = option2;
        this.nextStepId1String = nextStepId1String;
        this.nextStepId2String = nextStepId2String;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getOption1() {
        return option1;
    }

    public void setOption1(String option1) {
        this.option1 = option1;
    }

    public String getOption2() {
        return option2;
    }

    public void setOption2(String option2) {
        this.option2 = option2;
    }

    public String getNextStepId1String() {
        return nextStepId1String;
    }

    public void setNextStepId1String(String nextStepId1String) {
        this.nextStepId1String = nextStepId1String;
    }

    public String getNextStepId2String() {
        return nextStepId2String;
    }

    public void setNextStepId2String(String nextStepId2String) {
        this.nextStepId2String = nextStepId2String;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        QuestStep questStep = (QuestStep) o;
        return Objects.equals(id, questStep.id) && Objects.equals(text, questStep.text) && Objects.equals(option1, questStep.option1) && Objects.equals(option2, questStep.option2) && Objects.equals(nextStepId1String, questStep.nextStepId1String) && Objects.equals(nextStepId2String, questStep.nextStepId2String);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, text, option1, option2, nextStepId1String, nextStepId2String);
    }

    @Override
    public String toString() {
        return "QuestStep{" +
                "id='" + id + '\'' +
                ", text='" + text + '\'' +
                ", option1='" + option1 + '\'' +
                ", option2='" + option2 + '\'' +
                ", nextStepId1String='" + nextStepId1String + '\'' +
                ", nextStepId2String='" + nextStepId2String + '\'' +
                '}';
    }
}
