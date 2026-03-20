package de.sconto.stepDefinitions;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * TestRunner — точка запуска Cucumber-тестов через JUnit.
 * Сам класс пустой — вся настройка через @CucumberOptions.
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",  // где лежат .feature файлы со сценариями
        glue     = "de/sconto/stepDefinitions",    // где лежат Step Definitions (LoginSteps.java)
        plugin   = {"pretty",                      // красивый вывод шагов в консоль
                "json:build/cucumber-report/cucumber.json"},  // JSON отчёт
        publish  = false                           // отключает загрузку отчёта в интернет
)
public class TestRunner {
}