
package dao;

import java.sql.*;
import java.util.ArrayList;

import model.Answer;
import database.DBConnection;

public class AnswerDAO {

    // Save an answer
    public void saveAnswer(int questionId,
                           String selectedOption)
                           throws SQLException {

        String sql = "INSERT INTO answers "
                   + "(question_id, selected_option) "
                   + "VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, questionId);
            ps.setString(2, selectedOption);

            ps.executeUpdate();
        }
    }

    // Retrieve answer history
    public ArrayList<Answer> getAllAnswers() {

        ArrayList<Answer> answers = new ArrayList<>();

        String sql = "SELECT a.id, q.question_text, "
                   + "CASE "
                   + "WHEN a.selected_option = 'A' THEN q.option_a "
                   + "WHEN a.selected_option = 'B' THEN q.option_b "
                   + "END AS selected_option, "
                   + "a.answered_at "
                   + "FROM answers a "
                   + "JOIN questions q "
                   + "ON a.question_id = q.id "
                   + "ORDER BY a.answered_at DESC";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Answer answer = new Answer(
                    rs.getInt("id"),
                    rs.getString("question_text"),
                    rs.getString("selected_option"),
                    rs.getString("answered_at")
                );

                answers.add(answer);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return answers;
    }
}
