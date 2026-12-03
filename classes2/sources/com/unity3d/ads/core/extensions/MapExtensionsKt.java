package com.unity3d.ads.core.extensions;

import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MapExtensionsKt {
    public static final int sizeInKb(Map<String, String> map) {
        map.getClass();
        Iterator<T> it = map.entrySet().iterator();
        int length = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Charset charset = zs.b;
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            int length2 = bytes.length;
            byte[] bytes2 = str2.getBytes(charset);
            bytes2.getClass();
            length += length2 + bytes2.length;
        }
        return length / 1024;
    }
}
