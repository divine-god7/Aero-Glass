package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u21 implements Runnable {
    public final ArrayList o;
    public final byte p;

    /* JADX WARN: Multi-variable type inference failed */
    public u21(List list, int i, Throwable th) {
        kp0.v(list, "initCallbacks cannot be null");
        this.o = new ArrayList(list);
        this.p = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        int i = 0;
        if (this.p != 1) {
            while (i < size) {
                ((t21) arrayList.get(i)).a();
                i++;
            }
        } else {
            while (i < size) {
                ((t21) arrayList.get(i)).b();
                i++;
            }
        }
    }
}
