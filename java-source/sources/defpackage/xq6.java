package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xq6 extends ds5 {
    private static final xq6 zzf;
    private int zzb;
    private os5 zzd = ht5.s;
    private lq6 zze;

    static {
        xq6 xq6Var = new xq6();
        zzf = xq6Var;
        ds5.o(xq6.class, xq6Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", gr6.class, "zze"});
        }
        if (i2 == 3) {
            return new xq6();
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
        return ds5.m(xq6.class);
    }

    public final List t() {
        return this.zzd;
    }

    public final lq6 u() {
        lq6 lq6Var = this.zze;
        return lq6Var == null ? lq6.v() : lq6Var;
    }
}
