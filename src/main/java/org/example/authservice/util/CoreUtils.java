package org.example.authservice.util;

import java.util.Collection;

public class CoreUtils {

    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean isEmpty(Object o) {
        return o == null || o.toString().trim().isEmpty();
    }

    public static boolean isEmpty(Collection<?> c) {
        return c == null || c.isEmpty();
    }

    public static boolean isPresent(Object o) {
        return o != null && !o.toString().trim().isEmpty();
    }
}
