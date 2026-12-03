package defpackage;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class j43 extends RuntimeException {
    public final Fragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j43(Fragment fragment, String str) {
        super(str);
        fragment.getClass();
        this.a = fragment;
    }

    public final Fragment a() {
        return this.a;
    }
}
