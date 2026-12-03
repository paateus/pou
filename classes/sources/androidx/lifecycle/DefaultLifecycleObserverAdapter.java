package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.e91;
import defpackage.h50;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DefaultLifecycleObserverAdapter implements f {
    public final h50 a;
    public final f b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[d.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(h50 h50Var, f fVar) {
        h50Var.getClass();
        this.a = h50Var;
        this.b = fVar;
    }

    @Override // androidx.lifecycle.f
    public void onStateChanged(e91 e91Var, d.a aVar) {
        e91Var.getClass();
        aVar.getClass();
        switch (a.a[aVar.ordinal()]) {
            case 1:
                this.a.f(e91Var);
                break;
            case 2:
                this.a.b(e91Var);
                break;
            case 3:
                this.a.e(e91Var);
                break;
            case 4:
                this.a.c(e91Var);
                break;
            case 5:
                this.a.a(e91Var);
                break;
            case 6:
                this.a.d(e91Var);
                break;
            case 7:
                kn.a("ON_ANY must not been send by anybody");
                return;
        }
        f fVar = this.b;
        if (fVar != null) {
            fVar.onStateChanged(e91Var, aVar);
        }
    }
}
