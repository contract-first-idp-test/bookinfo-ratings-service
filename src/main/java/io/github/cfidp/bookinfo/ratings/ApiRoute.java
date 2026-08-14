package io.github.cfidp.bookinfo.ratings;

import jakarta.enterprise.context.ApplicationScoped;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;

@ApplicationScoped
public class ApiRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        restConfiguration().bindingMode(RestBindingMode.json)
                .bindingPackageScan("io.github.cfidp.bookinfo.ratings");
        rest().openApi().specification("ratings-api.yaml").missingOperation("mock");
    }
}
