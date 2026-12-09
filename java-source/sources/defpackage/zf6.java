package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zf6 extends tw6 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zf6(xx6 xx6Var, byte b) {
        super(xx6Var);
        this.r = b;
    }

    @Override // defpackage.tw6
    public final void V() {
        byte b = this.r;
    }

    public boolean W() {
        T();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((ui6) this.o).o.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return networkInfo != null && networkInfo.isConnected();
    }

    public void Z(String str, vw6 vw6Var, go6 go6Var, of6 of6Var) {
        String str2;
        URL url;
        byte[] a;
        xb6 xb6Var;
        Map map;
        String str3 = vw6Var.a;
        ui6 ui6Var = (ui6) this.o;
        G();
        T();
        try {
            url = new URI(str3).toURL();
            this.p.k0();
            a = go6Var.a();
            xb6Var = ui6Var.u;
            ui6.m(xb6Var);
            map = vw6Var.b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            str2 = str;
        }
        try {
            xb6Var.e0(new vf6(this, str2, url, a, map, of6Var));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.c("Failed to parse URL. Not uploading MeasurementBatch. appId", gf6.V(str2), str3);
        }
    }

    private final void X() {
    }

    private final void Y() {
    }
}
