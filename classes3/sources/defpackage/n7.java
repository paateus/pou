package defpackage;

import android.net.http.BidirectionalStream;
import java.nio.ByteBuffer;
import java.util.Collection;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalBidirectionalStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class n7 extends ExperimentalBidirectionalStream {
    public final BidirectionalStream a;
    public final cb b;
    public final String c;
    public final Collection d;

    public n7(BidirectionalStream bidirectionalStream, cb cbVar, String str, Collection collection) {
        this.a = bidirectionalStream;
        this.b = cbVar;
        this.c = str;
        this.d = collection;
    }

    public static n7 a(BidirectionalStream bidirectionalStream, g7 g7Var, cb cbVar, String str, Collection collection) {
        n7 n7Var = new n7(bidirectionalStream, cbVar, str, collection);
        g7Var.a(n7Var);
        return n7Var;
    }

    public void b(int i, ed edVar, CronetException cronetException) {
        sb.a(this.b, this.c, this.d, null, i, edVar, cronetException);
    }

    @Override // org.chromium.net.BidirectionalStream
    public void cancel() {
        this.a.cancel();
    }

    @Override // org.chromium.net.BidirectionalStream
    public void flush() {
        this.a.flush();
    }

    @Override // org.chromium.net.BidirectionalStream
    public boolean isDone() {
        return this.a.isDone();
    }

    @Override // org.chromium.net.BidirectionalStream
    public void read(ByteBuffer byteBuffer) {
        this.a.read(byteBuffer);
    }

    @Override // org.chromium.net.BidirectionalStream
    public void start() {
        this.a.start();
    }

    @Override // org.chromium.net.BidirectionalStream
    public void write(ByteBuffer byteBuffer, boolean z) {
        this.a.write(byteBuffer, z);
    }
}
