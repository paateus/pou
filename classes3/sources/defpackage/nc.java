package defpackage;

import android.net.http.HttpException;
import android.net.http.UrlRequest$Callback;
import android.net.http.UrlResponseInfo;
import defpackage.s30;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class nc implements UrlRequest$Callback {
    public final UrlRequest.Callback a;
    public vc b;

    public nc(UrlRequest.Callback callback) {
        Objects.requireNonNull(callback, "Callback is required.");
        this.a = callback;
    }

    public final /* synthetic */ Object d(UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
        this.a.onReadCompleted(this.b, ed.b(urlResponseInfo), byteBuffer);
        return null;
    }

    public final /* synthetic */ Object e(UrlResponseInfo urlResponseInfo, String str) {
        this.a.onRedirectReceived(this.b, ed.b(urlResponseInfo), str);
        return null;
    }

    public final /* synthetic */ Object f(UrlResponseInfo urlResponseInfo) {
        this.a.onResponseStarted(this.b, ed.b(urlResponseInfo));
        return null;
    }

    public void g(vc vcVar) {
        this.b = vcVar;
    }

    public void onCanceled(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        ed edVarB = ed.b(urlResponseInfo);
        try {
            this.a.onCanceled(this.b, edVarB);
        } finally {
            this.b.b(2, edVarB, null);
        }
    }

    public void onFailed(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, HttpException httpException) {
        ed edVarB = ed.b(urlResponseInfo);
        CronetException cronetExceptionD = s30.d(httpException);
        try {
            this.a.onFailed(this.b, edVarB, cronetExceptionD);
        } finally {
            this.b.b(1, edVarB, cronetExceptionD);
        }
    }

    public void onReadCompleted(android.net.http.UrlRequest urlRequest, final UrlResponseInfo urlResponseInfo, final ByteBuffer byteBuffer) throws Exception {
        s30.a(new s30.a() { // from class: lc
            @Override // s30.a
            public final Object run() {
                return this.a.d(urlResponseInfo, byteBuffer);
            }
        }, Exception.class);
    }

    public void onRedirectReceived(android.net.http.UrlRequest urlRequest, final UrlResponseInfo urlResponseInfo, final String str) throws Exception {
        s30.a(new s30.a() { // from class: mc
            @Override // s30.a
            public final Object run() {
                return this.a.e(urlResponseInfo, str);
            }
        }, Exception.class);
    }

    public void onResponseStarted(android.net.http.UrlRequest urlRequest, final UrlResponseInfo urlResponseInfo) throws Exception {
        s30.a(new s30.a() { // from class: kc
            @Override // s30.a
            public final Object run() {
                return this.a.f(urlResponseInfo);
            }
        }, Exception.class);
    }

    public void onSucceeded(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        ed edVarB = ed.b(urlResponseInfo);
        try {
            this.a.onSucceeded(this.b, edVarB);
        } finally {
            this.b.b(0, edVarB, null);
        }
    }
}
