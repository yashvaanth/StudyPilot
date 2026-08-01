import com.catalyst.Context;
import com.catalyst.basic.BasicIO;
import com.catalyst.basic.ZCFunction;

import com.zc.common.ZCProject;
import com.zc.component.object.ZCObject;
import com.zc.component.object.ZCRowObject;
import com.zc.component.object.ZCTable;

public class StudyPlan implements ZCFunction {

    @Override
    public void runner(Context context, BasicIO basicIO) throws Exception {

        try {

            // Initialize Catalyst
            ZCProject.initProject();

            // Get values from frontend
            String subject = (String) basicIO.getParameter("subject");
            String topic = (String) basicIO.getParameter("topic");
            String examDate = (String) basicIO.getParameter("examDate");
            String difficultyValue = (String) basicIO.getParameter("difficulty");
            String progressValue = (String) basicIO.getParameter("progress");
            String studyTimeValue = (String) basicIO.getParameter("studyTime");

            // Check required fields
            if (subject == null || subject.trim().isEmpty()) {
                basicIO.setStatus(400);
                basicIO.write("Subject is required");
                return;
            }

            if (topic == null || topic.trim().isEmpty()) {
                basicIO.setStatus(400);
                basicIO.write("Topic is required");
                return;
            }

            if (examDate == null || examDate.trim().isEmpty()) {
                basicIO.setStatus(400);
                basicIO.write("Exam date is required");
                return;
            }

            if (difficultyValue == null || difficultyValue.trim().isEmpty()) {
                basicIO.setStatus(400);
                basicIO.write("Difficulty is required");
                return;
            }

            if (progressValue == null || progressValue.trim().isEmpty()) {
                basicIO.setStatus(400);
                basicIO.write("Progress is required");
                return;
            }

            if (studyTimeValue == null || studyTimeValue.trim().isEmpty()) {
                basicIO.setStatus(400);
                basicIO.write("Study time is required");
                return;
            }

            // Convert numbers
            int difficulty = Integer.parseInt(difficultyValue);
            int progress = Integer.parseInt(progressValue);
            int studyTime = Integer.parseInt(studyTimeValue);

            // Get StudyTasks table
            ZCObject object = ZCObject.getInstance();

            ZCTable table = object.getTable("61157000000016050");

            // Create a new row
            ZCRowObject row = ZCRowObject.getInstance();

            row.set("Subject", subject);
            row.set("Topic", topic);
            row.set("ExamDate", examDate);
            row.set("Difficulty", difficulty);
            row.set("Progress", progress);
            row.set("StudyTime", studyTime);

            // Insert row into Data Store
            table.insertRow(row);

            // Success response
            basicIO.setStatus(200);
            basicIO.write("Study task saved successfully");

        } catch (NumberFormatException e) {

            basicIO.setStatus(400);
            basicIO.write("Difficulty, progress and study time must be numbers");

        } catch (Exception e) {

            e.printStackTrace();

            basicIO.setStatus(500);
            basicIO.write("Error saving study task: " + e.getMessage());
        }
    }
}