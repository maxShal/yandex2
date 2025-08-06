package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.Provider;

import static org.junit.jupiter.api.Assertions.*;

class UrlServiceTest {

    UrlService service;

    String url;
    @BeforeEach
    void setUp()
    {
        service = new UrlService();
        url = "https://github.com/maxShal?tab=repositories";
    }


    @Test
    void shorted() {
        String s =service.shorted(url);
        String ss = service.expend(s);
        System.out.println(s);
        assertEquals(ss, url);
        String urll = service.shorted("https://github.com/maxShal?");
        System.out.println(urll);
    }

}