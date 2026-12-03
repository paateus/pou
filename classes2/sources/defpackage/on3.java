package defpackage;

import android.content.Context;

/* loaded from: /content/classes2.dex */
public class on3 {
    public static on3 b = new on3();
    public Context a;

    public static on3 c() {
        return b;
    }

    public Context a() {
        return this.a;
    }

    public void b(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
    }
}
