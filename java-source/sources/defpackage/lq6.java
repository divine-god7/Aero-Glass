package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lq6 extends ds5 {
    private static final lq6 zzd;
    private os5 zzb = ht5.s;

    static {
        lq6 lq6Var = new lq6();
        zzd = lq6Var;
        ds5.o(lq6.class, lq6Var);
    }

    public static lq6 v() {
        return zzd;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", rq6.class});
        }
        if (i2 == 3) {
            return new lq6();
        }
        if (i2 == 4) {
            return new lg6(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(lq6.class);
    }

    public final List t() {
        return this.zzb;
    }

    public final int u() {
        return this.zzb.size();
    }
}
