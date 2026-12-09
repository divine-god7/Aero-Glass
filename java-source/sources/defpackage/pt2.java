package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pt2 extends pd1 {
    public final k44 q;

    public pt2(k44 k44Var) {
        this.q = k44Var;
    }

    public final k44 b() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pt2) {
            return this.q == ((pt2) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.q + ")";
    }
}
