package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class on {
    public final Object a;
    public final nn b;
    public final String c;

    public on(Object obj, nn nnVar, String str) {
        this.a = obj;
        this.b = nnVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof on)) {
            return false;
        }
        on onVar = (on) obj;
        return x92.j(this.a, onVar.a) && this.b.equals(onVar.b) && this.c.equals(onVar.c);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (hashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ranked(app=");
        sb.append(this.a);
        sb.append(", match=");
        sb.append(this.b);
        sb.append(", name=");
        return ru3.q(sb, this.c, ")");
    }
}
