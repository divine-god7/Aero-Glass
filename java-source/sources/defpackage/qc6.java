package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qc6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public qc6(ld6 ld6Var, Bundle bundle, nc6 nc6Var, nc6 nc6Var2, long j) {
        this.o = (byte) 0;
        this.q = bundle;
        this.r = nc6Var;
        this.s = nc6Var2;
        this.p = j;
        Objects.requireNonNull(ld6Var);
        this.t = ld6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ib6 ib6Var;
        byte b = this.o;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                ld6 ld6Var = (ld6) obj4;
                Bundle bundle = (Bundle) obj3;
                nc6 nc6Var = (nc6) obj2;
                nc6 nc6Var2 = (nc6) obj;
                ld6Var.getClass();
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                ui6 ui6Var = (ui6) ld6Var.o;
                aw5 aw5Var = ui6Var.r;
                mr6 mr6Var = ui6Var.A;
                tc6 tc6Var = xc6.S0;
                if (aw5Var.b0(null, tc6Var)) {
                    ui6.l(mr6Var);
                    ib6Var = mr6Var.s0();
                } else {
                    ib6Var = ib6.n;
                }
                ib6 ib6Var2 = ib6Var;
                vy6 vy6Var = ui6Var.w;
                ui6.k(vy6Var);
                Bundle e0 = vy6Var.e0(null, "screen_view", bundle, null, false, ib6Var2);
                if (ui6Var.r.b0(null, tc6Var)) {
                    ui6.l(mr6Var);
                    mr6Var.s0().t();
                }
                ld6Var.Z(nc6Var, nc6Var2, this.p, true, e0);
                break;
            case 1:
                String str = (String) obj2;
                xx6 xx6Var = ((ul6) obj4).d;
                String str2 = (String) obj3;
                if (str2 != null) {
                    nc6 nc6Var3 = new nc6((String) obj, str2, this.p, false, 0L, 0L);
                    xx6Var.e().G();
                    String str3 = xx6Var.V;
                    if (str3 != null) {
                        str3.equals(str);
                    }
                    xx6Var.V = str;
                    xx6Var.U = nc6Var3;
                    break;
                } else {
                    xx6Var.e().G();
                    String str4 = xx6Var.V;
                    if (str4 == null || str4.equals(str)) {
                        xx6Var.V = str;
                        xx6Var.U = null;
                        break;
                    }
                }
                break;
            default:
                Object obj5 = this.s;
                ((mr6) obj4).g0(this.p, obj5, (String) obj3, (String) obj2);
                break;
        }
    }

    public /* synthetic */ qc6(Object obj, String str, String str2, Object obj2, long j, byte b) {
        this.o = b;
        this.q = str;
        this.r = str2;
        this.s = obj2;
        this.p = j;
        this.t = obj;
    }
}
