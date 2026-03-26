package br.com.fiap.produtosms.utils;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;

public final class GitHubUserUtils {

    private GitHubUserUtils() {
    }

    public static String getUsername(OAuth2AuthenticationToken authentication) {
        if (authentication == null || authentication.getPrincipal() == null) {
            return "";
        }
        Object login = authentication.getPrincipal().getAttributes().get("login");
        return login == null ? "" : login.toString();
    }

    public static String getAvatar(OAuth2AuthenticationToken authentication) {
        if (authentication == null || authentication.getPrincipal() == null) {
            return "";
        }
        Object avatar = authentication.getPrincipal().getAttributes().get("avatar_url");
        return avatar == null ? "" : avatar.toString();
    }
}
