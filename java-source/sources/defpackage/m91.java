package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m91 {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public m91(boolean z, int i, int i2, int i3, int i4, int i5) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final ku1 a() {
        Object obj = null;
        if (!this.a) {
            return null;
        }
        x41 x41Var = ku1.s;
        x41Var.getClass();
        i0 i0Var = new i0(x41Var);
        while (true) {
            if (!i0Var.hasNext()) {
                break;
            }
            Object next = i0Var.next();
            ku1 ku1Var = (ku1) next;
            ku1Var.getClass();
            if (((this.c | this.d) & ku1Var.a()) == 0) {
                if ((ku1Var.a() & this.e) == 0) {
                    obj = next;
                    break;
                }
            }
        }
        return (ku1) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m91)) {
            return false;
        }
        m91 m91Var = (m91) obj;
        return this.a == m91Var.a && this.b == m91Var.b && this.c == m91Var.c && this.d == m91Var.d && this.e == m91Var.e && this.f == m91Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ru3.c(this.e, ru3.c(this.d, ru3.c(this.c, ru3.c(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "FirstGuide(due=" + this.a + ", shown=" + this.b + ", done=" + this.c + ", skipped=" + this.d + ", retired=" + this.e + ", showings=" + this.f + ")";
    }

    public /* synthetic */ m91(int i, int i2, int i3, boolean z) {
        this(z, 0, i, i2, i3, 0);
    }
}
