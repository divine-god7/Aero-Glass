package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class ap3 extends wo3 {
    public final yo3 r;
    public Object s;
    public boolean t;
    public int u;

    public ap3(yo3 yo3Var, s25[] s25VarArr) {
        super(yo3Var.q, s25VarArr);
        this.r = yo3Var;
        this.u = yo3Var.s;
    }

    public final void c(int i, q25 q25Var, Object obj, int i2, int i3, boolean z) {
        int i4;
        int i5 = i2 * 5;
        s25[] s25VarArr = this.o;
        if (i5 <= 30) {
            int a = 1 << el6.a(i, i5);
            if (!q25Var.i(a)) {
                int u = q25Var.u(a);
                q25 t = q25Var.t(u);
                s25 s25Var = s25VarArr[i2];
                Object[] objArr = q25Var.d;
                int bitCount = Integer.bitCount(q25Var.a) * 2;
                s25Var.getClass();
                objArr.getClass();
                s25Var.o = objArr;
                s25Var.p = bitCount;
                s25Var.q = u;
                c(i, t, obj, i2 + 1, i3, z);
                return;
            }
            int f = q25Var.f(a);
            if (a == (z ? 1 << el6.a(i3, i5) : 0) && i2 < (i4 = this.p)) {
                s25 s25Var2 = s25VarArr[i4];
                Object[] objArr2 = q25Var.d;
                Object[] objArr3 = {objArr2[f], objArr2[f + 1]};
                s25Var2.getClass();
                s25Var2.o = objArr3;
                s25Var2.p = 2;
                s25Var2.q = 0;
                return;
            }
            s25 s25Var3 = s25VarArr[i2];
            Object[] objArr4 = q25Var.d;
            int bitCount2 = Integer.bitCount(q25Var.a) * 2;
            s25Var3.getClass();
            objArr4.getClass();
            s25Var3.o = objArr4;
            s25Var3.p = bitCount2;
            s25Var3.q = f;
            this.p = i2;
            return;
        }
        s25 s25Var4 = s25VarArr[i2];
        Object[] objArr5 = q25Var.d;
        int length = objArr5.length;
        s25Var4.getClass();
        s25Var4.o = objArr5;
        s25Var4.p = length;
        s25Var4.q = 0;
        while (true) {
            s25 s25Var5 = s25VarArr[i2];
            if (x92.j(s25Var5.o[s25Var5.q], obj)) {
                this.p = i2;
                return;
            } else {
                s25VarArr[i2].q += 2;
            }
        }
    }

    @Override // defpackage.wo3, java.util.Iterator
    public final Object next() {
        if (this.r.s != this.u) {
            kp.d();
            return null;
        }
        if (!this.q) {
            kp.u();
            return null;
        }
        s25 s25Var = this.o[this.p];
        this.s = s25Var.o[s25Var.q];
        this.t = true;
        return super.next();
    }

    @Override // defpackage.wo3, java.util.Iterator
    public final void remove() {
        ap3 ap3Var;
        if (!this.t) {
            throw new IllegalStateException();
        }
        boolean z = this.q;
        yo3 yo3Var = this.r;
        if (!z) {
            ap3Var = this;
            o35.k(yo3Var).remove(ap3Var.s);
        } else {
            if (!z) {
                kp.u();
                return;
            }
            s25 s25Var = this.o[this.p];
            Object obj = s25Var.o[s25Var.q];
            o35.k(yo3Var).remove(this.s);
            int hashCode = obj != null ? obj.hashCode() : 0;
            q25 q25Var = yo3Var.q;
            Object obj2 = this.s;
            ap3Var = this;
            ap3Var.c(hashCode, q25Var, obj, 0, obj2 != null ? obj2.hashCode() : 0, true);
        }
        ap3Var.s = null;
        ap3Var.t = false;
        ap3Var.u = yo3Var.s;
    }
}
