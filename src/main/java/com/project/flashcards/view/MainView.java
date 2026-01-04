package com.project.flashcards.view;


import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;

@Route("")
public class MainView extends VerticalLayout {

    public MainView() {
    	
    	// pobranie nazwy uzytkownika ze spring security
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    	String username = authentication.getName();
    	
        // odstepy miedzy komponentami
        setSpacing(true);
        // margines layoutu
        setPadding(true);
    			
        //naglowek strony
        add(new H1("Witaj " + username + "!"));

        // przyciski
        Button sets = new Button("Moje zestawy");
        Button newSet = new Button("Utwórz nowy zestaw");

        // dodanie przyciskow do layoutu
        add(sets, newSet);

        // wyrownanie elementow do srodka
        setAlignItems(Alignment.CENTER);

    }
}
