package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hq2 implements mq2 {
    public final ph a;

    public hq2(ph phVar) {
        this.a = phVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hq2) && this.a == ((hq2) obj).a;
    }

    public final int hashCode() {
        ph phVar = this.a;
        if (phVar == null) {
            return 0;
        }
        return phVar.hashCode();
    }

    public final String toString() {
        return "Category(category=" + this.a + ")";
    }
}
