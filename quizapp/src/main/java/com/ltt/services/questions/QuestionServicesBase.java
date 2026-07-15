/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltt.services.questions;

import com.ltt.pojo.Question;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author pc
 */
public abstract class QuestionServicesBase {
    public abstract List<Question> getQuestions() throws SQLException;
}
