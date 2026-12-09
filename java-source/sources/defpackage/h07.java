package defpackage;

import java.io.FileInputStream;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h07 extends ds5 {
    private static final ks5 zzk = new hb6((byte) 5);
    private static final h07 zzq;
    private int zzb;
    private boolean zze;
    private long zzg;
    private os5 zzh;
    private os5 zzi;
    private js5 zzj;
    private n07 zzl;
    private boolean zzm;
    private boolean zzn;
    private c07 zzo;
    private boolean zzp;
    private ir5 zzd = ir5.p;
    private String zzf = "";

    static {
        h07 h07Var = new h07();
        zzq = h07Var;
        ds5.o(h07.class, h07Var);
    }

    public h07() {
        ht5 ht5Var = ht5.s;
        this.zzh = ht5Var;
        this.zzi = ht5Var;
        this.zzj = es5.s;
    }

    public static h07 H(FileInputStream fileInputStream, wr5 wr5Var) {
        ds5 d = ds5.d(zzq, lr5.h(fileInputStream), wr5Var);
        ds5.r(d);
        return (h07) d;
    }

    public static f07 I() {
        return (f07) zzq.j();
    }

    public static h07 J() {
        return zzq;
    }

    public final ls5 A() {
        return new ls5(this.zzj, zzk);
    }

    public final boolean B() {
        return (this.zzb & 16) != 0;
    }

    public final n07 C() {
        n07 n07Var = this.zzl;
        return n07Var == null ? n07.v() : n07Var;
    }

    public final boolean D() {
        return this.zzm;
    }

    public final boolean E() {
        return this.zzn;
    }

    public final c07 F() {
        c07 c07Var = this.zzo;
        return c07Var == null ? c07.t() : c07Var;
    }

    public final boolean G() {
        return this.zzp;
    }

    public final /* synthetic */ void K(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzq, "\u0004\f\u0000\u0001\u0001\r\f\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001a\u0006\u001a\u0007ࠬ\bဉ\u0004\nဇ\u0005\u000bဇ\u0006\fဉ\u0007\rဇ\b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", wq5.b, "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i2 == 3) {
            return new h07();
        }
        if (i2 == 4) {
            return new f07(zzq);
        }
        if (i2 == 5) {
            return zzq;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(h07.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final ir5 u() {
        return this.zzd;
    }

    public final boolean v() {
        return this.zze;
    }

    public final String w() {
        return this.zzf;
    }

    public final long x() {
        return this.zzg;
    }

    public final os5 y() {
        return this.zzh;
    }

    public final List z() {
        return this.zzi;
    }
}
