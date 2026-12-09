package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s37 extends ds5 {
    private static final s37 zzk;
    private int zzb;
    private boolean zze;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private String zzd = "";
    private os5 zzf = ht5.s;

    static {
        s37 s37Var = new s37();
        zzk = s37Var;
        ds5.o(s37.class, s37Var);
    }

    public static s37 v(InputStream inputStream, wr5 wr5Var) {
        ds5 d = ds5.d(zzk, lr5.h(inputStream), wr5Var);
        ds5.r(d);
        return (s37) d;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003\u001a\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0005\u0007ဇ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", wq5.b, "zzh", "zzj", "zzi"});
        }
        if (i2 == 3) {
            return new s37();
        }
        if (i2 == 4) {
            return new lg6(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(s37.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final boolean u() {
        return this.zze;
    }
}
