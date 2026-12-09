package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class di6 extends ds5 {
    private static final di6 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        di6 di6Var = new di6();
        zzf = di6Var;
        ds5.o(di6.class, di6Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            wq5 wq5Var = wq5.f;
            return new it5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", wq5Var, "zze", wq5Var});
        }
        if (i2 == 3) {
            return new di6();
        }
        if (i2 == 4) {
            return new lg6(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(di6.class);
    }

    public final int t() {
        int g = yr6.g(this.zzd);
        if (g == 0) {
            return 1;
        }
        return g;
    }

    public final int u() {
        int g = yr6.g(this.zze);
        if (g == 0) {
            return 1;
        }
        return g;
    }
}
