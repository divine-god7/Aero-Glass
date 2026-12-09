package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class us6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ k57 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ hv6 r;
    public final /* synthetic */ g1 s;

    public us6(hv6 hv6Var, k57 k57Var, boolean z, at5 at5Var) {
        this.o = (byte) 2;
        this.p = k57Var;
        this.q = z;
        this.s = at5Var;
        Objects.requireNonNull(hv6Var);
        this.r = hv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        g1 g1Var = this.s;
        boolean z = this.q;
        k57 k57Var = this.p;
        hv6 hv6Var = this.r;
        switch (b) {
            case u42.s /* 0 */:
                hd6 hd6Var = hv6Var.r;
                if (hd6Var != null) {
                    hv6Var.l0(hd6Var, z ? null : (ky6) g1Var, k57Var);
                    hv6Var.f0();
                    break;
                } else {
                    gf6 gf6Var = ((ui6) hv6Var.o).t;
                    ui6.m(gf6Var);
                    gf6Var.t.a("Discarding data. Failed to set user property");
                    break;
                }
            case 1:
                hd6 hd6Var2 = hv6Var.r;
                if (hd6Var2 != null) {
                    hv6Var.l0(hd6Var2, z ? null : (ey5) g1Var, k57Var);
                    hv6Var.f0();
                    break;
                } else {
                    gf6 gf6Var2 = ((ui6) hv6Var.o).t;
                    ui6.m(gf6Var2);
                    gf6Var2.t.a("Discarding data. Failed to send event to service");
                    break;
                }
            default:
                hd6 hd6Var3 = hv6Var.r;
                if (hd6Var3 != null) {
                    hv6Var.l0(hd6Var3, z ? null : (at5) g1Var, k57Var);
                    hv6Var.f0();
                    break;
                } else {
                    gf6 gf6Var3 = ((ui6) hv6Var.o).t;
                    ui6.m(gf6Var3);
                    gf6Var3.t.a("Discarding data. Failed to send conditional user property to service");
                    break;
                }
        }
    }

    public /* synthetic */ us6(hv6 hv6Var, k57 k57Var, boolean z, g1 g1Var, byte b) {
        this.o = b;
        this.p = k57Var;
        this.q = z;
        this.s = g1Var;
        this.r = hv6Var;
    }
}
