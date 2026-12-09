package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z83 implements RandomAccess {
    public Object[] o;
    public y83 p;
    public int q = 0;

    public z83(Object[] objArr) {
        this.o = objArr;
    }

    public final void a(int i, Object obj) {
        int i2 = this.q + 1;
        if (this.o.length < i2) {
            n(i2);
        }
        Object[] objArr = this.o;
        int i3 = this.q;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.q++;
    }

    public final void b(Object obj) {
        int i = this.q + 1;
        if (this.o.length < i) {
            n(i);
        }
        Object[] objArr = this.o;
        int i2 = this.q;
        objArr[i2] = obj;
        this.q = i2 + 1;
    }

    public final void c(int i, z83 z83Var) {
        int i2 = z83Var.q;
        if (i2 == 0) {
            return;
        }
        int i3 = this.q + i2;
        if (this.o.length < i3) {
            n(i3);
        }
        Object[] objArr = this.o;
        int i4 = this.q;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(z83Var.o, 0, objArr, i, i2);
        this.q += i2;
    }

    public final void d(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.q + size;
        if (this.o.length < i2) {
            n(i2);
        }
        Object[] objArr = this.o;
        int i3 = this.q;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.q += size;
    }

    public final boolean e(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.q + size;
        if (this.o.length < i3) {
            n(i3);
        }
        Object[] objArr = this.o;
        int i4 = this.q;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                w70.g0();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.q += size;
        return true;
    }

    public final List f() {
        y83 y83Var = this.p;
        if (y83Var != null) {
            return y83Var;
        }
        y83 y83Var2 = new y83(this);
        this.p = y83Var2;
        return y83Var2;
    }

    public final void g() {
        Object[] objArr = this.o;
        int i = this.q;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.q = 0;
    }

    public final boolean h(Object obj) {
        int i = this.q - 1;
        if (i >= 0) {
            for (int i2 = 0; !x92.j(this.o[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final int i(Object obj) {
        Object[] objArr = this.o;
        int i = this.q;
        for (int i2 = 0; i2 < i; i2++) {
            if (x92.j(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean j(Object obj) {
        int i = i(obj);
        if (i < 0) {
            return false;
        }
        k(i);
        return true;
    }

    public final Object k(int i) {
        Object[] objArr = this.o;
        Object obj = objArr[i];
        int i2 = this.q;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.q - 1;
        this.q = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void l(int i, int i2) {
        if (i2 > i) {
            int i3 = this.q;
            if (i2 < i3) {
                Object[] objArr = this.o;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.q;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.o[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.q = i5;
        }
    }

    public final void n(int i) {
        Object[] objArr = this.o;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.o = objArr2;
    }
}
