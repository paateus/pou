package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import defpackage.z54;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mb implements z54 {
    public final Optional a;
    public final Optional b;
    public final j53 c;
    public final Context d;
    public final ex0 e;
    public final ao0 f;

    public mb(Optional optional, Optional optional2, j53 j53Var, Context context, ex0 ex0Var, ao0 ao0Var) {
        optional.getClass();
        optional2.getClass();
        j53Var.getClass();
        context.getClass();
        ex0Var.getClass();
        ao0Var.getClass();
        this.a = optional;
        this.b = optional2;
        this.c = j53Var;
        this.d = context;
        this.e = ex0Var;
        this.f = ao0Var;
    }

    public static String a(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            AdSize adSize = (AdSize) it.next();
            if (adSize.j()) {
                z = true;
            } else {
                if (sb.length() > 0) {
                    sb.append("|");
                }
                sb.append(adSize.g());
                sb.append("x");
                sb.append(adSize.d());
            }
        }
        if (z) {
            if (sb.length() > 0) {
                sb.insert(0, "|");
            }
            sb.insert(0, "320x50");
        }
        return sb.toString();
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AD_SIZE;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    @Override // defpackage.z54
    public final java.lang.Object s(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r29v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public final int a(int i) {
        return (int) Math.ceil(defpackage.jy2.c(i, this.d.getResources().getDisplayMetrics()));
    }
}
