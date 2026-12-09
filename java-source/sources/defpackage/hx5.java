package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hx5 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final rx5 g;

    public hx5(ui6 ui6Var, String str, String str2, String str3, long j, long j2, long j3, Bundle bundle) {
        rx5 rx5Var;
        o35.q(str2);
        o35.q(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        this.f = j3;
        if (j3 != 0 && j3 > j) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.w.b(gf6.V(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            rx5Var = new rx5(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    gf6 gf6Var2 = ui6Var.t;
                    ui6.m(gf6Var2);
                    gf6Var2.t.a("Param name can't be null");
                    it.remove();
                } else {
                    vy6 vy6Var = ui6Var.w;
                    ui6.k(vy6Var);
                    Object d0 = vy6Var.d0(bundle2.get(next), next);
                    if (d0 == null) {
                        gf6 gf6Var3 = ui6Var.t;
                        ui6.m(gf6Var3);
                        gf6Var3.w.b(ui6Var.x.b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        vy6 vy6Var2 = ui6Var.w;
                        ui6.k(vy6Var2);
                        vy6Var2.k0(bundle2, next, d0);
                    }
                }
            }
            rx5Var = new rx5(bundle2);
        }
        this.g = rx5Var;
    }

    public final hx5 a(ui6 ui6Var, long j) {
        return new hx5(ui6Var, this.c, this.a, this.b, this.d, this.e, j, this.g);
    }

    public final String toString() {
        String bundle = this.g.o.toString();
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + bundle.length() + 1);
        ru3.y(sb, "Event{appId='", str, "', name='", str2);
        sb.append("', params=");
        sb.append(bundle);
        sb.append('}');
        return sb.toString();
    }

    public hx5(ui6 ui6Var, String str, String str2, String str3, long j, long j2, long j3, rx5 rx5Var) {
        o35.q(str2);
        o35.q(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        this.f = j3;
        if (j3 != 0 && j3 > j) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.w.c("Event created with reverse previous/current timestamps. appId, name", gf6.V(str2), gf6.V(str3));
        }
        this.g = rx5Var;
    }
}
