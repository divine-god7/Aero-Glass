package defpackage;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tv6 extends tw6 {
    public final HashMap r;
    public final pg6 s;
    public final pg6 t;
    public final pg6 u;
    public final pg6 v;
    public final pg6 w;
    public final pg6 x;

    public tv6(xx6 xx6Var) {
        super(xx6Var);
        this.r = new HashMap();
        zg6 zg6Var = ((ui6) this.o).s;
        ui6.k(zg6Var);
        this.s = new pg6(zg6Var, "last_delete_stale", 0L);
        zg6 zg6Var2 = ((ui6) this.o).s;
        ui6.k(zg6Var2);
        this.t = new pg6(zg6Var2, "last_delete_stale_batch", 0L);
        zg6 zg6Var3 = ((ui6) this.o).s;
        ui6.k(zg6Var3);
        this.u = new pg6(zg6Var3, "backoff", 0L);
        zg6 zg6Var4 = ((ui6) this.o).s;
        ui6.k(zg6Var4);
        this.v = new pg6(zg6Var4, "last_upload", 0L);
        zg6 zg6Var5 = ((ui6) this.o).s;
        ui6.k(zg6Var5);
        this.w = new pg6(zg6Var5, "last_upload_attempt", 0L);
        zg6 zg6Var6 = ((ui6) this.o).s;
        ui6.k(zg6Var6);
        this.x = new pg6(zg6Var6, "midnight_offset", 0L);
    }

    public final Pair W(k57 k57Var, c96 c96Var) {
        String str = k57Var.o;
        o35.q(str);
        return (c96Var.i(z86.p) && k57Var.B) ? X(str) : new Pair("", Boolean.FALSE);
    }

    public final Pair X(String str) {
        rv6 rv6Var;
        d4 d4Var;
        G();
        ui6 ui6Var = (ui6) this.o;
        av6 av6Var = ui6Var.y;
        aw5 aw5Var = ui6Var.r;
        av6Var.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.r;
        rv6 rv6Var2 = (rv6) hashMap.get(str);
        if (rv6Var2 != null && elapsedRealtime < rv6Var2.c) {
            return new Pair(rv6Var2.a, Boolean.valueOf(rv6Var2.b));
        }
        long Y = aw5Var.Y(str, xc6.b) + elapsedRealtime;
        try {
            try {
                d4Var = e4.a(ui6Var.o);
            } catch (PackageManager.NameNotFoundException unused) {
                if (rv6Var2 != null && elapsedRealtime < rv6Var2.c + aw5Var.Y(str, xc6.c)) {
                    return new Pair(rv6Var2.a, Boolean.valueOf(rv6Var2.b));
                }
                d4Var = null;
            }
        } catch (Exception e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.A.b(e, "Unable to get advertising id");
            rv6Var = new rv6("", false, Y);
        }
        if (d4Var == null) {
            return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String str2 = d4Var.c;
        rv6Var = str2 != null ? new rv6(str2, d4Var.b, Y) : new rv6("", d4Var.b, Y);
        hashMap.put(str, rv6Var);
        return new Pair(rv6Var.a, Boolean.valueOf(rv6Var.b));
    }

    public final String Y(k57 k57Var, c96 c96Var) {
        G();
        String str = k57Var.o;
        o35.q(str);
        if (!c96Var.i(z86.p) || !k57Var.B) {
            return "";
        }
        String str2 = (String) X(str).first;
        MessageDigest m0 = vy6.m0();
        if (m0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, m0.digest(str2.getBytes())));
    }

    @Override // defpackage.tw6
    public final void V() {
    }
}
