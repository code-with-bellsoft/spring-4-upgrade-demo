package dev.cyberjar.migrationdemo;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;

import java.net.URI;
import java.time.Duration;

@Component
public class ArchiveResponseHeaders {

    public static final String SOURCE_NODE_HEADER =
            "X-Archive-Source-Node";

    public MultiValueMap<String, String> forFragment(
            DataFragment fragment) {

        HttpHeaders headers = new HttpHeaders();

        headers.set(
                SOURCE_NODE_HEADER,
                fragment.getSourceNode()
        );

        headers.setETag(
                "\"fragment-" + fragment.getId() + "\""
        );

        headers.setCacheControl(
                CacheControl.maxAge(Duration.ofMinutes(5))
                        .cachePublic()
        );

        return headers;
    }

    public MultiValueMap<String, String> forCreatedFragment(
            DataFragment fragment,
            URI location) {

        HttpHeaders headers = new HttpHeaders();

        headers.set(
                SOURCE_NODE_HEADER,
                fragment.getSourceNode()
        );

        headers.setETag(
                "\"fragment-" + fragment.getId() + "\""
        );

        headers.setLocation(location);

        return headers;
    }

}
