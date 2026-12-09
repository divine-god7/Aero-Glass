package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class th6 extends ds5 {
    private static final th6 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        th6 th6Var = new th6();
        zzg = th6Var;
        ds5.o(th6.class, th6Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", wq5.f, "zze", wq5.e, "zzf", wq5.g});
        }
        if (i2 == 3) {
            return new th6();
        }
        if (i2 == 4) {
            return new lg6(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(th6.class);
    }

    public final int t() {
        int g = yr6.g(this.zzd);
        if (g == 0) {
            return 1;
        }
        return g;
    }

    public final int u() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
