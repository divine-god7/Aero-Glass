package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ed0 extends g1 {
    public final int o;
    public final int p;
    public final PendingIntent q;
    public final String r;
    public final Integer s;
    public static final ed0 t = new ed0(0, null, null);
    public static final Parcelable.Creator<ed0> CREATOR = new a3((byte) 26);

    public ed0(int i, int i2, PendingIntent pendingIntent, String str, Integer num) {
        this.o = i;
        this.p = i2;
        this.q = pendingIntent;
        this.r = str;
        this.s = num;
    }

    public static String b(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case u42.s /* 0 */:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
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
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case ho4.e /* 15 */:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ed0)) {
            return false;
        }
        ed0 ed0Var = (ed0) obj;
        return this.p == ed0Var.p && ft2.a(this.q, ed0Var.q) && ft2.a(this.r, ed0Var.r) && ft2.a(this.s, ed0Var.s);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.p), this.q, this.r, this.s});
    }

    public final String toString() {
        q72 q72Var = new q72(this);
        q72Var.e(b(this.p), "statusCode");
        q72Var.e(this.q, "resolution");
        q72Var.e(this.r, "message");
        q72Var.e(this.s, "clientMethodKey");
        return q72Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p);
        m36.i(parcel, 3, this.q, i);
        m36.j(parcel, 4, this.r);
        Integer num = this.s;
        if (num != null) {
            m36.m(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        m36.o(parcel, n);
    }

    public ed0(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str, null);
    }
}
