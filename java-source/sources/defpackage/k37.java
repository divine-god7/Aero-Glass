package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k37 extends ds5 {
    private static final k37 zzd;
    private os5 zzb = ht5.s;

    static {
        k37 k37Var = new k37();
        zzd = k37Var;
        ds5.o(k37.class, k37Var);
    }

    public static k37 u(byte[] bArr, wr5 wr5Var) {
        return (k37) ds5.e(zzd, bArr, wr5Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new k37();
        }
        if (i2 == 4) {
            return new lg6(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(k37.class);
    }

    public final List t() {
        return this.zzb;
    }
}
