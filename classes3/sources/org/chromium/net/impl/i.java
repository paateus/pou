package org.chromium.net.impl;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import defpackage.a33;
import defpackage.b33;
import defpackage.j30;
import defpackage.kn;
import defpackage.mp;
import defpackage.on;
import defpackage.qu1;
import defpackage.t72;
import defpackage.x13;
import defpackage.z23;
import defpackage.zj1;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.time.Duration;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.InlineExecutionProhibitedException;
import org.chromium.net.NetworkException;
import org.chromium.net.ThreadStatsUid;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.impl.b;
import org.chromium.net.impl.i;
import org.chromium.net.impl.j;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class i extends ExperimentalUrlRequest {
    public static final String z = "i";
    public final b a;
    public final Executor b;
    public final String c;
    public final boolean h;
    public final String i;
    public final z23 j;
    public final Executor k;
    public String m;
    public ReadableByteChannel n;
    public x13 o;
    public String p;
    public HttpURLConnection q;
    public c r;
    public final f s;
    public final int t;
    public final org.chromium.net.impl.b u;
    public final long v;
    public int w;
    public int x;
    public boolean y;
    public final Map d = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    public final List e = new ArrayList();
    public final AtomicInteger f = new AtomicInteger(0);
    public final AtomicBoolean g = new AtomicBoolean(false);
    public volatile int l = -1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.m = iVar.p;
            i.this.p = null;
            i.this.f0();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class b {
        public final a33 a;
        public final Executor b;
        public final Executor c;

        public b(UrlRequest.Callback callback, Executor executor) {
            this.a = new a33(callback);
            if (i.this.h) {
                this.b = executor;
                this.c = null;
            } else {
                this.b = new j.b(executor);
                this.c = executor;
            }
        }

        public static /* synthetic */ void b(String str, Runnable runnable) {
            b72 b72VarA = b72.a("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnUserExecutor " + str + " running callback");
            try {
                runnable.run();
                if (b72VarA != null) {
                    b72VarA.close();
                }
            } catch (Throwable th) {
                if (b72VarA != null) {
                    try {
                        b72VarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public static /* synthetic */ void h(String str, Runnable runnable) {
            b72 b72VarA = b72.a("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnFallbackExecutor  " + str + " running callback");
            try {
                runnable.run();
                if (b72VarA != null) {
                    b72VarA.close();
                }
            } catch (Throwable th) {
                if (b72VarA != null) {
                    try {
                        b72VarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public void A() {
            l(new j.a() { // from class: p11
                @Override // org.chromium.net.impl.j.a
                public final void run() {
                    this.a.t();
                }
            }, "onResponseStarted");
        }

        public void B(final UrlResponseInfo urlResponseInfo) {
            n(new Runnable() { // from class: k11
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.u(urlResponseInfo);
                }
            }, "onSucceeded");
        }

        public void C(final b33 b33Var, final int i) {
            n(new Runnable() { // from class: i11
                @Override // java.lang.Runnable
                public final void run() {
                    b33Var.onStatus(i);
                }
            }, "sendStatus");
        }

        public final b.d k() {
            Map allHeaders;
            String negotiatedProtocol;
            boolean zWasCached;
            int i;
            long jZ;
            long j;
            long jA0;
            b.d.EnumC0013b enumC0013b;
            if (i.this.o != null) {
                allHeaders = i.this.o.getAllHeaders();
                negotiatedProtocol = i.this.o.getNegotiatedProtocol();
                int httpStatusCode = i.this.o.getHttpStatusCode();
                zWasCached = i.this.o.wasCached();
                i = httpStatusCode;
            } else {
                allHeaders = Collections.EMPTY_MAP;
                negotiatedProtocol = "";
                zWasCached = false;
                i = 0;
            }
            String str = negotiatedProtocol;
            long jX0 = -1;
            long j2 = 0;
            if (zWasCached) {
                jZ = 0;
                j = 0;
            } else {
                jZ = i.Z(i.this.d);
                j = 0;
                j2 = -1;
            }
            if (zWasCached) {
                jX0 = j;
                jA0 = jX0;
            } else {
                jA0 = i.a0(allHeaders);
                if (allHeaders.containsKey("Content-Length")) {
                    jX0 = i.x0((String) ((List) allHeaders.get("Content-Length")).get(0));
                }
            }
            Duration durationOfSeconds = Duration.ofSeconds(j);
            Duration durationOfSeconds2 = Duration.ofSeconds(j);
            int i2 = i.this.f.get();
            if (i2 == 6) {
                enumC0013b = b.d.EnumC0013b.ERROR;
            } else if (i2 == 7) {
                enumC0013b = b.d.EnumC0013b.SUCCEEDED;
            } else {
                if (i2 != 8) {
                    pz3.a("Internal Cronet error: attempted to report metrics but current state (", i2, ") is not a done state!");
                    return null;
                }
                enumC0013b = b.d.EnumC0013b.CANCELLED;
            }
            return new b.d(jZ, j2, jA0, jX0, i, durationOfSeconds, durationOfSeconds2, str, false, false, enumC0013b, i.this.x, i.this.w, i.this.r != null ? i.this.r.l() : 0, false, i.this.y, Process.myUid(), 0, 0, 0, b.d.a.UNKNOWN, false, ImplVersion.getCronetVersion(), b.c.CRONET_SOURCE_FALLBACK, -1L, -1L, -1L, -1L);
        }

        public void l(j.a aVar, String str) {
            try {
                n(i.this.D0(aVar), str);
            } catch (RejectedExecutionException e) {
                i.this.V(new j30("Exception posting task to executor", e));
            }
        }

        public void m(final Runnable runnable, final String str) {
            b72 b72VarA = b72.a("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnFallbackExecutor " + str);
            try {
                this.c.execute(new Runnable() { // from class: o11
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.b.h(str, runnable);
                    }
                });
                if (b72VarA != null) {
                    b72VarA.close();
                }
            } catch (Throwable th) {
                if (b72VarA != null) {
                    try {
                        b72VarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public void n(final Runnable runnable, final String str) {
            b72 b72VarA = b72.a("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnUserExecutor " + str);
            try {
                this.b.execute(new Runnable() { // from class: n11
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.b.b(str, runnable);
                    }
                });
                if (b72VarA != null) {
                    b72VarA.close();
                }
            } catch (Throwable th) {
                if (b72VarA != null) {
                    try {
                        b72VarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public final /* synthetic */ void o() {
            try {
                i.this.u.d(i.this.t, k());
            } catch (RuntimeException e) {
                Log.i(i.z, "Error while trying to log CronetTrafficInfo: ", e);
            }
        }

        public final /* synthetic */ void p(UrlResponseInfo urlResponseInfo) {
            try {
                this.a.onCanceled(i.this, urlResponseInfo);
            } catch (Exception e) {
                i.this.w0("onCanceled", e);
            }
            v();
            i.this.s.d();
        }

        public final /* synthetic */ void q(UrlResponseInfo urlResponseInfo, CronetException cronetException) {
            try {
                this.a.onFailed(i.this, urlResponseInfo, cronetException);
            } catch (Exception e) {
                i.this.w0("onFailed", e);
            }
            v();
            i.this.s.d();
        }

        public final /* synthetic */ void r(UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            if (i.this.f.compareAndSet(5, 4)) {
                this.a.onReadCompleted(i.this, urlResponseInfo, byteBuffer);
            }
        }

        public final /* synthetic */ void s(UrlResponseInfo urlResponseInfo, String str) {
            this.a.onRedirectReceived(i.this, urlResponseInfo, str);
        }

        public final /* synthetic */ void t() {
            if (i.this.f.compareAndSet(1, 4)) {
                a33 a33Var = this.a;
                i iVar = i.this;
                a33Var.onResponseStarted(iVar, iVar.o);
            }
        }

        public final /* synthetic */ void u(UrlResponseInfo urlResponseInfo) {
            try {
                this.a.onSucceeded(i.this, urlResponseInfo);
            } catch (Exception e) {
                i.this.w0("onSucceded", e);
            }
            v();
            i.this.s.d();
        }

        public final void v() {
            if (Build.VERSION.SDK_INT < 26) {
                return;
            }
            i.this.b0(new Runnable() { // from class: q11
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.o();
                }
            }, "maybeReportMetrics");
        }

        public void w(final UrlResponseInfo urlResponseInfo) {
            i.this.T();
            n(new Runnable() { // from class: j11
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.p(urlResponseInfo);
                }
            }, "onCanceled");
        }

        public void x(final UrlResponseInfo urlResponseInfo, final CronetException cronetException) {
            i.this.T();
            Runnable runnable = new Runnable() { // from class: l11
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q(urlResponseInfo, cronetException);
                }
            };
            try {
                n(runnable, "onFailed");
            } catch (InlineExecutionProhibitedException unused) {
                if (this.c != null) {
                    m(runnable, "onFailed");
                }
            }
        }

        public void y(final UrlResponseInfo urlResponseInfo, final ByteBuffer byteBuffer) {
            l(new j.a() { // from class: m11
                @Override // org.chromium.net.impl.j.a
                public final void run() {
                    this.a.r(urlResponseInfo, byteBuffer);
                }
            }, "onReadCompleted");
        }

        public void z(final UrlResponseInfo urlResponseInfo, final String str) {
            l(new j.a() { // from class: r11
                @Override // org.chromium.net.impl.j.a
                public final void run() {
                    this.a.s(urlResponseInfo, str);
                }
            }, "onRedirectReceived");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class c extends h {
        public final HttpURLConnection i;
        public final AtomicBoolean j;
        public WritableByteChannel k;
        public OutputStream l;

        public c(Executor executor, Executor executor2, HttpURLConnection httpURLConnection, z23 z23Var) {
            super(executor, executor2, z23Var);
            this.j = new AtomicBoolean(false);
            this.i = httpURLConnection;
        }

        public void A() throws IOException {
            if (this.k == null || !this.j.compareAndSet(false, true)) {
                return;
            }
            this.k.close();
        }

        @Override // org.chromium.net.impl.h
        public void j() throws IOException {
            A();
            i.this.e0();
        }

        @Override // org.chromium.net.impl.h
        public Runnable k(j.a aVar) {
            return i.this.Y(aVar);
        }

        @Override // org.chromium.net.impl.h
        public Runnable m(j.a aVar) {
            return i.this.C0(aVar);
        }

        @Override // org.chromium.net.impl.h
        public void n() throws IOException {
            if (this.k == null) {
                i.this.l = 10;
                this.i.setDoOutput(true);
                this.i.connect();
                i.this.l = 12;
                OutputStream outputStream = this.i.getOutputStream();
                this.l = outputStream;
                this.k = Channels.newChannel(outputStream);
            }
        }

        @Override // org.chromium.net.impl.h
        public void o(long j) {
            HttpURLConnection httpURLConnection = this.i;
            if (j > 0) {
                httpURLConnection.setFixedLengthStreamingMode(j);
            } else {
                httpURLConnection.setChunkedStreamingMode(8192);
            }
        }

        @Override // org.chromium.net.impl.h
        public int v(ByteBuffer byteBuffer) throws IOException {
            int iWrite = 0;
            while (byteBuffer.hasRemaining()) {
                iWrite += this.k.write(byteBuffer);
            }
            this.l.flush();
            return iWrite;
        }

        @Override // org.chromium.net.impl.h
        public void w(Throwable th) {
            i.this.W(th);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d implements Executor {
        public final Executor a;
        public final Runnable b = new Runnable() { // from class: s11
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        };
        public final ArrayDeque c = new ArrayDeque();
        public boolean d;

        public d(Executor executor) {
            this.a = executor;
        }

        public final void b() {
            synchronized (this.c) {
                try {
                    if (this.d) {
                        return;
                    }
                    Runnable runnable = (Runnable) this.c.pollFirst();
                    this.d = runnable != null;
                    while (runnable != null) {
                        try {
                            runnable.run();
                            synchronized (this.c) {
                                runnable = (Runnable) this.c.pollFirst();
                                this.d = runnable != null;
                            }
                        } catch (Throwable th) {
                            synchronized (this.c) {
                                this.d = false;
                                try {
                                    this.a.execute(this.b);
                                } catch (RejectedExecutionException unused) {
                                }
                                throw th;
                            }
                        }
                    }
                } finally {
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            synchronized (this.c) {
                this.c.addLast(runnable);
                try {
                    this.a.execute(this.b);
                } catch (RejectedExecutionException unused) {
                    this.c.removeLast();
                }
            }
        }
    }

    public i(f fVar, UrlRequest.Callback callback, final Executor executor, Executor executor2, String str, String str2, boolean z2, boolean z3, int i, final boolean z4, final int i2, long j, String str3, ArrayList arrayList, UploadDataProvider uploadDataProvider, Executor executor3) {
        b72 b72VarA = b72.a("Cronet JavaUrlRequest#JavaUrlRequest");
        try {
            Objects.requireNonNull(str, "URL is required");
            Objects.requireNonNull(callback, "Listener is required");
            Objects.requireNonNull(executor, "Executor is required");
            Objects.requireNonNull(executor2, "userExecutor is required");
            this.h = z2;
            this.a = new b(callback, executor2);
            final int threadStatsTag = z3 ? i : TrafficStats.getThreadStatsTag();
            this.b = new d(new Executor() { // from class: c11
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    executor.execute(new Runnable() { // from class: h11
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                            i.c(i, z, i, runnable);
                        }
                    });
                }
            });
            this.s = fVar;
            this.t = fVar.f();
            this.u = fVar.g();
            this.m = str;
            this.c = str2;
            this.v = j;
            this.i = R(str3);
            z0(arrayList);
            this.j = S(uploadDataProvider);
            this.k = (executor3 == null || z2) ? executor3 : new j.b(executor3);
            if (b72VarA != null) {
                b72VarA.close();
            }
        } catch (Throwable th) {
            if (b72VarA == null) {
                throw th;
            }
            try {
                b72VarA.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static String R(String str) {
        Objects.requireNonNull(str, "Method is required.");
        if ("OPTIONS".equalsIgnoreCase(str) || "GET".equalsIgnoreCase(str) || "HEAD".equalsIgnoreCase(str) || "POST".equalsIgnoreCase(str) || "PUT".equalsIgnoreCase(str) || "DELETE".equalsIgnoreCase(str) || "TRACE".equalsIgnoreCase(str) || "PATCH".equalsIgnoreCase(str)) {
            return str;
        }
        kn.a("Invalid http method ".concat(str));
        return null;
    }

    public static long Z(Map map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (((String) entry.getKey()) != null) {
                length += r3.length();
            }
            if (((String) entry.getValue()) != null) {
                length += r2.length();
            }
        }
        return length;
    }

    public static long a0(Map map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (((String) entry.getKey()) != null) {
                length += r3.length();
            }
            if (entry.getValue() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (((String) it.next()) != null) {
                        length += r3.length();
                    }
                }
            }
        }
        return length;
    }

    public static /* synthetic */ void c(int i, boolean z2, int i2, Runnable runnable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int threadStatsTag = TrafficStats.getThreadStatsTag();
        TrafficStats.setThreadStatsTag(i);
        if (z2) {
            ThreadStatsUid.set(i2);
        }
        try {
            runnable.run();
        } finally {
            if (z2) {
                ThreadStatsUid.clear();
            }
            TrafficStats.setThreadStatsTag(threadStatsTag);
        }
    }

    public static /* synthetic */ void e(String str, Runnable runnable) {
        b72 b72VarA = b72.a("Cronet JavaUrlRequest#executeOnExecutor " + str + " running callback");
        try {
            runnable.run();
            if (b72VarA != null) {
                b72VarA.close();
            }
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static boolean i0(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ',' && cCharAt != '/' && cCharAt != '{' && cCharAt != '}') {
                switch (cCharAt) {
                    case '\'':
                    case '(':
                    case ')':
                        break;
                    default:
                        switch (cCharAt) {
                            case ':':
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                            case '?':
                            case '@':
                                break;
                            default:
                                switch (cCharAt) {
                                    case '[':
                                    case '\\':
                                    case ']':
                                        break;
                                    default:
                                        if (Character.isISOControl(cCharAt) || Character.isWhitespace(cCharAt)) {
                                            break;
                                        }
                                        break;
                                }
                        }
                }
            }
            return false;
        }
        return true;
    }

    public static long x0(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public final boolean A0(int i) {
        int i2;
        do {
            i2 = this.f.get();
            if (i2 == 0) {
                t72.a("Can't enter error state before start");
                return false;
            }
            if (i2 == 6 || i2 == 7 || i2 == 8) {
                return false;
            }
        } while (!this.f.compareAndSet(i2, i));
        return true;
    }

    public final void B0(int i, int i2, Runnable runnable) {
        if (!this.f.compareAndSet(i, i2)) {
            int i3 = this.f.get();
            if (i3 == 8 || i3 == 6) {
                return;
            }
            h53.a("Invalid state transition - expected ", j.a(i), " but was ", j.a(i3));
            return;
        }
        b72 b72VarA = b72.a("Cronet JavaUrlRequest#transitionStates " + j.a(i) + " -> " + j.a(i2));
        try {
            runnable.run();
            if (b72VarA != null) {
                b72VarA.close();
            }
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final Runnable C0(final j.a aVar) {
        return new Runnable() { // from class: s01
            @Override // java.lang.Runnable
            public final void run() {
                this.a.u0(aVar);
            }
        };
    }

    public final Runnable D0(final j.a aVar) {
        return new Runnable() { // from class: x01
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v0(aVar);
            }
        };
    }

    public final z23 S(UploadDataProvider uploadDataProvider) {
        if (uploadDataProvider == null) {
            return null;
        }
        if (this.d.containsKey("Content-Type")) {
            return new z23(uploadDataProvider);
        }
        kn.a("Requests with upload data must have a Content-Type.");
        return null;
    }

    public final void T() {
        b0(new Runnable() { // from class: u01
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.a.j0();
            }
        }, "closeResponseChannel");
    }

    public final void U(Throwable th) {
        V(new j30("System error", th));
    }

    public final void V(CronetException cronetException) {
        if (A0(6)) {
            d0();
            c0();
            this.a.x(this.o, cronetException);
        }
    }

    public final void W(Throwable th) {
        V(new mp("Exception received from UploadDataProvider", th));
    }

    public final void X(Throwable th) {
        b0(new Runnable() { // from class: y01
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k0();
            }
        }, "enterUserErrorState");
        V(new mp("Exception received from UrlRequest.Callback", th));
    }

    public final Runnable Y(final j.a aVar) {
        return new Runnable() { // from class: g11
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l0(aVar);
            }
        };
    }

    public final void b0(final Runnable runnable, final String str) {
        b72 b72VarA = b72.a("Cronet JavaUrlRequest#executeOnExecutor " + str);
        try {
            this.b.execute(new Runnable() { // from class: f11
                @Override // java.lang.Runnable
                public final void run() {
                    i.e(str, runnable);
                }
            });
            if (b72VarA != null) {
                b72VarA.close();
            }
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void c0() {
        if (this.j == null || !this.g.compareAndSet(false, true)) {
            return;
        }
        try {
            Executor executor = this.k;
            final z23 z23Var = this.j;
            Objects.requireNonNull(z23Var);
            executor.execute(C0(new j.a() { // from class: a11
                @Override // org.chromium.net.impl.j.a
                public final void run() {
                    z23Var.close();
                }
            }));
        } catch (RejectedExecutionException e) {
            Log.e(z, "Exception when closing uploadDataProvider", e);
        }
    }

    @Override // org.chromium.net.UrlRequest
    public void cancel() {
        int andSet = this.f.getAndSet(8);
        if (andSet == 1 || andSet == 2 || andSet == 3 || andSet == 4 || andSet == 5) {
            d0();
            c0();
            this.a.w(this.o);
        }
    }

    public final void d0() {
        b0(new Runnable() { // from class: b11
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m0();
            }
        }, "fireDisconnect");
    }

    public final void e0() {
        this.l = 13;
        b0(Y(new j.a() { // from class: t01
            @Override // org.chromium.net.impl.j.a
            public final void run() throws IOException {
                this.a.n0();
            }
        }), "fireGetHeaders");
    }

    public final void f0() {
        b0(Y(new j.a() { // from class: e11
            @Override // org.chromium.net.impl.j.a
            public final void run() throws IOException {
                this.a.o0();
            }
        }), "fireOpenConnection");
    }

    @Override // org.chromium.net.UrlRequest
    public void followRedirect() {
        B0(3, 1, new a());
    }

    public final void g0(final String str, final UrlResponseInfo urlResponseInfo) {
        B0(1, 2, new Runnable() { // from class: v01
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q0(str, urlResponseInfo);
            }
        });
    }

    @Override // org.chromium.net.UrlRequest
    public void getStatus(UrlRequest.StatusListener statusListener) {
        int i = this.f.get();
        int i2 = this.l;
        switch (i) {
            case 0:
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                i2 = -1;
                break;
            case 1:
                break;
            case 2:
            case 3:
            case 4:
                i2 = 0;
                break;
            case 5:
                i2 = 14;
                break;
            default:
                nb4.a("Switch is exhaustive: ", i);
                return;
        }
        this.a.C(new b33(statusListener), i2);
    }

    public final Network h0(long j) {
        for (Network network : ((ConnectivityManager) this.s.e().getSystemService("connectivity")).getAllNetworks()) {
            if (network.getNetworkHandle() == j) {
                return network;
            }
        }
        return null;
    }

    @Override // org.chromium.net.UrlRequest
    public boolean isDone() {
        int i = this.f.get();
        return i == 7 || i == 6 || i == 8;
    }

    public final /* synthetic */ void j0() throws IOException {
        ReadableByteChannel readableByteChannel = this.n;
        if (readableByteChannel != null) {
            try {
                readableByteChannel.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.n = null;
        }
    }

    public final /* synthetic */ void k0() {
        this.x++;
    }

    public final /* synthetic */ void l0(j.a aVar) {
        try {
            aVar.run();
        } catch (Throwable th) {
            U(th);
        }
    }

    public final /* synthetic */ void m0() {
        c cVar = this.r;
        if (cVar != null) {
            try {
                cVar.A();
            } catch (IOException e) {
                Log.e(z, "Exception when closing OutputChannel", e);
            }
        }
        HttpURLConnection httpURLConnection = this.q;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.q = null;
        }
    }

    public final /* synthetic */ void n0() throws IOException {
        List list;
        if (this.q == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String headerField = "http/1.1";
        int i = 0;
        while (true) {
            String headerFieldKey = this.q.getHeaderFieldKey(i);
            if (headerFieldKey == null) {
                break;
            }
            if ("X-Android-Selected-Transport".equalsIgnoreCase(headerFieldKey)) {
                headerField = this.q.getHeaderField(i);
            }
            if (!headerFieldKey.startsWith("X-Android")) {
                arrayList.add(new AbstractMap.SimpleEntry(headerFieldKey, this.q.getHeaderField(i)));
            }
            i++;
        }
        int responseCode = this.q.getResponseCode();
        x13 x13Var = new x13(new ArrayList(this.e), responseCode, this.q.getResponseMessage(), Collections.unmodifiableList(arrayList), false, headerField, "", 0L);
        if (responseCode >= 300 && responseCode < 400 && (list = (List) x13Var.getAllHeaders().get("location")) != null) {
            g0((String) list.get(0), x13Var);
            return;
        }
        this.o = x13Var;
        c0();
        HttpURLConnection httpURLConnection = this.q;
        if (responseCode < 400) {
            this.n = fz0.a(httpURLConnection.getInputStream());
            this.a.A();
        } else {
            InputStream errorStream = httpURLConnection.getErrorStream();
            this.n = errorStream == null ? null : fz0.a(errorStream);
            this.a.A();
        }
    }

    public final /* synthetic */ void o0() throws IOException {
        if (this.f.get() == 8) {
            return;
        }
        URL url = new URL(this.m);
        HttpURLConnection httpURLConnection = this.q;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.q = null;
        }
        long j = this.v;
        if (j == -1) {
            this.q = (HttpURLConnection) url.openConnection();
        } else {
            Network networkH0 = h0(j);
            if (networkH0 == null) {
                throw new zj1("Network bound to request not found", 9, -4);
            }
            this.q = (HttpURLConnection) networkH0.openConnection(url);
        }
        this.q.setInstanceFollowRedirects(false);
        if (!this.d.containsKey("User-Agent")) {
            this.d.put("User-Agent", this.c);
        }
        for (Map.Entry entry : this.d.entrySet()) {
            this.q.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        this.q.setRequestMethod(this.i);
        z23 z23Var = this.j;
        if (z23Var != null) {
            c cVar = new c(this.k, this.b, this.q, z23Var);
            this.r = cVar;
            cVar.y(this.e.size() == 1);
        } else {
            this.l = 10;
            this.q.connect();
            e0();
        }
    }

    public final /* synthetic */ void p0(UrlResponseInfo urlResponseInfo) {
        this.a.z(urlResponseInfo, this.p);
    }

    public final /* synthetic */ void q0(String str, final UrlResponseInfo urlResponseInfo) {
        String string = URI.create(this.m).resolve(str).toString();
        this.p = string;
        this.e.add(string);
        B0(2, 3, new Runnable() { // from class: w01
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p0(urlResponseInfo);
            }
        });
    }

    public final /* synthetic */ void r0(ByteBuffer byteBuffer) throws IOException {
        int i;
        ReadableByteChannel readableByteChannel = this.n;
        if (readableByteChannel != null) {
            this.w++;
            i = readableByteChannel.read(byteBuffer);
        } else {
            i = -1;
        }
        y0(i, byteBuffer);
    }

    @Override // org.chromium.net.UrlRequest
    public void read(final ByteBuffer byteBuffer) {
        qu1.a(byteBuffer);
        qu1.b(byteBuffer);
        final j.a aVar = new j.a() { // from class: r01
            @Override // org.chromium.net.impl.j.a
            public final void run() throws IOException {
                this.a.r0(byteBuffer);
            }
        };
        B0(4, 5, new Runnable() { // from class: z01
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s0(aVar);
            }
        });
    }

    public final /* synthetic */ void s0(j.a aVar) {
        b0(Y(aVar), "read");
    }

    @Override // org.chromium.net.UrlRequest
    public void start() {
        this.l = 10;
        this.s.h();
        B0(0, 1, new Runnable() { // from class: d11
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t0();
            }
        });
    }

    public final /* synthetic */ void t0() {
        this.e.add(this.m);
        f0();
    }

    public final /* synthetic */ void u0(j.a aVar) {
        try {
            aVar.run();
        } catch (Throwable th) {
            W(th);
        }
    }

    public final /* synthetic */ void v0(j.a aVar) {
        try {
            aVar.run();
        } catch (Throwable th) {
            X(th);
        }
    }

    public final void w0(String str, Exception exc) {
        Log.e(z, "Exception in " + str + " method", exc);
        this.y = true;
    }

    public final void y0(int i, ByteBuffer byteBuffer) throws IOException {
        if (i != -1) {
            this.a.y(this.o, byteBuffer);
            return;
        }
        ReadableByteChannel readableByteChannel = this.n;
        if (readableByteChannel != null) {
            readableByteChannel.close();
        }
        if (this.f.compareAndSet(5, 7)) {
            d0();
            this.a.B(this.o);
        }
    }

    public final void z0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Map.Entry entry = (Map.Entry) obj;
            if (!i0((String) entry.getKey()) || ((String) entry.getValue()).contains("\r\n")) {
                on.a("Invalid header with headername: ", (String) entry.getKey());
                return;
            }
            this.d.put((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
