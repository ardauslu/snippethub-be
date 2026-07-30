package com.snippethub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.modulith.Modulithic;

/**
 * Kod Snippet / Cheat Sheet Paylasim Platformu
 *
 * Spring Modulith ile modullenmis bir monolit:
 *  - user        : kullanici hesabi, kimlik dogrulama
 *  - snippet     : kod parcaciklari / cheat sheet CRUD
 *  - tag         : etiketleme
 *  - engagement  : begeni, yorum, favori
 *  - search      : Elasticsearch tabanli arama (snippet event'lerini dinler)
 *  - shared      : modul disina acik ortak tipler (SharedKernel)
 */
@Modulithic(sharedModules = "shared")
@SpringBootApplication
public class SnippetHubApplication {
    public static void main(String[] args) {
        SpringApplication.run(SnippetHubApplication.class, args);
    }
}
