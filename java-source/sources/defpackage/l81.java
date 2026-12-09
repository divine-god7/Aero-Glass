package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l81 implements rw {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.rw
    public final void a(boolean z) {
        synchronized (n81.k) {
            try {
                ArrayList arrayList = new ArrayList(n81.l.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    n81 n81Var = (n81) obj;
                    if (n81Var.e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator it = n81Var.i.iterator();
                        while (it.hasNext()) {
                            n81 n81Var2 = ((k81) it.next()).a;
                            if (!z) {
                                ((xp0) n81Var2.h.get()).b();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
