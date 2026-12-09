package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface k33 extends q92 {
    j33 Z(int i, int i2, Map map, bg1 bg1Var, bg1 bg1Var2);

    default j33 z0(int i, int i2, Map map, bg1 bg1Var) {
        return Z(i, i2, map, null, bg1Var);
    }
}
