package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class bp3 extends xo3 {
    public final zo3 r;
    public Object s;
    public boolean t;
    public int u;

    public bp3(zo3 zo3Var, t25[] t25VarArr) {
        super(zo3Var.q, t25VarArr);
        this.r = zo3Var;
        this.u = zo3Var.s;
    }

    public final void c(int i, r25 r25Var, Object obj, int i2) {
        int i3 = i2 * 5;
        t25[] t25VarArr = this.o;
        if (i3 <= 30) {
            int b = 1 << jm4.b(i, i3);
            if (r25Var.h(b)) {
                t25VarArr[i2].a(r25Var.d, Integer.bitCount(r25Var.a) * 2, r25Var.f(b));
                this.p = i2;
                return;
            } else {
                int t = r25Var.t(b);
                r25 s = r25Var.s(t);
                t25VarArr[i2].a(r25Var.d, Integer.bitCount(r25Var.a) * 2, t);
                c(i, s, obj, i2 + 1);
                return;
            }
        }
        t25 t25Var = t25VarArr[i2];
        Object[] objArr = r25Var.d;
        t25Var.a(objArr, objArr.length, 0);
        while (true) {
            t25 t25Var2 = t25VarArr[i2];
            if (x92.j(t25Var2.o[t25Var2.q], obj)) {
                this.p = i2;
                return;
            } else {
                t25VarArr[i2].q += 2;
            }
        }
    }

    @Override // defpackage.xo3, java.util.Iterator
    public final Object next() {
        if (this.r.s != this.u) {
            kp.d();
            return null;
        }
        if (!this.q) {
            kp.u();
            return null;
        }
        t25 t25Var = this.o[this.p];
        this.s = t25Var.o[t25Var.q];
        this.t = true;
        return super.next();
    }

    @Override // defpackage.xo3, java.util.Iterator
    public final void remove() {
        if (!this.t) {
            throw new IllegalStateException();
        }
        boolean z = this.q;
        zo3 zo3Var = this.r;
        if (!z) {
            o35.k(zo3Var).remove(this.s);
        } else {
            if (!z) {
                kp.u();
                return;
            }
            t25 t25Var = this.o[this.p];
            Object obj = t25Var.o[t25Var.q];
            o35.k(zo3Var).remove(this.s);
            c(obj != null ? obj.hashCode() : 0, zo3Var.q, obj, 0);
        }
        this.s = null;
        this.t = false;
        this.u = zo3Var.s;
    }
}
