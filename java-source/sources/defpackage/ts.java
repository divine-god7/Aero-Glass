package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ts extends y60 {
    public final qs a;

    public ts(qs qsVar) {
        this.a = qsVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y60)) {
            return false;
        }
        y60 y60Var = (y60) obj;
        Object obj2 = x60.o;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ts) y60Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ ((x60.o.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + x60.o + ", androidClientInfo=" + this.a + "}";
    }
}
