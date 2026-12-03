package com.amazon.device.iap.internal.util;

import defpackage.y81;
import java.util.Collection;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class d {
    public static boolean a(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static void a(String str, String str2) {
        if (a(str)) {
            y81.a(str2, " must not be null or empty");
        }
    }

    public static void a(Collection<? extends Object> collection, String str) {
        if (collection.isEmpty()) {
            y81.a(str, " must not be empty");
        }
    }

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        y81.a(str, " must not be null");
    }
}
