package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract /* synthetic */ class x06 {
    public static final void a(int i, Runnable runnable) {
        ((jn5) qs1.i().o).post(runnable);
    }

    public static int b(int i) {
        switch (i) {
            case u42.s /* 0 */:
                return 1;
            case 1:
                return 2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return 3;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return 4;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return 8;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return 9;
            default:
                switch (i) {
                    case 20:
                        return 10;
                    case 21:
                        return 11;
                    case 22:
                        return 12;
                    default:
                        return 0;
                }
        }
    }

    public static /* synthetic */ byte c(int i) {
        switch (i) {
            case 1:
                return (byte) 0;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return (byte) 1;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return (byte) 2;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return (byte) 3;
            case 5:
                return (byte) 4;
            case 6:
                return (byte) 5;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return (byte) 6;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return (byte) 7;
            case 9:
                return (byte) 8;
            case 10:
                return (byte) 20;
            case 11:
                return (byte) 21;
            case w17.c /* 12 */:
                return (byte) 22;
            default:
                throw null;
        }
    }

    public static c71 d(int i, c23 c23Var) {
        xz5 xz5Var = new xz5(i);
        HashMap hashMap = (HashMap) c23Var.q;
        if (hashMap == null) {
            hashMap = new HashMap();
            c23Var.q = hashMap;
        }
        hashMap.put(t06.class, xz5Var);
        return new c71((String) c23Var.p, ((HashMap) c23Var.q) == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap((HashMap) c23Var.q)));
    }

    public static HashMap e(Class cls, xz5 xz5Var) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, xz5Var);
        return hashMap;
    }

    public static os5 f(os5 os5Var) {
        int size = os5Var.size();
        return os5Var.m(size + size);
    }

    public static xz5 g(HashMap hashMap, int i) {
        Collections.unmodifiableMap(new HashMap(hashMap));
        return new xz5(i);
    }

    public static /* synthetic */ String h(int i) {
        switch (i) {
            case 1:
                return "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN";
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return "CLIENT_UPLOAD_ELIGIBLE";
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return "MEASUREMENT_SERVICE_NOT_ENABLED";
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return "ANDROID_TOO_OLD";
            case 5:
                return "NON_PLAY_MODE";
            case 6:
                return "SDK_TOO_OLD";
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return "MISSING_JOB_SCHEDULER";
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return "NOT_ENABLED_IN_MANIFEST";
            case 9:
                return "CLIENT_FLAG_OFF";
            case 10:
                return "SERVICE_FLAG_OFF";
            case 11:
                return "PINNED_TO_SERVICE_UPLOAD";
            case w17.c /* 12 */:
                return "MISSING_SGTM_SERVER_URL";
            default:
                throw null;
        }
    }
}
