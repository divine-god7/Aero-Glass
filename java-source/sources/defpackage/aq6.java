package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class aq6 extends ds5 {
    private static final aq6 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        aq6 aq6Var = new aq6();
        zzg = aq6Var;
        ds5.o(aq6.class, aq6Var);
    }

    public static kp6 u() {
        return (kp6) zzg.j();
    }

    public static aq6 v() {
        return zzg;
    }

    public final /* synthetic */ void A(int i) {
        this.zzf = i - 1;
        this.zzb |= 4;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", wq5.o, "zze", wq5.m, "zzf", wq5.n});
        }
        if (i2 == 3) {
            return new aq6();
        }
        if (i2 == 4) {
            return new kp6(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(aq6.class);
    }

    public final int t() {
        int b = x06.b(this.zze);
        if (b == 0) {
            return 1;
        }
        return b;
    }

    public final void w(int i) {
        this.zze = x06.c(i);
        this.zzb |= 2;
    }

    public final int x() {
        int i;
        int i2 = this.zzd;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final int y() {
        int i;
        int i2 = this.zzf;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i3 = 5;
                        if (i2 != 4) {
                            i = i2 != 5 ? 0 : 6;
                        }
                    }
                }
                i = i3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final /* synthetic */ void z(int i) {
        this.zzd = i - 1;
        this.zzb |= 1;
    }
}
