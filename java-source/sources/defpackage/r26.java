package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class r26 {
    public static final float a(zq3 zq3Var, boolean z, e22[] e22VarArr, float f) {
        float f2 = Float.NaN;
        for (e22 e22Var : e22VarArr) {
            float a = zq3Var.a(e22Var);
            if (!Float.isNaN(f2)) {
                int i = z != (a > f2) ? i + 1 : 0;
            }
            f2 = a;
        }
        return Float.isNaN(f2) ? f : f2;
    }
}
