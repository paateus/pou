package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface gt2 extends Closeable {
    kt2 D(String str);

    void X();

    Cursor Y(jt2 jt2Var, CancellationSignal cancellationSignal);

    void Z(String str, Object[] objArr);

    Cursor g0(String str);

    String getPath();

    boolean isOpen();

    void l0();

    void q();

    Cursor s(jt2 jt2Var);

    boolean v0();

    List w();

    void y(String str);
}
