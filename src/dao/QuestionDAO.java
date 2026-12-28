
package dao;

import java.sql.*;
import java.util.*;

import database.DBConnection;
import model.Question;

public class QuestionDAO {

    public ArrayList<Question> getAllQuestions() {

        ArrayList<Question> questions = new ArrayList<>();

        String sql = "SELECT * FROM QUESTIONS";

        try {
            Connection con = DBConnection.getConnection();

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {

                int id = rs.getInt("id");

                String questionText =
                    rs.getString("question_text");

                String optionA =
                    rs.getString("option_a");

                String optionB =
                    rs.getString("option_b");

                Question q = new Question(
                    id, questionText, optionA, optionB
                );

                questions.add(q);
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return questions;
    } // End of getAllQuestions()


    // NEW METHOD: Add question to database

    public void addQuestion(String questionText,
                            String optionA,
                            String optionB) {

        String sql = "INSERT INTO questions "
                   + "(question_text, option_a, option_b) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, questionText);
            ps.setString(2, optionA);
            ps.setString(3, optionB);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    } // End of addQuestion()
    

public void deleteQuestion(int id) throws SQLException {

    String sql = "DELETE FROM questions WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        ps.executeUpdate();
    }

} // End of QuestionDAO class


} // End of QuestionDAO class
