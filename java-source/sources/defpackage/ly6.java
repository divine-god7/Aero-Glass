package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ly6 extends ds5 {
    private static final ly6 zzg;
    private int zzb;
    private Object zze;
    private int zzd = 0;
    private String zzf = "";

    static {
        ly6 ly6Var = new ly6();
        zzg = ly6Var;
        ds5.o(ly6.class, ly6Var);
    }

    public static ly6 A() {
        return zzg;
    }

    public static iy6 z() {
        return (iy6) zzg.j();
    }

    public final /* synthetic */ void B(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void C(long j) {
        this.zzd = 1;
        this.zze = Long.valueOf(j);
    }

    public final /* synthetic */ void D(boolean z) {
        this.zzd = 2;
        this.zze = Boolean.valueOf(z);
    }

    public final /* synthetic */ void E(double d) {
        this.zzd = 3;
        this.zze = Double.valueOf(d);
    }

    public final /* synthetic */ void F(String str) {
        Objects.requireNonNull(str);
        this.zzd = 4;
        this.zze = str;
    }

    public final /* synthetic */ void G(hr5 hr5Var) {
        Objects.requireNonNull(hr5Var);
        this.zzd = 5;
        this.zze = hr5Var;
    }

    public final int H() {
        int i = this.zzd;
        if (i == 0) {
            return 6;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i2;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzg, "\u0004\u0006\u0001\u0001\u0001\n\u0006\u0000\u0000\u0000\u00018\u0000\u0002:\u0000\u00033\u0000\u0004;\u0000\u0005=\u0000\nဈ\u0000", new Object[]{"zze", "zzd", "zzb", "zzf"});
        }
        if (i2 == 3) {
            return new ly6();
        }
        if (i2 == 4) {
            return new iy6(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(ly6.class);
    }

    public final String t() {
        return this.zzf;
    }

    public final long u() {
        if (this.zzd == 1) {
            return ((Long) this.zze).longValue();
        }
        return 0L;
    }

    public final boolean v() {
        if (this.zzd == 2) {
            return ((Boolean) this.zze).booleanValue();
        }
        return false;
    }

    public final double w() {
        if (this.zzd == 3) {
            return ((Double) this.zze).doubleValue();
        }
        return 0.0d;
    }

    public final String x() {
        return this.zzd == 4 ? (String) this.zze : "";
    }

    public final ir5 y() {
        return this.zzd == 5 ? (ir5) this.zze : ir5.p;
    }
}
