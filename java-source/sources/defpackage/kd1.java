package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kd1 implements iu1, bq4 {
    public final ArrayList o;

    public kd1() {
        this.o = new ArrayList();
    }

    @Override // defpackage.iu1
    public Object a(Object obj) {
        return (ph) obj;
    }

    @Override // defpackage.iu1
    public Iterator b() {
        return this.o.iterator();
    }

    @Override // defpackage.bq4
    public /* synthetic */ Object get() {
        Object obj = ow6.i;
        return new lx5(this.o);
    }

    public /* synthetic */ kd1(ArrayList arrayList) {
        this.o = arrayList;
    }
}
