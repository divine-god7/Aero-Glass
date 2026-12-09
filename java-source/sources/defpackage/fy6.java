package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fy6 extends ds5 {
    private static final fy6 zzk;
    private int zzb;
    private String zzd = "";
    private ir5 zze = ir5.p;
    private String zzf = "";
    private os5 zzg;
    private os5 zzh;
    private boolean zzi;
    private long zzj;

    static {
        fy6 fy6Var = new fy6();
        zzk = fy6Var;
        ds5.o(fy6.class, fy6Var);
    }

    public fy6() {
        ht5 ht5Var = ht5.s;
        this.zzg = ht5Var;
        this.zzh = ht5Var;
    }

    public static cy6 z() {
        return (cy6) zzk.j();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void B(hr5 hr5Var) {
        Objects.requireNonNull(hr5Var);
        this.zzb |= 2;
        this.zze = hr5Var;
    }

    public final /* synthetic */ void C(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    public final void D(ly6 ly6Var) {
        os5 os5Var = this.zzg;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzg = os5Var;
        }
        os5Var.add(ly6Var);
    }

    public final void E(String str) {
        Objects.requireNonNull(str);
        os5 os5Var = this.zzh;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzh = os5Var;
        }
        os5Var.add(str);
    }

    public final /* synthetic */ void F(boolean z) {
        this.zzb |= 8;
        this.zzi = z;
    }

    public final /* synthetic */ void G(long j) {
        this.zzb |= 16;
        this.zzj = j;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzk, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"zzb", "zzf", "zzd", "zze", "zzg", ly6.class, "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new fy6();
        }
        if (i2 == 4) {
            return new cy6(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(fy6.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final ir5 v() {
        return this.zze;
    }

    public final String w() {
        return this.zzf;
    }

    public final os5 x() {
        return this.zzg;
    }

    public final long y() {
        return this.zzj;
    }
}
