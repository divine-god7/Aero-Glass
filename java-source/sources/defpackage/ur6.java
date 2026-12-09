package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ur6 {
    public static String a(int i) {
        switch (i) {
            case -1:
                return "SUCCESS_CACHE";
            case u42.s /* 0 */:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case w17.c /* 12 */:
            default:
                return ge.h(i, "unknown status code: ", new StringBuilder(String.valueOf(i).length() + 21));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return "SERVICE_DISABLED";
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NETWORK_ERROR";
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case ho4.e /* 15 */:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }

    public static String b(Context context) {
        try {
            return context.getResources().getResourcePackageName(2131755066);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }
}
