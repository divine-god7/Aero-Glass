package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yx6 extends ds5 {
    private static final yx6 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        yx6 yx6Var = new yx6();
        zzf = yx6Var;
        ds5.o(yx6.class, yx6Var);
    }

    public static vx6 t() {
        return (vx6) zzf.j();
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new yx6();
        }
        if (i2 == 4) {
            return new vx6(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(yx6.class);
    }

    public final /* synthetic */ void u(int i) {
        this.zzd = i - 2;
        this.zzb |= 1;
    }

    public final void v(int i) {
        if (i != 1) {
            this.zze = i - 2;
            this.zzb |= 2;
        } else {
            byte[] bArr = ms5.a;
            kp.q("Can't get the number of an unknown enum value.");
        }
    }
}
