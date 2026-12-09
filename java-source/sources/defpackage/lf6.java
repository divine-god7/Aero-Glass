package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lf6 extends ds5 {
    private static final lf6 zzi;
    private int zzb;
    private boolean zze;
    private long zzg;
    private long zzh;
    private String zzd = "";
    private String zzf = "";

    static {
        lf6 lf6Var = new lf6();
        zzi = lf6Var;
        ds5.o(lf6.class, lf6Var);
    }

    public static hf6 t() {
        return (hf6) zzi.j();
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဂ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new lf6();
        }
        if (i2 == 4) {
            return new hf6(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(lf6.class);
    }

    public final /* synthetic */ void u(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void v() {
        this.zzb |= 2;
        this.zze = true;
    }

    public final /* synthetic */ void w(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void x(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    public final /* synthetic */ void y(long j) {
        this.zzb |= 16;
        this.zzh = j;
    }
}
