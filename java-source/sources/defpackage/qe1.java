package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qe1 implements Comparable {
    public static final qe1 p;
    public static final qe1 q;
    public static final qe1 r;
    public static final qe1 s;
    public static final qe1 t;
    public static final qe1 u;
    public static final qe1 v;
    public static final qe1 w;
    public final int o;

    static {
        qe1 qe1Var = new qe1(100);
        qe1 qe1Var2 = new qe1(200);
        qe1 qe1Var3 = new qe1(300);
        qe1 qe1Var4 = new qe1(400);
        p = qe1Var4;
        qe1 qe1Var5 = new qe1(500);
        q = qe1Var5;
        qe1 qe1Var6 = new qe1(600);
        r = qe1Var6;
        qe1 qe1Var7 = new qe1(700);
        qe1 qe1Var8 = new qe1(800);
        qe1 qe1Var9 = new qe1(900);
        s = qe1Var3;
        t = qe1Var4;
        u = qe1Var5;
        v = qe1Var6;
        w = qe1Var7;
        w70.R(qe1Var, qe1Var2, qe1Var3, qe1Var4, qe1Var5, qe1Var6, qe1Var7, qe1Var8, qe1Var9);
    }

    public qe1(int i) {
        this.o = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        i72.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(qe1 qe1Var) {
        return x92.p(this.o, qe1Var.o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qe1) {
            return this.o == ((qe1) obj).o;
        }
        return false;
    }

    public final int hashCode() {
        return this.o;
    }

    public final String toString() {
        return ru3.k(this.o, "FontWeight(weight=", ")");
    }
}
