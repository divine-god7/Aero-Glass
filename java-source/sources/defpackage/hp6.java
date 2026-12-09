package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hp6 extends ds5 {
    private static final hp6 zzf;
    private int zzb;
    private int zzd;
    private ns5 zze = us5.s;

    static {
        hp6 hp6Var = new hp6();
        zzf = hp6Var;
        ds5.o(hp6.class, hp6Var);
    }

    public static ep6 y() {
        return (ep6) zzf.j();
    }

    public final void A(List list) {
        List list2 = this.zze;
        boolean z = ((cr5) list2).o;
        List list3 = list2;
        if (!z) {
            int size = list2.size();
            us5 m = ((us5) list2).m(size + size);
            this.zze = m;
            list3 = m;
        }
        bs5.b(list, list3);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new hp6();
        }
        if (i2 == 4) {
            return new ep6(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(hp6.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final List v() {
        return this.zze;
    }

    public final int w() {
        return this.zze.size();
    }

    public final long x(int i) {
        return ((us5) this.zze).d(i);
    }

    public final /* synthetic */ void z(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }
}
