package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gf6 extends yl6 {
    public final af6 A;
    public final af6 B;
    public char q;
    public long r;
    public String s;
    public final af6 t;
    public final af6 u;
    public final af6 v;
    public final af6 w;
    public final af6 x;
    public final af6 y;
    public final af6 z;

    public gf6(ui6 ui6Var) {
        super(ui6Var);
        this.q = (char) 0;
        this.r = -1L;
        this.t = new af6(this, 6, false, false);
        this.u = new af6(this, 6, true, false);
        this.v = new af6(this, 6, false, true);
        this.w = new af6(this, 5, false, false);
        this.x = new af6(this, 5, true, false);
        this.y = new af6(this, 5, false, true);
        this.z = new af6(this, 4, false, false);
        this.A = new af6(this, 3, false, false);
        this.B = new af6(this, 2, false, false);
    }

    public static cf6 V(String str) {
        if (str == null) {
            return null;
        }
        return new cf6(str);
    }

    public static String Y(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String Z = Z(obj, z);
        String Z2 = Z(obj2, z);
        String Z3 = Z(obj3, z);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(Z)) {
            sb.append(str2);
            sb.append(Z);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(Z2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(Z2);
        }
        if (!TextUtils.isEmpty(Z3)) {
            sb.append(str3);
            sb.append(Z3);
        }
        return sb.toString();
    }

    public static String Z(Object obj, boolean z) {
        int lastIndexOf;
        String className;
        int lastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            char charAt = obj.toString().charAt(0);
            String valueOf = String.valueOf(Math.abs(l.longValue()));
            long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
            long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
            int length = String.valueOf(round).length();
            String str = charAt == '-' ? "-" : "";
            StringBuilder sb = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(round2).length());
            sb.append(str);
            sb.append(round);
            sb.append("...");
            sb.append(str);
            sb.append(round2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof cf6 ? ((cf6) obj).a : z ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String canonicalName = ui6.class.getCanonicalName();
        String substring = (TextUtils.isEmpty(canonicalName) || (lastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, lastIndexOf);
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length2 = stackTrace.length;
        int i = 0;
        while (true) {
            if (i >= length2) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (lastIndexOf2 = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, lastIndexOf2)).equals(substring)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
            }
            i++;
        }
        return sb2.toString();
    }

    @Override // defpackage.yl6
    public final boolean S() {
        return false;
    }

    public final void W(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(X(), i)) {
            Log.println(i, X(), Y(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        o35.t(str);
        xb6 xb6Var = ((ui6) this.o).u;
        if (xb6Var == null) {
            Log.println(6, X(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!xb6Var.p) {
                Log.println(6, X(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i >= 9) {
                i = 8;
            }
            xb6Var.b0(new we6(this, i, str, obj, obj2, obj3));
        }
    }

    public final String X() {
        String str;
        synchronized (this) {
            try {
                str = this.s;
                if (str == null) {
                    ((ui6) ((ui6) this.o).r.o).getClass();
                    str = "FA";
                    this.s = "FA";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
