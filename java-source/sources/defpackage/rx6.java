package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rx6 {
    public static final xp a = new xp(0);

    public static synchronized void a() {
        synchronized (rx6.class) {
            xp xpVar = a;
            Iterator it = ((wp) xpVar.values()).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
            xpVar.clear();
        }
    }
}
