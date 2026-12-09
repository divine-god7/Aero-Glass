package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zv6 {
    public final Context a;
    public final bq4 b;

    public zv6(Context context, bq4 bq4Var) {
        this.a = context;
        this.b = bq4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zv6)) {
            return false;
        }
        zv6 zv6Var = (zv6) obj;
        if (!this.a.equals(zv6Var.a)) {
            return false;
        }
        bq4 bq4Var = zv6Var.b;
        bq4 bq4Var2 = this.b;
        return bq4Var2 == null ? bq4Var == null : bq4Var2.equals(bq4Var);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() ^ 1000003;
        bq4 bq4Var = this.b;
        return (bq4Var == null ? 0 : bq4Var.hashCode()) ^ (hashCode * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        int length = obj.length();
        String valueOf = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(length + 45 + valueOf.length() + 1);
        ru3.y(sb, "FlagsContext{context=", obj, ", hermeticFileOverrides=", valueOf);
        sb.append('}');
        return sb.toString();
    }
}
