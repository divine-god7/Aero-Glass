package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ah6 extends ds5 {
    private static final ah6 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private hg6 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        ah6 ah6Var = new ah6();
        zzj = ah6Var;
        ds5.o(ah6.class, ah6Var);
    }

    public static wg6 B() {
        return (wg6) zzj.j();
    }

    public final boolean A() {
        return this.zzi;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ah6();
        }
        if (i2 == 4) {
            return new wg6(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(ah6.class);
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

    public final hg6 w() {
        hg6 hg6Var = this.zzf;
        return hg6Var == null ? hg6.B() : hg6Var;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final boolean y() {
        return this.zzh;
    }

    public final boolean z() {
        return (this.zzb & 32) != 0;
    }
}
