package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oj6 extends ds5 {
    private static final oj6 zzv;
    private int zzb;
    private long zzd;
    private String zze = "";
    private int zzf;
    private os5 zzg;
    private os5 zzh;
    private os5 zzi;
    private String zzj;
    private boolean zzk;
    private os5 zzl;
    private os5 zzm;
    private String zzn;
    private String zzo;
    private yi6 zzp;
    private yj6 zzq;
    private mk6 zzr;
    private dk6 zzs;
    private tj6 zzt;
    private js5 zzu;

    static {
        oj6 oj6Var = new oj6();
        zzv = oj6Var;
        ds5.o(oj6.class, oj6Var);
    }

    public oj6() {
        ht5 ht5Var = ht5.s;
        this.zzg = ht5Var;
        this.zzh = ht5Var;
        this.zzi = ht5Var;
        this.zzj = "";
        this.zzl = ht5Var;
        this.zzm = ht5Var;
        this.zzn = "";
        this.zzo = "";
        this.zzu = es5.s;
    }

    public static mj6 M() {
        return (mj6) zzv.j();
    }

    public static oj6 N() {
        return zzv;
    }

    public final int A() {
        return this.zzh.size();
    }

    public final ij6 B(int i) {
        return (ij6) this.zzh.get(i);
    }

    public final List C() {
        return this.zzi;
    }

    public final List D() {
        return this.zzl;
    }

    public final int E() {
        return this.zzl.size();
    }

    public final os5 F() {
        return this.zzm;
    }

    public final String G() {
        return this.zzn;
    }

    public final boolean H() {
        return (this.zzb & 128) != 0;
    }

    public final yi6 I() {
        yi6 yi6Var = this.zzp;
        return yi6Var == null ? yi6.z() : yi6Var;
    }

    public final boolean J() {
        return (this.zzb & 512) != 0;
    }

    public final mk6 K() {
        mk6 mk6Var = this.zzr;
        return mk6Var == null ? mk6.v() : mk6Var;
    }

    public final js5 L() {
        return this.zzu;
    }

    public final void O(int i, hk6 hk6Var) {
        os5 os5Var = this.zzg;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzg = os5Var;
        }
        os5Var.set(i, hk6Var);
    }

    public final void P(int i, ij6 ij6Var) {
        os5 os5Var = this.zzh;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzh = os5Var;
        }
        os5Var.set(i, ij6Var);
    }

    public final void Q() {
        this.zzi = ht5.s;
    }

    public final void R() {
        this.zzl = ht5.s;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzv, "\u0004\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0006\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b\u0014+", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", hk6.class, "zzh", ij6.class, "zzi", sf6.class, "zzj", "zzk", "zzl", xq6.class, "zzm", dj6.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i2 == 3) {
            return new oj6();
        }
        if (i2 == 4) {
            return new mj6(zzv);
        }
        if (i2 == 5) {
            return zzv;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(oj6.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final long u() {
        return this.zzd;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final String w() {
        return this.zze;
    }

    public final os5 x() {
        return this.zzg;
    }

    public final int y() {
        return this.zzg.size();
    }

    public final hk6 z(int i) {
        return (hk6) this.zzg.get(i);
    }
}
