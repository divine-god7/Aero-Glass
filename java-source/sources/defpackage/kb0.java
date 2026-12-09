package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kb0 extends RuntimeException {
    public final h83 o;
    public final h83 p;
    public final r73 q;
    public final int r;

    public kb0(h83 h83Var, h83 h83Var2, r73 r73Var, int i, Exception exc) {
        super(exc);
        this.o = h83Var;
        this.p = h83Var2;
        this.q = r73Var;
        this.r = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List list;
        List list2;
        sb4 S = o35.S(new jb0(this, null));
        if (S.hasNext()) {
            Object next = S.next();
            if (S.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (S.hasNext()) {
                    arrayList.add(S.next());
                }
                list = arrayList;
            } else {
                list = w70.Q(next);
            }
        } else {
            list = s31.o;
        }
        int size = list.size();
        if (50 >= size) {
            list2 = v70.N0(list);
        } else {
            ArrayList arrayList2 = new ArrayList(50);
            if (list instanceof RandomAccess) {
                for (int i = size - 50; i < size; i++) {
                    arrayList2.add(list.get(i));
                }
            } else {
                ListIterator listIterator = list.listIterator(size - 50);
                while (listIterator.hasNext()) {
                    arrayList2.add(listIterator.next());
                }
            }
            list2 = arrayList2;
        }
        return mo4.i("\n            |Failed to execute op number " + this.r + ":\n            |" + v70.A0(list2, "\n", null, null, null, 62) + "\n            ");
    }
}
