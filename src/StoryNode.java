public class StoryNode {

    private String storyText;
    private String option1Text;
    private String option2Text;

    private StoryNode option1;
    private StoryNode option2;

    private boolean ending;

    public StoryNode(String storyText) {
        this.storyText = storyText;
        this.ending = false;
    }

    public String getStoryText() {
        return storyText;
    }

    public String getOption1Text() {
        return option1Text;
    }

    public void setOption1Text(String option1Text) {
        this.option1Text = option1Text;
    }

    public String getOption2Text() {
        return option2Text;
    }

    public void setOption2Text(String option2Text) {
        this.option2Text = option2Text;
    }

    public StoryNode getOption1() {
        return option1;
    }

    public void setOption1(StoryNode option1) {
        this.option1 = option1;
    }

    public StoryNode getOption2() {
        return option2;
    }

    public void setOption2(StoryNode option2) {
        this.option2 = option2;
    }

    public boolean isEnding() {
        return ending;
    }

    public void setEnding(boolean ending) {
        this.ending = ending;
    }
}
