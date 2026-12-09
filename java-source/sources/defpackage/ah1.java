package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class ah1 extends j30 implements zg1, tc2, lg1 {
    public final byte u;

    /* JADX WARN: Multi-variable type inference failed */
    public ah1(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.u = i;
    }

    @Override // defpackage.zg1
    public final int c() {
        return this.u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [tc2] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ah1) {
            ah1 ah1Var = (ah1) obj;
            return this.r.equals(ah1Var.r) && this.s.equals(ah1Var.s) && x92.j(this.p, ah1Var.p) && g().equals(ah1Var.g());
        }
        if (!(obj instanceof ah1)) {
            return false;
        }
        ?? r0 = this.o;
        if (r0 == 0) {
            d();
            this.o = this;
        } else {
            this = r0;
        }
        return obj.equals(this);
    }

    public final int hashCode() {
        g();
        return this.s.hashCode() + nt4.a(g().hashCode() * 31, 31, this.r);
    }

    public final String toString() {
        tc2 tc2Var = this.o;
        if (tc2Var == null) {
            d();
            this.o = this;
            tc2Var = this;
        }
        if (tc2Var != this) {
            return tc2Var.toString();
        }
        String str = this.r;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : ru3.o("function ", str, " (Kotlin reflection is not available)");
    }

    public ah1(int i, Class cls, String str, String str2, int i2) {
        this(i, i30.o, cls, str, str2, i2);
    }
}
