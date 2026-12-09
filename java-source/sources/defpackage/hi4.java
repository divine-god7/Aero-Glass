package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hi4 extends v0 {
    public static final hi4 p = new hi4(new Object[0]);
    public final Object[] o;

    public hi4(Object[] objArr) {
        this.o = objArr;
    }

    @Override // defpackage.x
    public final int b() {
        return this.o.length;
    }

    @Override // defpackage.v0
    public final v0 d(int i, Object obj) {
        Object[] objArr = this.o;
        n37.b(i, objArr.length);
        if (i == objArr.length) {
            return e(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            aq.p0(0, i, 6, objArr, objArr2);
            aq.m0(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new hi4(objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        aq.m0(i + 1, i, objArr.length - 1, objArr, copyOf);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new bq3(copyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.v0
    public final v0 e(Object obj) {
        Object[] objArr = this.o;
        if (objArr.length < 32) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length + 1);
            copyOf[objArr.length] = obj;
            return new hi4(copyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new bq3(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // defpackage.v0
    public final v0 f(Collection collection) {
        Object[] objArr = this.o;
        if (collection.size() + objArr.length > 32) {
            dq3 h = h();
            h.addAll(collection);
            return h.e();
        }
        Object[] copyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            copyOf[length] = it.next();
            length++;
        }
        return new hi4(copyOf);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.o;
        n37.a(i, objArr.length);
        return objArr[i];
    }

    @Override // defpackage.v0
    public final dq3 h() {
        return new dq3(this, null, this.o, 0);
    }

    @Override // defpackage.v0
    public final v0 i(t0 t0Var) {
        Object[] objArr = this.o;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArr2 = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) t0Var.k(obj)).booleanValue()) {
                if (!z) {
                    objArr2 = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArr2[length] = obj;
                length++;
            }
        }
        return length == objArr.length ? this : length == 0 ? p : new hi4(aq.r0(objArr2, 0, length));
    }

    @Override // defpackage.l0, java.util.List
    public final int indexOf(Object obj) {
        return aq.x0(this.o, obj);
    }

    @Override // defpackage.v0
    public final v0 j(int i) {
        Object[] objArr = this.o;
        n37.a(i, objArr.length);
        if (objArr.length == 1) {
            return p;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length - 1);
        aq.m0(i, i + 1, objArr.length, objArr, copyOf);
        return new hi4(copyOf);
    }

    @Override // defpackage.v0
    public final v0 l(int i, Object obj) {
        Object[] objArr = this.o;
        n37.a(i, objArr.length);
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        copyOf[i] = obj;
        return new hi4(copyOf);
    }

    @Override // defpackage.l0, java.util.List
    public final int lastIndexOf(Object obj) {
        return aq.z0(this.o, obj);
    }

    @Override // defpackage.l0, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.o;
        n37.b(i, objArr.length);
        return new a10(objArr, i, objArr.length);
    }
}
