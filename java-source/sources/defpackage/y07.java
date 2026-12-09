package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y07 {
    public final zz6 a;
    public final b57 b;

    public y07(zz6 zz6Var, b57 b57Var) {
        this.a = zz6Var;
        this.b = b57Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y07) {
            y07 y07Var = (y07) obj;
            zz6 zz6Var = y07Var.a;
            zz6 zz6Var2 = this.a;
            if (zz6Var2 != null ? zz6Var2 == zz6Var : zz6Var == null) {
                return this.b == y07Var.b;
            }
        }
        return false;
    }

    public final int hashCode() {
        zz6 zz6Var = this.a;
        return this.b.hashCode() ^ (((zz6Var == null ? 0 : zz6Var.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String obj = this.b.toString();
        StringBuilder sb = new StringBuilder(valueOf.length() + 52 + obj.length() + 1);
        ru3.y(sb, "SnapshotBlobAndResult{snapshotBlob=", valueOf, ", snapshotResult=", obj);
        sb.append('}');
        return sb.toString();
    }
}
