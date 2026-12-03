package defpackage;

import android.content.Context;

/* loaded from: /content/classes2.dex */
public class vo3 {
    public static vo3 b = new vo3();
    public Context a;

    public static vo3 c() {
        return b;
    }

    public Context a() {
        return this.a;
    }

    public void b(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
    }
}
