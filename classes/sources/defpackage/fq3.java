package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.digitalturbine.ignite.authenticator.receiver.a;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fq3 extends sn3 {
    public ui3 c;
    public zx0 d;
    public final lc3 e;
    public final xf3 f;
    public cg3 g;
    public pd3 h;
    public final boolean i;
    public final boolean j;
    public final AtomicBoolean k;

    public fq3(id3 id3Var, boolean z, boolean z2, tj tjVar, zx0 zx0Var) {
        super(id3Var, tjVar);
        this.i = false;
        this.j = false;
        this.k = new AtomicBoolean(false);
        this.d = zx0Var;
        this.i = z;
        this.f = new xf3();
        this.e = new lc3(id3Var.g());
        this.j = z2;
        if (z2) {
            this.c = new ui3(id3Var.g(), this, this);
        }
    }

    @Override // defpackage.sn3, defpackage.id3
    public final void b() throws JSONException {
        if (this.g == null) {
            Object[] objArr = {"OneDTAuthenticator"};
            px0 px0Var = sd3.b.a;
            if (px0Var != null) {
                px0Var.i("%s : initializing new Ignite authentication session", objArr);
            }
            lc3 lc3Var = this.e;
            lc3Var.getClass();
            try {
                lc3Var.b.c();
            } catch (IOException e) {
                e = e;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (InvalidAlgorithmParameterException e2) {
                e = e2;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (InvalidKeyException e3) {
                e = e3;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (KeyStoreException e4) {
                e = e4;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchAlgorithmException e5) {
                e = e5;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchProviderException e6) {
                e = e6;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (UnrecoverableEntryException e7) {
                e = e7;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (CertificateException e8) {
                e = e8;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchPaddingException e9) {
                e = e9;
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_INIT_ENCRYPTION));
            } catch (Exception e10) {
                tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e10, ni3.FAILED_INIT_ENCRYPTION));
            }
            String strA = this.e.a();
            this.f.getClass();
            cg3 cg3VarA = xf3.a(strA);
            this.g = cg3VarA;
            if (cg3VarA.b > System.currentTimeMillis() / 1000) {
                sd3.a("%s : One DT resolved from cache", "OneDTAuthenticator");
                cg3 cg3Var = this.g;
                zx0 zx0Var = this.d;
                if (zx0Var != null) {
                    sd3.a("%s : setting one dt entity", "IgniteManager");
                    zx0Var.b = cg3Var;
                }
            } else {
                this.k.set(true);
            }
        }
        if (this.j && this.c == null) {
            sd3.b("%s : unable to authenticate: authenticator destroyed", "OneDTAuthenticator");
            a("Unable to authenticate: authenticator destroyed");
            return;
        }
        if (!this.i && !this.k.get()) {
            if (this.j) {
                this.c.a();
            }
        } else {
            Object[] objArr2 = {"OneDTAuthenticator"};
            px0 px0Var2 = sd3.b.a;
            if (px0Var2 != null) {
                px0Var2.i("%s : will try to authenticate with Ignite if didn't done yet", objArr2);
            }
            this.a.b();
        }
    }

    @Override // defpackage.sn3, defpackage.id3
    public final void c(String str) {
        super.c(str);
        if (this.a.h() && this.k.get() && this.a.j()) {
            this.k.set(false);
            m();
        }
    }

    @Override // defpackage.sn3, defpackage.id3
    public final String d() {
        id3 id3Var = this.a;
        if (id3Var instanceof sn3) {
            return id3Var.d();
        }
        return null;
    }

    @Override // defpackage.sn3, defpackage.id3
    public final void destroy() {
        this.d = null;
        ui3 ui3Var = this.c;
        if (ui3Var != null) {
            a aVar = ui3Var.a;
            if (aVar != null && aVar.b) {
                ui3Var.b.unregisterReceiver(aVar);
                ui3Var.a.b = false;
            }
            a aVar2 = ui3Var.a;
            if (aVar2 != null) {
                aVar2.a = null;
                ui3Var.a = null;
            }
            ui3Var.c = null;
            ui3Var.b = null;
            ui3Var.d = null;
            this.c = null;
        }
        pd3 pd3Var = this.h;
        if (pd3Var != null) {
            jf3 jf3Var = pd3Var.b;
            if (jf3Var != null) {
                jf3Var.c.clear();
                pd3Var.b = null;
            }
            pd3Var.c = null;
            pd3Var.a = null;
            this.h = null;
        }
        this.b = null;
        this.a.destroy();
    }

    @Override // defpackage.sn3, defpackage.id3
    public final void e(ComponentName componentName, IBinder iBinder) {
        tj tjVar;
        boolean zJ = this.a.j();
        if (!zJ && (tjVar = this.b) != null) {
            tjVar.onOdtUnsupported();
        }
        if (this.c != null && this.a.j() && this.j) {
            this.c.a();
        }
        if (zJ || this.i) {
            super.e(componentName, iBinder);
        }
    }

    @Override // defpackage.sn3, defpackage.id3
    public final String i() {
        id3 id3Var = this.a;
        if (id3Var instanceof sn3) {
            return id3Var.i();
        }
        return null;
    }

    @Override // defpackage.sn3, defpackage.id3
    public final boolean j() {
        return this.a.j();
    }

    @Override // defpackage.sn3, defpackage.id3
    public final void l() throws JSONException {
        b();
    }

    public final void m() {
        IIgniteServiceAPI iIgniteServiceAPIK = this.a.k();
        if (iIgniteServiceAPIK == null) {
            sd3.b("%s : service is unavailable", "OneDTAuthenticator");
            tf3.b(zj3.ONE_DT_REQUEST_ERROR, "error_code", ni3.IGNITE_SERVICE_UNAVAILABLE.d());
            return;
        }
        if (this.h == null) {
            this.h = new pd3(iIgniteServiceAPIK, this);
        }
        if (TextUtils.isEmpty(this.a.e())) {
            tf3.b(zj3.ONE_DT_REQUEST_ERROR, "error_code", ni3.IGNITE_SERVICE_INVALID_SESSION.d());
            sd3.b("%s : service session is unavailable", "OneDTAuthenticator");
            return;
        }
        pd3 pd3Var = this.h;
        String strE = this.a.e();
        pd3Var.getClass();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("clientToken", strE);
            pd3Var.c.getProperty("onedtid", bundle, new Bundle(), pd3Var.b);
        } catch (RemoteException e) {
            tf3.a(zj3.ONE_DT_REQUEST_ERROR, e);
            sd3.b("%s : request failed : %s", "OneDTPropertyHandler", e.toString());
        }
    }
}
