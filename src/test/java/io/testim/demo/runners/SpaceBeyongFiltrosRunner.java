package io.testim.demo.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/space_beyong_filtros.feature",
        glue = "io.testim.demo.stepsdefinitions",
        tags = "",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class SpaceBeyongFiltrosRunner {
}
