package defpackage;

import android.net.http.BidirectionalStream$Callback;
import android.net.http.HeaderBlock;
import android.net.http.HttpException;
import android.net.http.UrlResponseInfo;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.CronetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class g7 implements BidirectionalStream$Callback {
    public final BidirectionalStream.Callback a;
    public n7 b;

    public g7(BidirectionalStream.Callback callback) {
        Objects.requireNonNull(callback, "Callback is required.");
        this.a = callback;
    }

    public void a(n7 n7Var) {
        this.b = n7Var;
    }

    public void onCanceled(android.net.http.BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo) {
        ed edVarA = ed.a(urlResponseInfo);
        try {
            this.a.onCanceled(this.b, edVarA);
        } finally {
            this.b.b(2, edVarA, null);
        }
    }

    public void onFailed(android.net.http.BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo, HttpException httpException) {
        ed edVarA = ed.a(urlResponseInfo);
        CronetException cronetExceptionD = s30.d(httpException);
        try {
            this.a.onFailed(this.b, edVarA, cronetExceptionD);
        } finally {
            this.b.b(1, edVarA, cronetExceptionD);
        }
    }

    public void onReadCompleted(android.net.http.BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer, boolean z) {
        this.a.onReadCompleted(this.b, ed.a(urlResponseInfo), byteBuffer, z);
    }

    public void onResponseHeadersReceived(android.net.http.BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo) {
        this.a.onResponseHeadersReceived(this.b, ed.a(urlResponseInfo));
    }

    public void onResponseTrailersReceived(android.net.http.BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo, HeaderBlock headerBlock) {
        this.a.onResponseTrailersReceived(this.b, ed.a(urlResponseInfo), new k8(headerBlock));
    }

    public void onStreamReady(android.net.http.BidirectionalStream bidirectionalStream) {
        this.a.onStreamReady(this.b);
    }

    public void onSucceeded(android.net.http.BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo) {
        ed edVarA = ed.a(urlResponseInfo);
        try {
            this.a.onSucceeded(this.b, edVarA);
        } finally {
            this.b.b(0, edVarA, null);
        }
    }

    public void onWriteCompleted(android.net.http.BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer, boolean z) {
        this.a.onWriteCompleted(this.b, ed.a(urlResponseInfo), byteBuffer, z);
    }
}
