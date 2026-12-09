package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mm6 extends ds5 {
    private static final mm6 zzd;
    private os5 zzb = ht5.s;

    static {
        mm6 mm6Var = new mm6();
        zzd = mm6Var;
        ds5.o(mm6.class, mm6Var);
    }

    public static mm6 u() {
        return zzd;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", fm6.class});
        }
        if (i2 == 3) {
            return new mm6();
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
        return ds5.m(mm6.class);
    }

    public final List t() {
        return this.zzb;
    }
}
