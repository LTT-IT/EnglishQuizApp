/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltt.utils.themes;

import com.ltt.quizapp.App;

/**
 *
 * @author pc
 */
public class LightFactory extends ThemeAbstractFactory {

    @Override
    public String getStyleSheet() {
        return App.class.getResource("light.css").toExternalForm();
    }
}
