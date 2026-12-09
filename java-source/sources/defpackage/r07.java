package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r07 extends ds5 {
    private static final r07 zzf;
    private int zzb;
    private h07 zzd;
    private k07 zze;

    static {
        r07 r07Var = new r07();
        zzf = r07Var;
        ds5.o(r07.class, r07Var);
    }

    public static r07 v(byte[] bArr, wr5 wr5Var) {
        return (r07) ds5.e(zzf, bArr, wr5Var);
    }

    public static p07 w() {
        return (p07) zzf.j();
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new r07();
        }
        if (i2 == 4) {
            return new p07(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(r07.class);
    }

    public final h07 t() {
        h07 h07Var = this.zzd;
        return h07Var == null ? h07.J() : h07Var;
    }

    public final k07 u() {
        k07 k07Var = this.zze;
        return k07Var == null ? k07.t() : k07Var;
    }

    public final /* synthetic */ void x(h07 h07Var) {
        this.zzd = h07Var;
        this.zzb |= 1;
    }
}
