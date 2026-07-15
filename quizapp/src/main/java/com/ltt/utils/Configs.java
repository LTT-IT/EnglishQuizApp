/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltt.utils;

import com.ltt.services.CategoryServices;
import com.ltt.services.LevelServices;
import com.ltt.services.questions.QuestionServices;
import com.ltt.services.questions.UpdateQuestionServices;

/**
 *
 * @author pc
 */
public class Configs {
    public static final CategoryServices cateService = new CategoryServices();
    public static final QuestionServices questionService = new QuestionServices();
    public static final LevelServices lvlService = new LevelServices();
    public static final UpdateQuestionServices uQuestionService = new UpdateQuestionServices();
}
