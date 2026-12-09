package defpackage;

import android.graphics.ColorSpace;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class nr6 {
    public static av6 a;

    public static final ColorSpace a(q80 q80Var) {
        ColorSpace.Named named;
        if (!x92.j(q80Var, s80.x)) {
            return null;
        }
        named = ColorSpace.Named.OK_LAB;
        return ColorSpace.get(named);
    }
}
