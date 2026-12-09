package defpackage;

import android.graphics.Path;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class in3 extends c65 {
    public w00 b;
    public float c = 1.0f;
    public List d;
    public float e;
    public float f;
    public w00 g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public to4 q;
    public final ha r;
    public ha s;
    public ha t;
    public final yl2 u;

    public in3() {
        int i = m65.a;
        this.d = s31.o;
        this.e = 1.0f;
        this.h = 0;
        this.i = 0;
        this.j = 4.0f;
        this.l = 1.0f;
        this.n = true;
        this.o = true;
        ha a = ka.a();
        this.r = a;
        this.s = a;
        this.u = e44.K(kp2.p, new ut2((byte) 9));
    }

    @Override // defpackage.c65
    public final void a(h01 h01Var) {
        h01 h01Var2;
        to4 to4Var;
        if (this.n) {
            x92.i0(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        w00 w00Var = this.b;
        if (w00Var != null) {
            h01Var2 = h01Var;
            h01.w(h01Var2, this.s, w00Var, this.c, null, 56);
        } else {
            h01Var2 = h01Var;
        }
        w00 w00Var2 = this.g;
        if (w00Var2 != null) {
            to4 to4Var2 = this.q;
            if (this.o || to4Var2 == null) {
                to4 to4Var3 = new to4(this.f, this.j, this.h, this.i, 16);
                this.q = to4Var3;
                this.o = false;
                to4Var = to4Var3;
            } else {
                to4Var = to4Var2;
            }
            h01.w(h01Var2, this.s, w00Var2, this.e, to4Var, 48);
        }
    }

    public final void e() {
        float f = this.k;
        ha haVar = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = haVar;
            return;
        }
        ha haVar2 = this.s;
        if (haVar2 != haVar) {
            Path.FillType fillType = haVar2.a.getFillType();
            Path.FillType fillType2 = Path.FillType.EVEN_ODD;
            boolean z = fillType == fillType2;
            this.s.a.rewind();
            Path path = this.s.a;
            if (!z) {
                fillType2 = Path.FillType.WINDING;
            }
            path.setFillType(fillType2);
        } else {
            this.s = ka.a();
        }
        yl2 yl2Var = this.u;
        ((ja) yl2Var.getValue()).c(haVar);
        float a = ((ja) yl2Var.getValue()).a();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * a;
        float f5 = ((this.l + f3) % 1.0f) * a;
        if (f4 <= f5) {
            ((ja) yl2Var.getValue()).b(f4, f5, this.s);
            return;
        }
        ha haVar3 = this.t;
        if (haVar3 == null) {
            haVar3 = ka.a();
            this.t = haVar3;
        }
        haVar3.j();
        ((ja) yl2Var.getValue()).b(f4, a, haVar3);
        ha.a(this.s, haVar3);
        haVar3.j();
        ((ja) yl2Var.getValue()).b(0.0f, f5, haVar3);
        ha.a(this.s, haVar3);
    }

    public final String toString() {
        return this.r.toString();
    }
}
