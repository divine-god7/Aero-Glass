package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gi4 extends u0 {
    public static final gi4 p = new gi4(new Object[0]);
    public final Object[] o;

    public gi4(Object[] objArr) {
        this.o = objArr;
    }

    @Override // defpackage.x
    public final int b() {
        return this.o.length;
    }

    public final u0 d(Collection collection) {
        if (collection.isEmpty()) {
            return this;
        }
        Object[] objArr = this.o;
        if (collection.size() + objArr.length > 32) {
            cq3 e = e();
            e.addAll(collection);
            return e.e();
        }
        Object[] copyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            copyOf[length] = it.next();
            length++;
        }
        return new gi4(copyOf);
    }

    public final cq3 e() {
        return new cq3(this, null, this.o, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.o;
        o35.o(i, objArr.length);
        return objArr[i];
    }

    @Override // defpackage.l0, java.util.List
    public final int indexOf(Object obj) {
        return aq.x0(this.o, obj);
    }

    @Override // defpackage.l0, java.util.List
    public final int lastIndexOf(Object obj) {
        return aq.z0(this.o, obj);
    }

    @Override // defpackage.l0, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.o;
        o35.v(i, objArr.length);
        return new z00(objArr, i, objArr.length);
    }
}
