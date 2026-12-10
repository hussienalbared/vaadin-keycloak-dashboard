package com.example.dashboard.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.security.AuthenticationContext;
import jakarta.annotation.security.PermitAll;

@Route("")
@PageTitle("Dashboard")
@PermitAll
public class DashboardView extends VerticalLayout {

    public DashboardView(AuthenticationContext authenticationContext) {
        addClassName("dashboard-shell");
        setSizeFull();
        setPadding(false);
        setSpacing(false);

        H2 brand = new H2("Northstar");
        brand.addClassName("brand");
        Paragraph secureLabel = new Paragraph("SECURE WORKSPACE");
        secureLabel.addClassName("secure-label");
        Button signOut = new Button("Sign out", click -> authenticationContext.logout());
        signOut.addClassName("sign-out");

        HorizontalLayout header = new HorizontalLayout(brand, secureLabel, signOut);
        header.addClassName("dashboard-header");
        header.setWidthFull();
        header.setAlignItems(Alignment.CENTER);
        header.expand(secureLabel);

        String displayName = authenticationContext.getPrincipalName()
                .filter(name -> !name.isBlank())
                .orElse("Keycloak user");
        H1 greeting = new H1("Welcome back, " + displayName);
        greeting.addClassName("greeting");
        Paragraph introduction = new Paragraph(
                "Your secure workspace is ready. This starter is connected to Keycloak using OpenID Connect.");
        introduction.addClassName("introduction");

        Div metrics = new Div(
                metric("Identity provider", "Keycloak", "OpenID Connect"),
                metric("Session", "Authenticated", "Your account is protected"),
                metric("Workspace", "Ready", "Start building your app"));
        metrics.addClassName("metrics-grid");

        Div welcomeCard = new Div();
        welcomeCard.addClassName("welcome-card");
        welcomeCard.add(new H2("You’re all set"));
        welcomeCard.add(new Paragraph(
                "This dashboard is a clean starting point. Add your app’s own routes, data, and workflows here."));

        VerticalLayout content = new VerticalLayout(greeting, introduction, metrics, welcomeCard);
        content.addClassName("dashboard-content");
        content.setWidthFull();

        add(header, content);
    }

    private Div metric(String label, String value, String detail) {
        Div card = new Div();
        card.addClassName("metric-card");
        Paragraph caption = new Paragraph(label);
        caption.addClassName("metric-label");
        H2 number = new H2(value);
        number.addClassName("metric-value");
        Paragraph supportingText = new Paragraph(detail);
        supportingText.addClassName("metric-detail");
        card.add(caption, number, supportingText);
        return card;
    }
}
