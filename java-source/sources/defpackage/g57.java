package defpackage;

import java.io.FileInputStream;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g57 extends ds5 {
    private static final g57 zzi;
    private int zzb;
    private long zzg;
    private String zzd = "";
    private ir5 zze = ir5.p;
    private String zzf = "";
    private os5 zzh = ht5.s;

    static {
        g57 g57Var = new g57();
        zzi = g57Var;
        ds5.o(g57.class, g57Var);
    }

    public static f57 A() {
        return (f57) zzi.j();
    }

    public static g57 B() {
        return zzi;
    }

    public static g57 z(FileInputStream fileInputStream, wr5 wr5Var) {
        ds5 d = ds5.d(zzi, lr5.h(fileInputStream), wr5Var);
        ds5.r(d);
        return (g57) d;
    }

    public final /* synthetic */ void C(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void D(ir5 ir5Var) {
        Objects.requireNonNull(ir5Var);
        this.zzb |= 2;
        this.zze = ir5Var;
    }

    public final /* synthetic */ void E(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void F(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    public final void G(j57 j57Var) {
        os5 os5Var = this.zzh;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzh = os5Var;
        }
        os5Var.add(j57Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", j57.class});
        }
        if (i2 == 3) {
            return new g57();
        }
        if (i2 == 4) {
            return new f57(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(g57.class);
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

    public final os5 x() {
        return this.zzh;
    }

    public final int y() {
        return this.zzh.size();
    }
}
