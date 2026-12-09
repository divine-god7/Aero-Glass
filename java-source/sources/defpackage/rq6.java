package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rq6 extends ds5 {
    private static final rq6 zzf;
    private int zzb;
    private String zzd = "";
    private os5 zze = ht5.s;

    static {
        rq6 rq6Var = new rq6();
        zzf = rq6Var;
        ds5.o(rq6.class, rq6Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", gr6.class});
        }
        if (i2 == 3) {
            return new rq6();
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
        return ds5.m(rq6.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final List u() {
        return this.zze;
    }
}
