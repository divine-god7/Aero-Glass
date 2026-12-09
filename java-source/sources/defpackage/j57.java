package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j57 extends ds5 {
    private static final j57 zzg;
    private int zzb;
    private Object zze;
    private int zzd = 0;
    private String zzf = "";

    static {
        j57 j57Var = new j57();
        zzg = j57Var;
        ds5.o(j57.class, j57Var);
    }

    public static h57 z() {
        return (h57) zzg.j();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void B(long j) {
        this.zzd = 2;
        this.zze = Long.valueOf(j);
    }

    public final /* synthetic */ void C(boolean z) {
        this.zzd = 3;
        this.zze = Boolean.valueOf(z);
    }

    public final /* synthetic */ void D(double d) {
        this.zzd = 4;
        this.zze = Double.valueOf(d);
    }

    public final /* synthetic */ void E(String str) {
        Objects.requireNonNull(str);
        this.zzd = 5;
        this.zze = str;
    }

    public final /* synthetic */ void F(ir5 ir5Var) {
        Objects.requireNonNull(ir5Var);
        this.zzd = 6;
        this.zze = ir5Var;
    }

    public final int G() {
        int i = this.zzd;
        if (i == 0) {
            return 6;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        if (i != 5) {
            return i != 6 ? 0 : 5;
        }
        return 4;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzg, "\u0004\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u00025\u0000\u0003:\u0000\u00043\u0000\u0005;\u0000\u0006=\u0000", new Object[]{"zze", "zzd", "zzb", "zzf"});
        }
        if (i2 == 3) {
            return new j57();
        }
        if (i2 == 4) {
            return new h57(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(j57.class);
    }

    public final String t() {
        return this.zzf;
    }

    public final long u() {
        if (this.zzd == 2) {
            return ((Long) this.zze).longValue();
        }
        return 0L;
    }

    public final boolean v() {
        if (this.zzd == 3) {
            return ((Boolean) this.zze).booleanValue();
        }
        return false;
    }

    public final double w() {
        if (this.zzd == 4) {
            return ((Double) this.zze).doubleValue();
        }
        return 0.0d;
    }

    public final String x() {
        return this.zzd == 5 ? (String) this.zze : "";
    }

    public final ir5 y() {
        return this.zzd == 6 ? (ir5) this.zze : ir5.p;
    }
}
