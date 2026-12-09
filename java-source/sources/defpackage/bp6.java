package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bp6 extends ds5 {
    private static final bp6 zzg;
    private ns5 zzb;
    private ns5 zzd;
    private os5 zze;
    private os5 zzf;

    static {
        bp6 bp6Var = new bp6();
        zzg = bp6Var;
        ds5.o(bp6.class, bp6Var);
    }

    public bp6() {
        us5 us5Var = us5.s;
        this.zzb = us5Var;
        this.zzd = us5Var;
        ht5 ht5Var = ht5.s;
        this.zze = ht5Var;
        this.zzf = ht5Var;
    }

    public static yo6 B() {
        return (yo6) zzg.j();
    }

    public static bp6 C() {
        return zzg;
    }

    public final int A() {
        return this.zzf.size();
    }

    public final void D(Iterable iterable) {
        List list = this.zzb;
        boolean z = ((cr5) list).o;
        List list2 = list;
        if (!z) {
            int size = list.size();
            us5 m = ((us5) list).m(size + size);
            this.zzb = m;
            list2 = m;
        }
        bs5.b(iterable, list2);
    }

    public final void E() {
        this.zzb = us5.s;
    }

    public final void F(List list) {
        List list2 = this.zzd;
        boolean z = ((cr5) list2).o;
        List list3 = list2;
        if (!z) {
            int size = list2.size();
            us5 m = ((us5) list2).m(size + size);
            this.zzd = m;
            list3 = m;
        }
        bs5.b(list, list3);
    }

    public final void G() {
        this.zzd = us5.s;
    }

    public final void H(ArrayList arrayList) {
        os5 os5Var = this.zze;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zze = os5Var;
        }
        bs5.b(arrayList, os5Var);
    }

    public final void I() {
        this.zze = ht5.s;
    }

    public final void J(Iterable iterable) {
        os5 os5Var = this.zzf;
        if (!((cr5) os5Var).o) {
            os5Var = x06.f(os5Var);
            this.zzf = os5Var;
        }
        bs5.b(iterable, os5Var);
    }

    public final void K() {
        this.zzf = ht5.s;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", tm6.class, "zzf", hp6.class});
        }
        if (i2 == 3) {
            return new bp6();
        }
        if (i2 == 4) {
            return new yo6(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(bp6.class);
    }

    public final List t() {
        return this.zzb;
    }

    public final int u() {
        return this.zzb.size();
    }

    public final List v() {
        return this.zzd;
    }

    public final int w() {
        return this.zzd.size();
    }

    public final os5 x() {
        return this.zze;
    }

    public final int y() {
        return this.zze.size();
    }

    public final List z() {
        return this.zzf;
    }
}
