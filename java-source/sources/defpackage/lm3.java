package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lm3 implements ng {
    public final int a;
    public final int b;
    public final long c;
    public final ev4 d;
    public final mr3 e;
    public final yr2 f;
    public final int g;
    public final int h;
    public final yv4 i;

    public lm3(int i, int i2, long j, ev4 ev4Var, mr3 mr3Var, yr2 yr2Var, int i3, int i4, yv4 yv4Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = ev4Var;
        this.e = mr3Var;
        this.f = yr2Var;
        this.g = i3;
        this.h = i4;
        this.i = yv4Var;
        mw4[] mw4VarArr = lw4.b;
        if (lw4.a(j, lw4.c)) {
            return;
        }
        if (lw4.c(j) >= 0.0f) {
            return;
        }
        i72.b("lineHeight can't be negative (" + lw4.c(j) + ")");
    }

    public final lm3 a(lm3 lm3Var) {
        return lm3Var == null ? this : mm3.a(this, lm3Var.a, lm3Var.b, lm3Var.c, lm3Var.d, lm3Var.e, lm3Var.f, lm3Var.g, lm3Var.h, lm3Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm3)) {
            return false;
        }
        lm3 lm3Var = (lm3) obj;
        return this.a == lm3Var.a && this.b == lm3Var.b && lw4.a(this.c, lm3Var.c) && x92.j(this.d, lm3Var.d) && x92.j(this.e, lm3Var.e) && x92.j(this.f, lm3Var.f) && this.g == lm3Var.g && this.h == lm3Var.h && x92.j(this.i, lm3Var.i);
    }

    public final int hashCode() {
        int c = ru3.c(this.b, Integer.hashCode(this.a) * 31, 31);
        mw4[] mw4VarArr = lw4.b;
        int b = yk2.b(c, 31, this.c);
        ev4 ev4Var = this.d;
        int hashCode = (b + (ev4Var != null ? ev4Var.hashCode() : 0)) * 31;
        mr3 mr3Var = this.e;
        int hashCode2 = (hashCode + (mr3Var != null ? mr3Var.hashCode() : 0)) * 31;
        yr2 yr2Var = this.f;
        int c2 = ru3.c(this.h, ru3.c(this.g, (hashCode2 + (yr2Var != null ? yr2Var.hashCode() : 0)) * 31, 31), 31);
        yv4 yv4Var = this.i;
        return c2 + (yv4Var != null ? yv4Var.hashCode() : 0);
    }

    public final String toString() {
        String a = vs4.a(this.a);
        String a2 = bu4.a(this.b);
        String e = lw4.e(this.c);
        String a3 = tr2.a(this.g);
        String a4 = c32.a(this.h);
        StringBuilder t = ru3.t("ParagraphStyle(textAlign=", a, ", textDirection=", a2, ", lineHeight=");
        t.append(e);
        t.append(", textIndent=");
        t.append(this.d);
        t.append(", platformStyle=");
        t.append(this.e);
        t.append(", lineHeightStyle=");
        t.append(this.f);
        t.append(", lineBreak=");
        ru3.y(t, a3, ", hyphens=", a4, ", textMotion=");
        t.append(this.i);
        t.append(")");
        return t.toString();
    }
}
