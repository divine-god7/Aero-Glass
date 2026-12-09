package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class in6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ mr6 p;

    public /* synthetic */ in6(mr6 mr6Var, byte b) {
        this.o = b;
        this.p = mr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        mr6 mr6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                hh6 hh6Var = mr6Var.A;
                ui6 ui6Var = hh6Var.o;
                xb6 xb6Var = ui6Var.u;
                mr6 mr6Var2 = ui6Var.A;
                zg6 zg6Var = ui6Var.s;
                ui6.m(xb6Var);
                xb6Var.G();
                if (hh6Var.d()) {
                    if (hh6Var.c()) {
                        ui6.k(zg6Var);
                        zg6Var.I.c(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        ui6.l(mr6Var2);
                        mr6Var2.c0("auto", "_cmpx", bundle);
                    } else {
                        ui6.k(zg6Var);
                        ij3 ij3Var = zg6Var.I;
                        String b2 = ij3Var.b();
                        if (TextUtils.isEmpty(b2)) {
                            gf6 gf6Var = ui6Var.t;
                            ui6.m(gf6Var);
                            gf6Var.u.a("Cache still valid but referrer not found");
                        } else {
                            long j = 3600000;
                            long a = zg6Var.J.a() / 3600000;
                            Uri parse = Uri.parse(b2);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(parse.getPath(), bundle2);
                            for (String str : parse.getQueryParameterNames()) {
                                bundle2.putString(str, parse.getQueryParameter(str));
                                j = j;
                            }
                            ((Bundle) pair.second).putLong("_cc", (a - 1) * j);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            ui6.l(mr6Var2);
                            mr6Var2.c0(str2, "_cmp", (Bundle) pair.second);
                        }
                        ij3Var.c(null);
                    }
                    ui6.k(zg6Var);
                    zg6Var.J.b(0L);
                    break;
                }
                break;
            case 1:
                mr6Var.r0("invalid_user_id");
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                mr6Var.r0("invalid_user_id");
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                mr6Var.G();
                ui6 ui6Var2 = (ui6) mr6Var.o;
                zg6 zg6Var2 = ui6Var2.s;
                gf6 gf6Var2 = ui6Var2.t;
                ui6.k(zg6Var2);
                kg6 kg6Var = zg6Var2.F;
                if (!kg6Var.c) {
                    kg6Var.c = true;
                    kg6Var.d = kg6Var.e.W().getBoolean(kg6Var.a, kg6Var.b);
                }
                if (kg6Var.d) {
                    ui6.m(gf6Var2);
                    gf6Var2.A.a("Deferred Deep Link already retrieved. Not fetching again.");
                    break;
                } else {
                    pg6 pg6Var = zg6Var2.G;
                    long a2 = pg6Var.a();
                    pg6Var.b(1 + a2);
                    if (a2 >= 5) {
                        ui6.m(gf6Var2);
                        gf6Var2.w.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        kg6Var.a(true);
                        break;
                    } else {
                        qn6 qn6Var = mr6Var.C;
                        if (qn6Var == null) {
                            qn6Var = new qn6(mr6Var, ui6Var2, (byte) 1);
                            mr6Var.C = qn6Var;
                        }
                        qn6Var.b(0L);
                        break;
                    }
                }
            default:
                mr6Var.r0("invalid_consent_type");
                break;
        }
    }
}
