package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class xo3 implements Iterator, uc2 {
    public final t25[] o;
    public int p;
    public boolean q = true;

    public xo3(r25 r25Var, t25[] t25VarArr) {
        this.o = t25VarArr;
        t25VarArr[0].a(r25Var.d, Integer.bitCount(r25Var.a) * 2, 0);
        this.p = 0;
        a();
    }

    public final void a() {
        int i = this.p;
        t25[] t25VarArr = this.o;
        t25 t25Var = t25VarArr[i];
        if (t25Var.q < t25Var.p) {
            return;
        }
        while (-1 < i) {
            int b = b(i);
            if (b == -1) {
                t25 t25Var2 = t25VarArr[i];
                int i2 = t25Var2.q;
                Object[] objArr = t25Var2.o;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    t25Var2.q = i2 + 1;
                    b = b(i);
                }
            }
            if (b != -1) {
                this.p = b;
                return;
            }
            if (i > 0) {
                t25 t25Var3 = t25VarArr[i - 1];
                int i3 = t25Var3.q;
                int length2 = t25Var3.o.length;
                t25Var3.q = i3 + 1;
            }
            t25VarArr[i].a(r25.e.d, 0, 0);
            i--;
        }
        this.q = false;
    }

    public final int b(int i) {
        t25[] t25VarArr = this.o;
        t25 t25Var = t25VarArr[i];
        int i2 = t25Var.q;
        if (i2 < t25Var.p) {
            return i;
        }
        Object[] objArr = t25Var.o;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        r25 r25Var = (r25) obj;
        if (i == 6) {
            t25 t25Var2 = t25VarArr[i + 1];
            Object[] objArr2 = r25Var.d;
            t25Var2.a(objArr2, objArr2.length, 0);
        } else {
            t25VarArr[i + 1].a(r25Var.d, Integer.bitCount(r25Var.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.q) {
            kp.u();
            return null;
        }
        Object next = this.o[this.p].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
