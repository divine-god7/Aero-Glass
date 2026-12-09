package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dz4 extends ah1 implements bg1 {
    public static final dz4 v = new dz4(1, eu0.class, "volumePressed", "volumePressed(F)F", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float floatValue = ((Number) obj).floatValue();
        z05 z05Var = eu0.a;
        return Float.valueOf(floatValue < 1600.0f ? 1.0f - nz5.i(floatValue, 0.0f, 700.0f) : -(1.0f - nz5.i(floatValue, 1600.0f, 2300.0f)));
    }
}
