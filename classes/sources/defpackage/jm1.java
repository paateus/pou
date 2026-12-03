package defpackage;

import androidx.activity.OnBackPressedDispatcher;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class jm1 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends hm1 {
        public final /* synthetic */ nm0 b0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, nm0 nm0Var) {
            super(z);
            this.b0 = nm0Var;
        }

        @Override // defpackage.hm1
        public void handleOnBackPressed() {
            this.b0.invoke(this);
        }
    }

    public static final hm1 a(OnBackPressedDispatcher onBackPressedDispatcher, e91 e91Var, boolean z, nm0 nm0Var) {
        onBackPressedDispatcher.getClass();
        nm0Var.getClass();
        a aVar = new a(z, nm0Var);
        if (e91Var != null) {
            onBackPressedDispatcher.h(e91Var, aVar);
            return aVar;
        }
        onBackPressedDispatcher.i(aVar);
        return aVar;
    }

    public static /* synthetic */ hm1 b(OnBackPressedDispatcher onBackPressedDispatcher, e91 e91Var, boolean z, nm0 nm0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            e91Var = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return a(onBackPressedDispatcher, e91Var, z, nm0Var);
    }
}
