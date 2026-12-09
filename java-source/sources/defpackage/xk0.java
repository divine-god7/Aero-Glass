package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xk0 implements bg1 {
    public static final xk0 p = new xk0(0);
    public static final xk0 q = new xk0(1);
    public final /* synthetic */ byte o;

    public /* synthetic */ xk0(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                float[] fArr = ((c33) obj).a;
                return t45.a;
            default:
                if (x92.j(obj, Boolean.FALSE)) {
                    return new b80(b80.l);
                }
                obj.getClass();
                return new b80(x92.b(((Integer) obj).intValue()));
        }
    }
}
