package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n07 extends ds5 {
    private static final n07 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        n07 n07Var = new n07();
        zzf = n07Var;
        ds5.o(n07.class, n07Var);
    }

    public static n07 v() {
        return zzf;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new n07();
        }
        if (i2 == 4) {
            return new lg6(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(n07.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final long u() {
        return this.zze;
    }
}
