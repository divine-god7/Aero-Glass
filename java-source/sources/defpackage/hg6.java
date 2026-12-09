package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hg6 extends ds5 {
    private static final hg6 zzh;
    private int zzb;
    private lh6 zzd;
    private tg6 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        hg6 hg6Var = new hg6();
        zzh = hg6Var;
        ds5.o(hg6.class, hg6Var);
    }

    public static hg6 B() {
        return zzh;
    }

    public final String A() {
        return this.zzg;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new hg6();
        }
        if (i2 == 4) {
            return new dg6(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(hg6.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final lh6 u() {
        lh6 lh6Var = this.zzd;
        return lh6Var == null ? lh6.A() : lh6Var;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final tg6 w() {
        tg6 tg6Var = this.zze;
        return tg6Var == null ? tg6.C() : tg6Var;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final boolean y() {
        return this.zzf;
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
