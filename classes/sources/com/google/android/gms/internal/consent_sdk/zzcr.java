package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.util.Log;
import android.webkit.WebSettings;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzcr {
    public final Application b;
    public final zzco c;
    public final Executor d;
    public final boolean e;
    public final AtomicReference f = new AtomicReference(new ArrayDeque());
    public final AtomicReference g = new AtomicReference(new ArrayDeque());
    public final AtomicReference h = new AtomicReference(new ArrayDeque());
    public final AtomicReference i = new AtomicReference(new ArrayDeque());
    public final AtomicReference j = new AtomicReference(new ArrayDeque());
    public final AtomicReference k = new AtomicReference(new ArrayDeque());
    public final AtomicReference l = new AtomicReference(new ArrayDeque());
    public final AtomicReference a = new AtomicReference(null);

    public zzcr(zzad zzadVar, Application application, Executor executor, zzco zzcoVar, boolean z) {
        this.e = z;
        this.b = application;
        this.c = zzcoVar;
        this.d = executor;
    }

    public final void b(String str) {
        m((Queue) this.i.get(), 10, 11, str);
    }

    public final void c() {
        ((Queue) this.i.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void d(String str) {
        m((Queue) this.g.get(), 4, 5, str);
    }

    public final void e(String str) {
        m((Queue) this.h.get(), 6, 7, str);
    }

    public final void f() {
        ((Queue) this.h.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void g(String str) {
        m((Queue) this.f.get(), 8, 9, str);
    }

    public final void h() {
        ((Queue) this.f.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void i() {
        ((Queue) this.j.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void j() {
        m((Queue) this.j.get(), 3, 2, null);
    }

    public final void k(String str) {
        this.a.set(str);
    }

    public final void l() throws IOException {
        String str = (String) this.a.get();
        if (str == null) {
            Log.w("UserMessagingPlatform", "Metrics reporting URL is not set yet.");
            return;
        }
        AtomicReference atomicReference = this.k;
        int size = ((Queue) atomicReference.get()).size();
        for (int i = 0; i < size; i++) {
            zzif zzifVar = (zzif) ((Queue) atomicReference.get()).poll();
            if (zzifVar != null) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URI(str).toURL().openConnection();
                    httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(this.b));
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/protobuf");
                    zzifVar.b(httpURLConnection.getOutputStream());
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200 && responseCode != 204) {
                        Log.w("UserMessagingPlatform", "Fail to ping metrics reporting URL: Http error code - " + responseCode + ".\n" + (httpURLConnection.getErrorStream() != null ? new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next() : null));
                        ((Queue) atomicReference.get()).add(zzifVar);
                    }
                } catch (IOException e) {
                    Log.w("UserMessagingPlatform", "Fail to ping metrics reporting URL: ".concat(String.valueOf(e.getMessage())));
                    ((Queue) this.k.get()).add(zzifVar);
                } catch (URISyntaxException e2) {
                    Log.w("UserMessagingPlatform", "Metrics reporting URL " + str + " is not valid: " + e2.getMessage());
                }
            }
        }
    }

    public final void m(Queue queue, int i, int i2, String str) {
        Long l = (Long) queue.poll();
        if (l != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            if (str != null) {
                i = i2;
            }
            AtomicReference atomicReference = this.k;
            ((Queue) atomicReference.get()).add(this.c.a(i, str, jCurrentTimeMillis));
            if (this.e) {
                ((ArrayDeque) this.l.get()).addAll((Collection) atomicReference.get());
            }
            this.d.execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzcq
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    this.a.l();
                }
            });
        }
    }
}
