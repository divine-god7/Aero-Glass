package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oh implements iu1 {
    public final ArrayList o;

    public oh(byte b) {
        switch (b) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.o = new ArrayList(2);
                break;
            default:
                this.o = new ArrayList();
                new HashMap();
                new HashMap();
                break;
        }
    }

    @Override // defpackage.iu1
    public Object a(Object obj) {
        return (ph) obj;
    }

    @Override // defpackage.iu1
    public Iterator b() {
        return this.o.iterator();
    }

    public void c(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.o;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public List d() {
        ArrayList arrayList;
        if (this.o.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.o) {
            arrayList = new ArrayList(this.o);
        }
        return arrayList;
    }

    public oh(ArrayList arrayList) {
        this.o = arrayList;
    }
}
