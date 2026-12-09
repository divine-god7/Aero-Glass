package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yi6 extends ds5 {
    private static final yi6 zzi;
    private int zzb;
    private os5 zzd;
    private os5 zze;
    private os5 zzf;
    private boolean zzg;
    private os5 zzh;

    static {
        yi6 yi6Var = new yi6();
        zzi = yi6Var;
        ds5.o(yi6.class, yi6Var);
    }

    public yi6() {
        ht5 ht5Var = ht5.s;
        this.zzd = ht5Var;
        this.zze = ht5Var;
        this.zzf = ht5Var;
        this.zzh = ht5Var;
    }

    public static yi6 z() {
        return zzi;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", th6.class, "zze", di6.class, "zzf", ri6.class, "zzg", "zzh", th6.class});
        }
        if (i2 == 3) {
            return new yi6();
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
        return ds5.m(yi6.class);
    }

    public final List t() {
        return this.zzd;
    }

    public final List u() {
        return this.zze;
    }

    public final List v() {
        return this.zzf;
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final os5 y() {
        return this.zzh;
    }
}
