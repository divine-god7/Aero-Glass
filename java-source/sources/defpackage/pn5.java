package defpackage;

import android.app.PendingIntent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pn5 extends z24 {
    public final PendingIntent o;
    public final boolean p;

    public pn5(PendingIntent pendingIntent, boolean z) {
        if (pendingIntent == null) {
            kp.t("Null pendingIntent");
            throw null;
        }
        this.o = pendingIntent;
        this.p = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z24) {
            pn5 pn5Var = (pn5) ((z24) obj);
            if (this.o.equals(pn5Var.o) && this.p == pn5Var.p) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.p ? 1237 : 1231) ^ ((this.o.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.o.toString();
        StringBuilder sb = new StringBuilder("ReviewInfo{pendingIntent=");
        sb.append(obj);
        sb.append(", isNoOp=");
        return yk2.g(sb, this.p, "}");
    }
}
