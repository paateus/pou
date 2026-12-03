package defpackage;

import android.text.TextUtils;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jf3 extends IIgniteServiceCallback.Stub {
    public final ArrayList c;

    public jf3(pd3 pd3Var) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(pd3Var);
    }

    @Override // com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback
    public final void onError(String str) {
        sd3.a("%s : unable to retrieve property: %s", "IgnitePropertyCallback", str);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fq3 fq3Var = ((pd3) obj).a;
            if (fq3Var != null) {
                sd3.a("%s : on one dt error", "OneDTAuthenticator");
                fq3Var.k.set(true);
                if (fq3Var.d != null) {
                    sd3.b("%s : on one dt error : %s", "IgniteManager", str);
                }
            }
        }
    }

    @Override // com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback
    public final void onSuccess(String str) {
        sd3.a("%s : property retrieved", "IgnitePropertyCallback");
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fq3 fq3Var = ((pd3) obj).a;
            if (fq3Var != null) {
                if (TextUtils.isEmpty(str)) {
                    sd3.a("%s : on one dt error", "OneDTAuthenticator");
                    fq3Var.k.set(true);
                    if (fq3Var.d != null) {
                        sd3.b("%s : on one dt error : %s", "IgniteManager", "One DT is empty");
                    }
                    tf3.b(zj3.RAW_ONE_DT_ERROR, "error_code", ni3.ONE_DT_EMPTY_ENTITY.d());
                } else {
                    fq3Var.e.b(str);
                    fq3Var.f.getClass();
                    cg3 cg3VarA = xf3.a(str);
                    fq3Var.g = cg3VarA;
                    zx0 zx0Var = fq3Var.d;
                    if (zx0Var != null) {
                        sd3.a("%s : setting one dt entity", "IgniteManager");
                        zx0Var.b = cg3VarA;
                    }
                }
            }
        }
    }

    @Override // com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback
    public final void onProgress(String str) {
    }

    @Override // com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback
    public final void onScheduled(String str) {
    }

    @Override // com.digitalturbine.ignite.cl.aidl.IIgniteServiceCallback
    public final void onStart(String str) {
    }
}
