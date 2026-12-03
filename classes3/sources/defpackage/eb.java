package defpackage;

import android.net.http.HttpException;
import org.chromium.net.CronetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class eb extends CronetException {
    public eb(HttpException httpException) {
        super(httpException.getMessage(), httpException);
    }
}
