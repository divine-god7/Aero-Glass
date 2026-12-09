package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zy6 extends ds5 {
    private static final zy6 zzi;
    private int zzb;
    private long zzg;
    private ws5 zzh = ws5.p;
    private String zzd = "";
    private ir5 zze = ir5.p;
    private String zzf = "";

    static {
        zy6 zy6Var = new zy6();
        zzi = zy6Var;
        ds5.o(zy6.class, zy6Var);
    }

    public static zy6 A() {
        return zzi;
    }

    public static zy6 z(lr5 lr5Var, wr5 wr5Var) {
        ds5 d = ds5.d(zzi, lr5Var, wr5Var);
        ds5.r(d);
        return (zy6) d;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u00052", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", new vs5(wt5.q, wt5.s, ly6.A())});
        }
        if (i2 == 3) {
            return new zy6();
        }
        if (i2 == 4) {
            return new lg6(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(zy6.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final ir5 u() {
        return this.zze;
    }

    public final String v() {
        return this.zzf;
    }

    public final long w() {
        return this.zzg;
    }

    public final int x() {
        return this.zzh.size();
    }

    public final Map y() {
        return Collections.unmodifiableMap(this.zzh);
    }
}
