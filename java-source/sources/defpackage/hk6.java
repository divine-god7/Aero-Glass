package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hk6 extends ds5 {
    private static final hk6 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        hk6 hk6Var = new hk6();
        zzf = hk6Var;
        ds5.o(hk6.class, hk6Var);
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new hk6();
        }
        if (i2 == 4) {
            return new fk6(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(hk6.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final String u() {
        return this.zze;
    }

    public final /* synthetic */ void v(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void w(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
