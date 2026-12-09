package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gq2 {
    public final mq2 a;
    public final s52 b;
    public final s52 c;

    public gq2(mq2 mq2Var, s52 s52Var, s52 s52Var2) {
        s52Var.getClass();
        s52Var2.getClass();
        this.a = mq2Var;
        this.b = s52Var;
        this.c = s52Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gq2)) {
            return false;
        }
        gq2 gq2Var = (gq2) obj;
        return x92.j(this.a, gq2Var.a) && x92.j(this.b, gq2Var.b) && x92.j(this.c, gq2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LibraryFolder(shelf=" + this.a + ", apps=" + this.b + ", features=" + this.c + ")";
    }

    public gq2(mq2 mq2Var, s52 s52Var) {
        this(mq2Var, s52Var, gi4.p);
    }
}
