package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rl6 extends ds5 {
    private static final rl6 zzh;
    private int zzb;
    private int zzd;
    private bp6 zze;
    private bp6 zzf;
    private boolean zzg;

    static {
        rl6 rl6Var = new rl6();
        zzh = rl6Var;
        ds5.o(rl6.class, rl6Var);
    }

    public static ol6 A() {
        return (ol6) zzh.j();
    }

    public final /* synthetic */ void B(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final /* synthetic */ void C(bp6 bp6Var) {
        this.zze = bp6Var;
        this.zzb |= 2;
    }

    public final /* synthetic */ void D(bp6 bp6Var) {
        Objects.requireNonNull(bp6Var);
        this.zzf = bp6Var;
        this.zzb |= 4;
    }

    public final /* synthetic */ void E(boolean z) {
        this.zzb |= 8;
        this.zzg = z;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new rl6();
        }
        if (i2 == 4) {
            return new ol6(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(rl6.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final bp6 v() {
        bp6 bp6Var = this.zze;
        return bp6Var == null ? bp6.C() : bp6Var;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final bp6 x() {
        bp6 bp6Var = this.zzf;
        return bp6Var == null ? bp6.C() : bp6Var;
    }

    public final boolean y() {
        return (this.zzb & 8) != 0;
    }

    public final boolean z() {
        return this.zzg;
    }
}
