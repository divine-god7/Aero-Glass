package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class go6 extends ds5 {
    private static final go6 zzh;
    private int zzb;
    private os5 zzd = ht5.s;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        go6 go6Var = new go6();
        zzh = go6Var;
        ds5.o(go6.class, go6Var);
    }

    public static bo6 A() {
        return (bo6) zzh.j();
    }

    public static bo6 B(go6 go6Var) {
        bs5 j = zzh.j();
        j.f(go6Var);
        return (bo6) j;
    }

    public final /* synthetic */ void C(int i, no6 no6Var) {
        I();
        this.zzd.set(i, no6Var);
    }

    public final /* synthetic */ void D(no6 no6Var) {
        I();
        this.zzd.add(no6Var);
    }

    public final void E(ArrayList arrayList) {
        I();
        bs5.b(arrayList, this.zzd);
    }

    public final void F() {
        this.zzd = ht5.s;
    }

    public final /* synthetic */ void G(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void H(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void I() {
        os5 os5Var = this.zzd;
        if (((cr5) os5Var).o) {
            return;
        }
        this.zzd = x06.f(os5Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", no6.class, "zze", "zzf", "zzg", wq5.k});
        }
        if (i2 == 3) {
            return new go6();
        }
        if (i2 == 4) {
            return new bo6(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(go6.class);
    }

    public final List t() {
        return this.zzd;
    }

    public final int u() {
        return this.zzd.size();
    }

    public final no6 v(int i) {
        return (no6) this.zzd.get(i);
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final String x() {
        return this.zze;
    }

    public final boolean y() {
        return (this.zzb & 2) != 0;
    }

    public final String z() {
        return this.zzf;
    }
}
