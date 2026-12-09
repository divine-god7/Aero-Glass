package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lh6 extends ds5 {
    private static final lh6 zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private os5 zzg = ht5.s;

    static {
        lh6 lh6Var = new lh6();
        zzh = lh6Var;
        ds5.o(lh6.class, lh6Var);
    }

    public static lh6 A() {
        return zzh;
    }

    public final int B() {
        int i;
        switch (this.zzd) {
            case u42.s /* 0 */:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                i = 3;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                i = 4;
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 7;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    @Override // defpackage.ds5
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new it5(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", wq5.d, "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new lh6();
        }
        if (i2 == 4) {
            return new lg6(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return ds5.m(lh6.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final String v() {
        return this.zze;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final boolean x() {
        return this.zzf;
    }

    public final os5 y() {
        return this.zzg;
    }

    public final int z() {
        return this.zzg.size();
    }
}
