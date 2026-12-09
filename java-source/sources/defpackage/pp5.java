package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pp5 {
    public final String a;

    public pp5(String str) {
        pq5 pq5Var = pq5.b;
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pp5)) {
            return false;
        }
        pq5 pq5Var = pq5.b;
        return this.a.equals(((pp5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ pq5.b.hashCode();
    }
}
