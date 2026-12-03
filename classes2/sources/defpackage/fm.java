package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;
import me.pou.app.App;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class fm {
    public App a;
    public long c;
    public hm d;
    public boolean f;
    public BluetoothServerSocket g;
    public BluetoothSocket h;
    public boolean i;
    public final BroadcastReceiver j = new d();
    public BluetoothAdapter b = BluetoothAdapter.getDefaultAdapter();
    public ArrayList e = new ArrayList();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {
        public final /* synthetic */ m32 a;
        public final /* synthetic */ fm b;

        public a(fm fmVar, m32 m32Var) {
            this.a = m32Var;
            this.b = fmVar;
        }

        public void a(boolean z) {
            if (z) {
                this.a.q0();
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements ym {
        public b() {
        }

        public void a(boolean z) {
            fm fmVar = fm.this;
            if (z) {
                fmVar.n();
                return;
            }
            boolean z2 = fmVar.i;
            fm fmVar2 = fm.this;
            if (z2) {
                fmVar2.a.V3("Open App Settings?", "To enable Bluetooth you must click on Permissions > Nearby devices > Allow", new ym() { // from class: gm
                    public final void a(boolean z3) {
                        this.a.c(z3);
                    }
                });
            } else {
                fmVar2.i = true;
            }
        }

        public final /* synthetic */ void c(boolean z) {
            if (z) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", fm.this.a.getPackageName(), null));
                fm.this.a.startActivityForResult(intent, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements Runnable {
        public final /* synthetic */ bf1 a;
        public final /* synthetic */ nf1 b;
        public final /* synthetic */ fm c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements nf1 {
            public a() {
            }

            @Override // defpackage.nf1
            public void a(mf1 mf1Var) {
                c.this.b.a(mf1Var);
            }
        }

        public c(fm fmVar, bf1 bf1Var, nf1 nf1Var) {
            this.a = bf1Var;
            this.b = nf1Var;
            this.c = fmVar;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            try {
                fm fmVar = this.c;
                fmVar.g = fmVar.b.listenUsingRfcommWithServiceRecord("Pou", UUID.fromString(this.a.b()));
                try {
                    this.c.f = true;
                    while (this.c.f) {
                        BluetoothSocket bluetoothSocketAccept = this.c.g.accept();
                        mf1 mf1VarA = this.a.a(af1.a(), "", null, false);
                        jm jmVar = new jm(mf1VarA, bluetoothSocketAccept);
                        mf1VarA.a = jmVar;
                        jmVar.start();
                        new jf1(mf1VarA, new a()).start();
                    }
                } catch (IOException unused) {
                    boolean unused2 = this.c.f;
                }
                this.c.H();
            } catch (Exception unused3) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"android.bluetooth.device.action.FOUND".equals(intent.getAction()) || fm.this.e == null || fm.this.d == null) {
                return;
            }
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            ArrayList arrayList = fm.this.e;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((BluetoothDevice) obj).getAddress().equals(bluetoothDevice.getAddress())) {
                    z = true;
                }
            }
            if (!z) {
                fm.this.e.add(bluetoothDevice);
            }
            fm.this.d.a(bluetoothDevice.getAddress(), bluetoothDevice.getName());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements Runnable {
        public final /* synthetic */ BluetoothDevice a;
        public final /* synthetic */ bf1 b;
        public final /* synthetic */ nf1 c;
        public final /* synthetic */ m32 d;
        public final /* synthetic */ fm e;

        public e(fm fmVar, BluetoothDevice bluetoothDevice, bf1 bf1Var, nf1 nf1Var, m32 m32Var) {
            this.a = bluetoothDevice;
            this.b = bf1Var;
            this.c = nf1Var;
            this.d = m32Var;
            this.e = fmVar;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            try {
                this.e.h = this.a.createRfcommSocketToServiceRecord(UUID.fromString(this.b.b()));
                this.e.h.connect();
                mf1 mf1VarA = this.b.a(0, "", null, false);
                jm jmVar = new jm(mf1VarA, this.e.h);
                mf1VarA.a = jmVar;
                jmVar.start();
                af1.c(mf1VarA, this.c, this.d);
            } catch (Exception unused) {
                this.d.q0();
            }
        }
    }

    public fm(App app) {
        this.a = app;
    }

    public boolean A() {
        return this.b != null;
    }

    public void B() {
        if (this.b == null) {
            return;
        }
        if (App.N0 >= 31) {
            this.a.z1(Arrays.asList("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE"), 3, new b());
        } else {
            n();
        }
    }

    public void C(String str) {
        try {
            JSONArray jSONArray = new JSONArray();
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
            JSONArray jSONArray2 = new JSONArray(defaultSharedPreferences.getString("bluetoothDevices", "[]"));
            int length = jSONArray2.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i);
                if (!jSONObjectOptJSONObject.optString("a").equals(str)) {
                    jSONArray.put(jSONObjectOptJSONObject);
                }
            }
            defaultSharedPreferences.edit().putString("bluetoothDevices", jSONArray.toString()).commit();
        } catch (Exception unused) {
        }
    }

    public void D(bf1 bf1Var, nf1 nf1Var) throws IOException {
        if (o()) {
            H();
            I();
            G();
            new Thread(new c(this, bf1Var, nf1Var)).start();
        }
    }

    public void E(hm hmVar) {
        if (p()) {
            this.d = hmVar;
            this.b.startDiscovery();
        }
    }

    public void F() {
        if (this.b == null) {
            return;
        }
        H();
        I();
        G();
    }

    public void G() throws IOException {
        try {
            this.h.close();
        } catch (Exception unused) {
        }
    }

    public void H() throws IOException {
        if (this.f) {
            this.f = false;
            try {
                this.g.close();
            } catch (Exception unused) {
            }
        }
    }

    public void I() {
        if (p() && this.b.isDiscovering()) {
            this.b.cancelDiscovery();
        }
    }

    public final void n() {
        try {
            if (this.b.getScanMode() != 23 || SystemClock.elapsedRealtime() > this.c + 300000) {
                this.c = SystemClock.elapsedRealtime();
                Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_DISCOVERABLE");
                intent.putExtra("android.bluetooth.adapter.extra.DISCOVERABLE_DURATION", Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
                this.a.startActivity(intent);
            }
        } catch (Exception unused) {
        }
    }

    public final boolean o() {
        if (this.b != null) {
            return App.N0 < 31 || this.a.p3("android.permission.BLUETOOTH_CONNECT");
        }
        return false;
    }

    public final boolean p() {
        if (this.b != null) {
            return App.N0 < 31 || this.a.p3("android.permission.BLUETOOTH_SCAN");
        }
        return false;
    }

    public void q(String str, bf1 bf1Var, nf1 nf1Var, m32 m32Var) throws IOException {
        BluetoothDevice bluetoothDevice;
        BluetoothDevice bluetoothDevice2;
        if (o()) {
            H();
            G();
            ArrayList arrayList = this.e;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bluetoothDevice = (BluetoothDevice) obj;
                    if (bluetoothDevice.getAddress().equals(str)) {
                        break;
                    }
                }
                bluetoothDevice = null;
            } else {
                bluetoothDevice = null;
            }
            if (bluetoothDevice == null) {
                for (BluetoothDevice bluetoothDevice3 : this.b.getBondedDevices()) {
                    if (bluetoothDevice3.getAddress().equals(str)) {
                        bluetoothDevice2 = bluetoothDevice3;
                        break;
                    }
                }
                bluetoothDevice2 = bluetoothDevice;
            } else {
                bluetoothDevice2 = bluetoothDevice;
            }
            if (bluetoothDevice2 != null) {
                new Thread(new e(this, bluetoothDevice2, bf1Var, nf1Var, m32Var)).start();
            } else {
                m32Var.q0();
                C(str);
            }
        }
    }

    public void r(m32 m32Var) {
        BluetoothAdapter bluetoothAdapter = this.b;
        if (bluetoothAdapter == null) {
            return;
        }
        if (bluetoothAdapter.isEnabled()) {
            m32Var.q0();
            return;
        }
        int i = App.N0;
        App app = this.a;
        if (i >= 31) {
            app.z1(Arrays.asList("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"), 3, new a(this, m32Var));
            return;
        }
        app.H = m32Var;
        this.a.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1);
    }

    public String s() {
        String name;
        return (o() && (name = this.b.getName()) != null) ? name : "";
    }

    public IntentFilter t() {
        return new IntentFilter("android.bluetooth.device.action.FOUND");
    }

    public BroadcastReceiver u() {
        return this.j;
    }

    public boolean v() {
        return p() && this.b.getScanMode() == 23;
    }

    public boolean w() {
        BluetoothAdapter bluetoothAdapter = this.b;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public boolean x() {
        return this.f;
    }

    public boolean y(String str) {
        if (!o()) {
            return false;
        }
        Iterator<BluetoothDevice> it = this.b.getBondedDevices().iterator();
        while (it.hasNext()) {
            if (it.next().getAddress().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean z() {
        return w();
    }
}
