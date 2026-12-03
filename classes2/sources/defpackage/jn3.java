package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: /content/classes2.dex */
public class jn3 {
    public static final Pattern b = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final List a = new ArrayList();

    public List a() {
        return this.a;
    }

    public final void b(View view) {
        if (view != null) {
            return;
        }
        kn.a("FriendlyObstruction is null");
    }

    public void c(View view, vl0 vl0Var, String str) {
        b(view);
        d(str);
        if (e(view) == null) {
            this.a.add(new hm3(view, vl0Var, str));
        }
    }

    public final void d(String str) {
        String str2;
        if (str != null) {
            if (str.length() > 50) {
                str2 = "FriendlyObstruction has detailed reason over 50 characters in length";
            } else if (b.matcher(str).matches()) {
                return;
            } else {
                str2 = "FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space";
            }
            kn.a(str2);
        }
    }

    public final hm3 e(View view) {
        for (hm3 hm3Var : this.a) {
            if (hm3Var.c().get() == view) {
                return hm3Var;
            }
        }
        return null;
    }

    public void f() {
        this.a.clear();
    }

    public void g(View view) {
        b(view);
        hm3 hm3VarE = e(view);
        if (hm3VarE != null) {
            this.a.remove(hm3VarE);
        }
    }
}
