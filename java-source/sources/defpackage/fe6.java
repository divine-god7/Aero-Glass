package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fe6 {
    public static final AtomicReference b = new AtomicReference();
    public static final AtomicReference c = new AtomicReference();
    public static final AtomicReference d = new AtomicReference();
    public final qs1 a;

    public fe6(qs1 qs1Var) {
        this.a = qs1Var;
    }

    public static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        o35.t(atomicReference);
        o35.n(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (Objects.equals(str, strArr[i])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i];
                        if (str2 == null) {
                            str2 = strArr2[i] + '(' + strArr[i] + ')';
                            strArr3[i] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(String str) {
        if (str == null) {
            return null;
        }
        if (!this.a.w()) {
            return str;
        }
        return g(str, li6.d, li6.a, b);
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        if (!this.a.w()) {
            return str;
        }
        return g(str, ni6.b, ni6.a, c);
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        if (!this.a.w()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return g(str, pi6.b, pi6.a, d);
        }
        return "experiment_id(" + str + ')';
    }

    public final String d(ey5 ey5Var) {
        qs1 qs1Var = this.a;
        if (!qs1Var.w()) {
            return ey5Var.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(ey5Var.q);
        sb.append(",name=");
        sb.append(a(ey5Var.o));
        sb.append(",params=");
        rx5 rx5Var = ey5Var.p;
        sb.append(rx5Var == null ? null : !qs1Var.w() ? rx5Var.o.toString() : e(rx5Var.f()));
        return sb.toString();
    }

    public final String e(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.a.w()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(b(str));
            sb.append('=');
            Object obj = bundle.get(str);
            sb.append(obj instanceof Bundle ? f(new Object[]{obj}) : obj instanceof Object[] ? f((Object[]) obj) : obj instanceof ArrayList ? f(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        sb.append("}]");
        return sb.toString();
    }

    public final String f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (Object obj : objArr) {
            String e = obj instanceof Bundle ? e((Bundle) obj) : String.valueOf(obj);
            if (e != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(e);
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
