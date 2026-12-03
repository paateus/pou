package com.vungle.ads.internal.persistence;

import com.vungle.ads.internal.executor.j;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.n;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class FilePreferences {
    public static final a d = new a();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public final Executor a;
    public final File b;
    public final ConcurrentHashMap c;

    public FilePreferences(j jVar, PathProvider pathProvider, String str) throws Throwable {
        this.a = jVar;
        File file = new File(pathProvider.a(), str);
        this.b = file;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.c = concurrentHashMap;
        Object objC = n.c(file);
        if (objC instanceof HashMap) {
            concurrentHashMap.putAll((HashMap) objC);
        }
    }

    public final int a(String str, int i) {
        str.getClass();
        Object obj = this.c.get(str);
        return obj instanceof Integer ? ((Number) obj).intValue() : i;
    }

    public final void b() {
        final HashMap map = new HashMap(this.c);
        final File file = this.b;
        this.a.execute(new Runnable() { // from class: cg0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                FilePreferences.a(file, map);
            }
        });
    }

    public final String c() {
        Object obj = this.c.get("previous_tcf_token");
        return obj instanceof String ? (String) obj : "";
    }

    public final String getString(String str) {
        str.getClass();
        Object obj = this.c.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final FilePreferences b(String str, int i) {
        str.getClass();
        this.c.put(str, Integer.valueOf(i));
        return this;
    }

    public static final void a(File file, Serializable serializable) throws Throwable {
        file.getClass();
        serializable.getClass();
        n.a(file, serializable);
    }

    public final FilePreferences b(String str, long j) {
        str.getClass();
        this.c.put(str, Long.valueOf(j));
        return this;
    }

    public final FilePreferences a(boolean z, String str) {
        str.getClass();
        this.c.put(str, Boolean.valueOf(z));
        return this;
    }

    public final Boolean a(String str) {
        str.getClass();
        Object obj = this.c.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public final FilePreferences a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.c.put(str, str2);
        return this;
    }

    public final long a(String str, long j) {
        str.getClass();
        Object obj = this.c.get(str);
        return obj instanceof Long ? ((Number) obj).longValue() : j;
    }

    public /* synthetic */ FilePreferences(j jVar, PathProvider pathProvider, String str, int i) {
        this(jVar, pathProvider, str);
    }
}
