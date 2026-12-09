package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lu extends kk0 {
    public final Context a;
    public final d70 b;
    public final d70 c;
    public final String d;

    public lu(Context context, d70 d70Var, d70 d70Var2, String str) {
        if (context == null) {
            kp.t("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (d70Var == null) {
            kp.t("Null wallClock");
            throw null;
        }
        this.b = d70Var;
        if (d70Var2 == null) {
            kp.t("Null monotonicClock");
            throw null;
        }
        this.c = d70Var2;
        if (str != null) {
            this.d = str;
        } else {
            kp.t("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kk0) {
            lu luVar = (lu) ((kk0) obj);
            if (this.a.equals(luVar.a) && this.b.equals(luVar.b) && this.c.equals(luVar.c) && this.d.equals(luVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return ru3.q(sb, this.d, "}");
    }
}
