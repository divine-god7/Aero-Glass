package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wo3 implements Iterator, uc2 {
    public final s25[] o;
    public int p;
    public boolean q;

    public wo3(q25 q25Var, s25[] s25VarArr) {
        q25Var.getClass();
        this.o = s25VarArr;
        this.q = true;
        s25 s25Var = s25VarArr[0];
        Object[] objArr = q25Var.d;
        int bitCount = Integer.bitCount(q25Var.a) * 2;
        s25Var.getClass();
        objArr.getClass();
        s25Var.o = objArr;
        s25Var.p = bitCount;
        s25Var.q = 0;
        this.p = 0;
        a();
    }

    public final void a() {
        s25 s25Var;
        int i;
        int i2 = this.p;
        s25[] s25VarArr = this.o;
        s25 s25Var2 = s25VarArr[i2];
        if (s25Var2.q < s25Var2.p) {
            return;
        }
        while (-1 < i2) {
            int b = b(i2);
            if (b == -1 && (i = (s25Var = s25VarArr[i2]).q) < s25Var.o.length) {
                s25Var.q = i + 1;
                b = b(i2);
            }
            if (b != -1) {
                this.p = b;
                return;
            }
            if (i2 > 0) {
                s25VarArr[i2 - 1].q++;
            }
            s25 s25Var3 = s25VarArr[i2];
            Object[] objArr = q25.e.d;
            s25Var3.getClass();
            objArr.getClass();
            s25Var3.o = objArr;
            s25Var3.p = 0;
            s25Var3.q = 0;
            i2--;
        }
        this.q = false;
    }

    public final int b(int i) {
        s25[] s25VarArr = this.o;
        s25 s25Var = s25VarArr[i];
        int i2 = s25Var.q;
        if (i2 < s25Var.p) {
            return i;
        }
        Object[] objArr = s25Var.o;
        if (i2 >= objArr.length) {
            return -1;
        }
        Object obj = objArr[i2];
        obj.getClass();
        q25 q25Var = (q25) obj;
        if (i == 6) {
            s25 s25Var2 = s25VarArr[i + 1];
            Object[] objArr2 = q25Var.d;
            int length = objArr2.length;
            s25Var2.getClass();
            s25Var2.o = objArr2;
            s25Var2.p = length;
            s25Var2.q = 0;
        } else {
            s25 s25Var3 = s25VarArr[i + 1];
            Object[] objArr3 = q25Var.d;
            int bitCount = Integer.bitCount(q25Var.a) * 2;
            s25Var3.getClass();
            objArr3.getClass();
            s25Var3.o = objArr3;
            s25Var3.p = bitCount;
            s25Var3.q = 0;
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
