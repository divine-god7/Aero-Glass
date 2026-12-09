package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ay6 extends ds5 {
    private static final ay6 zzg;
    private int zzb;
    private yx6 zze;
    private String zzd = "";
    private String zzf = "";

    static {
        ay6 ay6Var = new ay6();
        zzg = ay6Var;
        ds5.o(ay6.class, ay6Var);
    }

    public static tx6 u() {
        return (tx6) zzg.j();
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ay6();
        }
        if (i2 == 4) {
            return new tx6(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(ay6.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final /* synthetic */ void v(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void w(yx6 yx6Var) {
        this.zze = yx6Var;
        this.zzb |= 2;
    }

    public final /* synthetic */ void x(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }
}
