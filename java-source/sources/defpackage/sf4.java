package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sf4 {
    public final p44 a;
    public final p44 b;
    public final p44 c;
    public final p44 d;
    public final p44 e;
    public final p44 f;
    public final p44 g;
    public final p44 h;

    public sf4() {
        p44 p44Var = qf4.a;
        p44 p44Var2 = qf4.b;
        p44 p44Var3 = qf4.c;
        p44 p44Var4 = qf4.d;
        p44 p44Var5 = qf4.f;
        p44 p44Var6 = qf4.e;
        p44 p44Var7 = qf4.g;
        p44 p44Var8 = qf4.h;
        this.a = p44Var;
        this.b = p44Var2;
        this.c = p44Var3;
        this.d = p44Var4;
        this.e = p44Var5;
        this.f = p44Var6;
        this.g = p44Var7;
        this.h = p44Var8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf4)) {
            return false;
        }
        sf4 sf4Var = (sf4) obj;
        return x92.j(this.a, sf4Var.a) && x92.j(this.b, sf4Var.b) && x92.j(this.c, sf4Var.c) && x92.j(this.d, sf4Var.d) && x92.j(this.e, sf4Var.e) && x92.j(this.f, sf4Var.f) && x92.j(this.g, sf4Var.g) && x92.j(this.h, sf4Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", largeIncreased=" + this.f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.g + ", extraExtraLarge=" + this.h + ')';
    }
}
