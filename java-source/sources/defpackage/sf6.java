package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sf6 extends ds5 {
    private static final sf6 zzi;
    private int zzb;
    private int zzd;
    private os5 zze;
    private os5 zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        sf6 sf6Var = new sf6();
        zzi = sf6Var;
        ds5.o(sf6.class, sf6Var);
    }

    public sf6() {
        ht5 ht5Var = ht5.s;
        this.zze = ht5Var;
        this.zzf = ht5Var;
    }

    public final ag6 A(int i) {
        return (ag6) this.zzf.get(i);
    }

    public final void B(int i, ah6 ah6Var) {
        os5 os5Var = this.zze;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zze = os5Var;
        }
        os5Var.set(i, ah6Var);
    }

    public final void C(int i, ag6 ag6Var) {
        os5 os5Var = this.zzf;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzf = os5Var;
        }
        os5Var.set(i, ag6Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", ah6.class, "zzf", ag6.class, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new sf6();
        }
        if (i2 == 4) {
            return new pf6(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(sf6.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final List v() {
        return this.zze;
    }

    public final int w() {
        return this.zze.size();
    }

    public final ah6 x(int i) {
        return (ah6) this.zze.get(i);
    }

    public final os5 y() {
        return this.zzf;
    }

    public final int z() {
        return this.zzf.size();
    }
}
