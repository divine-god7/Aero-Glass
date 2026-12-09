package defpackage;

import android.os.Build;
import android.view.SoundEffectConstants;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class b6 implements pg1 {
    public final n6 o;

    public b6(n6 n6Var) {
        this.o = n6Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        int d = ((ac1) obj).d();
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Integer c = hc1.c(d);
        if (c != null) {
            int intValue = c.intValue();
            this.o.playSoundEffect(Build.VERSION.SDK_INT >= 31 ? dh.a.a(intValue, booleanValue) : SoundEffectConstants.getContantForFocusDirection(intValue));
        }
        return t45.a;
    }
}
