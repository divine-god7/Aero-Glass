package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m35 implements j81 {
    public final int a;
    public final int b;
    public final c21 c;

    public m35(int i, int i2, c21 c21Var) {
        this.a = i;
        this.b = i2;
        this.c = c21Var;
    }

    @Override // defpackage.fg
    public final q65 a(n35 n35Var) {
        return new rc3(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m35) {
            m35 m35Var = (m35) obj;
            if (m35Var.a == this.a && m35Var.b == this.b && x92.j(m35Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }
}
