package defpackage;

import android.os.Build;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r10 extends rq4 implements bg1 {
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        return new r10(1, (ne0) obj).t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        String str;
        List N0;
        u42.R(obj);
        rp rpVar = gm3.a;
        int i = Build.VERSION.SDK_INT;
        ws2 x = w70.x();
        if (i < 31) {
            str = ru3.k(i, "Window blur: none before Android 12 (this is ", ")");
        } else {
            Object obj2 = gm3.b;
            if (obj2 == null) {
                obj2 = "not asked yet (the panel hasn't opened)";
            }
            str = "Window blur enabled, as last heard: " + obj2;
        }
        x.add(str);
        rp rpVar2 = gm3.a;
        synchronized (rpVar2) {
            N0 = v70.N0(rpVar2);
        }
        if (N0.isEmpty()) {
            x.add("The volume panel hasn't opened over another app since the launcher started");
        }
        x.addAll(N0);
        return w70.q(x);
    }
}
