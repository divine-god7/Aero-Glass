package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public enum ar5 implements fs5 {
    p("UNKNOWN"),
    q("SHARED_PREFS"),
    r("CONTENT_PROVIDER"),
    s("FILE"),
    t("TIKTOK"),
    u("DEVICE_CONFIG"),
    v("PROCESS_STABLE_CONTENT_PROVIDER");

    public final byte o;

    /* JADX WARN: Multi-variable type inference failed */
    ar5(String str) {
        this.o = r2;
    }

    public static ar5 a(int i) {
        switch (i) {
            case u42.s /* 0 */:
                return p;
            case 1:
                return q;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return r;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return v;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return t;
            case 5:
                return u;
            case 6:
                return s;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.o);
    }

    @Override // defpackage.fs5
    public final int zza() {
        return this.o;
    }
}
