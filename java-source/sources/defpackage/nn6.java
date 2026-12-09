package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nn6 extends ds5 {
    private static final nn6 zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private os5 zzi = ht5.s;

    static {
        nn6 nn6Var = new nn6();
        zzj = nn6Var;
        ds5.o(nn6.class, nn6Var);
    }

    public static jn6 F() {
        return (jn6) zzj.j();
    }

    public final float A() {
        return this.zzg;
    }

    public final boolean B() {
        return (this.zzb & 16) != 0;
    }

    public final double C() {
        return this.zzh;
    }

    public final List D() {
        return this.zzi;
    }

    public final int E() {
        return this.zzi.size();
    }

    public final /* synthetic */ void G(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void H(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void I() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    public final /* synthetic */ void J(long j) {
        this.zzb |= 4;
        this.zzf = j;
    }

    public final /* synthetic */ void K() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    public final /* synthetic */ void L(double d) {
        this.zzb |= 16;
        this.zzh = d;
    }

    public final /* synthetic */ void M() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    public final void N(nn6 nn6Var) {
        os5 os5Var = this.zzi;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzi = os5Var;
        }
        os5Var.add(nn6Var);
    }

    public final void O(ArrayList arrayList) {
        os5 os5Var = this.zzi;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzi = os5Var;
        }
        bs5.b(arrayList, os5Var);
    }

    public final void P() {
        this.zzi = ht5.s;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", nn6.class});
        }
        if (i2 == 3) {
            return new nn6();
        }
        if (i2 == 4) {
            return new jn6(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(nn6.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final String u() {
        return this.zzd;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final String w() {
        return this.zze;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final long y() {
        return this.zzf;
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
