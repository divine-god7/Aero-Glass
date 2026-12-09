package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ag6 extends ds5 {
    private static final ag6 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private os5 zzf = ht5.s;
    private boolean zzg;
    private tg6 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        ag6 ag6Var = new ag6();
        zzl = ag6Var;
        ds5.o(ag6.class, ag6Var);
    }

    public static wf6 F() {
        return (wf6) zzl.j();
    }

    public final tg6 A() {
        tg6 tg6Var = this.zzh;
        return tg6Var == null ? tg6.C() : tg6Var;
    }

    public final boolean B() {
        return this.zzi;
    }

    public final boolean C() {
        return this.zzj;
    }

    public final boolean D() {
        return (this.zzb & 64) != 0;
    }

    public final boolean E() {
        return this.zzk;
    }

    public final /* synthetic */ void G(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final void H(int i, hg6 hg6Var) {
        os5 os5Var = this.zzf;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzf = os5Var;
        }
        os5Var.set(i, hg6Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", hg6.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new ag6();
        }
        if (i2 == 4) {
            return new wf6(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(ag6.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final String v() {
        return this.zze;
    }

    public final os5 w() {
        return this.zzf;
    }

    public final int x() {
        return this.zzf.size();
    }

    public final hg6 y(int i) {
        return (hg6) this.zzf.get(i);
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
