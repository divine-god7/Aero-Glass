package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hh6 implements tr6 {
    public final ui6 o;

    public hh6(xx6 xx6Var) {
        this.o = xx6Var.A;
    }

    public boolean a() {
        ui6 ui6Var = this.o;
        try {
            return nl5.a(ui6Var.o).b(128, "com.android.vending").versionCode >= 80837300;
        } catch (Exception e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.B.b(e, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }

    public void b(String str, Bundle bundle) {
        String uri;
        ui6 ui6Var = this.o;
        xb6 xb6Var = ui6Var.u;
        zg6 zg6Var = ui6Var.s;
        ui6.m(xb6Var);
        xb6Var.G();
        if (ui6Var.g()) {
            return;
        }
        if (bundle.isEmpty()) {
            uri = null;
        } else {
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            uri = builder.build().toString();
        }
        if (TextUtils.isEmpty(uri)) {
            return;
        }
        ui6.k(zg6Var);
        zg6Var.I.c(uri);
        pg6 pg6Var = zg6Var.J;
        ui6Var.y.getClass();
        pg6Var.b(System.currentTimeMillis());
    }

    public boolean c() {
        if (!d()) {
            return false;
        }
        ui6 ui6Var = this.o;
        ui6Var.y.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        zg6 zg6Var = ui6Var.s;
        ui6.k(zg6Var);
        return currentTimeMillis - zg6Var.J.a() > ui6Var.r.Y(null, xc6.s0);
    }

    public boolean d() {
        zg6 zg6Var = this.o.s;
        ui6.k(zg6Var);
        return zg6Var.J.a() > 0;
    }

    @Override // defpackage.tr6
    public void f(int i, Throwable th, byte[] bArr) {
        int i2 = i;
        ui6 ui6Var = this.o;
        mr6 mr6Var = ui6Var.A;
        aw5 aw5Var = ui6Var.r;
        gf6 gf6Var = ui6Var.t;
        if (i2 != 200 && i2 != 204) {
            if (i2 == 304) {
                i2 = 304;
            }
            ui6.m(gf6Var);
            gf6Var.w.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
        }
        if (th == null) {
            zg6 zg6Var = ui6Var.s;
            ui6.k(zg6Var);
            zg6Var.F.a(true);
            if (bArr == null || bArr.length == 0) {
                ui6.m(gf6Var);
                gf6Var.A.a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String optString = jSONObject.optString("deeplink", "");
                if (TextUtils.isEmpty(optString)) {
                    ui6.m(gf6Var);
                    gf6Var.A.a("Deferred Deep Link is empty.");
                    return;
                }
                String optString2 = jSONObject.optString("gclid", "");
                String optString3 = jSONObject.optString("gbraid", "");
                String optString4 = jSONObject.optString("gad_source", "");
                double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                vy6 vy6Var = ui6Var.w;
                ui6.k(vy6Var);
                if (!vy6Var.Q0(optString)) {
                    ui6.m(gf6Var);
                    gf6Var.w.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", optString2, optString3, optString);
                    iu5.a();
                    if (aw5Var.b0(null, xc6.E0) && vy6.p0(ui6Var.q().X())) {
                        vy6Var.X0(bundle, Uri.parse(optString), false);
                        bundle.putString("_cis", "ddp");
                        mr6Var.c0("auto", "_cmp", bundle);
                        return;
                    }
                    return;
                }
                if (!TextUtils.isEmpty(optString3)) {
                    bundle.putString("gbraid", optString3);
                }
                if (!TextUtils.isEmpty(optString4)) {
                    bundle.putString("gad_source", optString4);
                }
                bundle.putString("gclid", optString2);
                bundle.putString("_cis", "ddp");
                iu5.a();
                if (aw5Var.b0(null, xc6.E0) && vy6.p0(ui6Var.q().X())) {
                    vy6Var.X0(bundle, Uri.parse(optString), true);
                }
                mr6Var.c0("auto", "_cmp", bundle);
                vy6Var.R0(optString, optDouble);
                return;
            } catch (JSONException e) {
                ui6.m(gf6Var);
                gf6Var.t.b(e, "Failed to parse the Deferred Deep Link response. exception");
                return;
            }
        }
        ui6.m(gf6Var);
        gf6Var.w.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
    }

    public /* synthetic */ hh6(ui6 ui6Var) {
        this.o = ui6Var;
    }
}
