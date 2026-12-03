package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.op;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q71 implements defpackage.b04 {
    public final ExecutorService a;
    public final String b;
    public final long c;

    public q71(ExecutorService executorService, String str, long j) {
        this.a = executorService;
        this.b = str;
        this.c = j;
    }

    public final /* synthetic */ void a(String str, op.a aVar, boolean z, String str2, byte[] bArr) {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                final HttpURLConnection httpURLConnection2 = (HttpURLConnection) URI.create(str).toURL().openConnection();
                try {
                    Objects.requireNonNull(httpURLConnection2);
                    aVar.a(new Runnable() { // from class: j44
                        @Override // java.lang.Runnable
                        public final void run() {
                            httpURLConnection2.disconnect();
                        }
                    }, this.a);
                    httpURLConnection2.setRequestProperty("User-Agent", this.b);
                    httpURLConnection2.setConnectTimeout((int) this.c);
                    httpURLConnection2.setReadTimeout((int) this.c);
                    if (z) {
                        httpURLConnection2.setDoOutput(true);
                        httpURLConnection2.setRequestMethod("POST");
                        if (str2 != null) {
                            httpURLConnection2.setRequestProperty("Content-Type", str2);
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                        try {
                            bufferedOutputStream.write(bArr);
                            bufferedOutputStream.close();
                        } finally {
                        }
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    aVar.c(new p71(a(httpURLConnection2, responseCode), responseCode));
                    httpURLConnection2.disconnect();
                } catch (SocketTimeoutException e) {
                    e = e;
                    httpURLConnection = httpURLConnection2;
                    aVar.e(new TimeoutException("Timeout: " + e.getMessage()));
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    aVar.e(th);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            } catch (Throwable th2) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th2;
            }
        } catch (SocketTimeoutException e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final ListenableFuture a(final String str, final boolean z, final byte[] bArr, final String str2) {
        return defpackage.op.a(new op.c() { // from class: h44
            @Override // op.c
            public final Object a(op.a aVar) {
                return this.a.a(str, z, str2, bArr, aVar);
            }
        });
    }

    public final /* synthetic */ Object a(final String str, final boolean z, final String str2, final byte[] bArr, final op.a aVar) {
        this.a.execute(new Runnable() { // from class: i44
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(str, aVar, z, str2, bArr);
            }
        });
        return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }

    public static byte[] a(HttpURLConnection httpURLConnection, int i) throws IOException {
        InputStream inputStream = i < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (inputStream == null) {
                    byte[] bArr = new byte[0];
                    byteArrayOutputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return bArr;
                }
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int i2 = inputStream.read(bArr2);
                    if (i2 != -1) {
                        byteArrayOutputStream.write(bArr2, 0, i2);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        inputStream.close();
                        return byteArray;
                    }
                }
            } finally {
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
