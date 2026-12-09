package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class oe3 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;

    public /* synthetic */ oe3(float f, byte b) {
        this.o = b;
        this.p = f;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t31 t31Var = t31.o;
        float f = this.p;
        k33 k33Var = (k33) obj;
        d33 d33Var = (d33) obj2;
        od0 od0Var = (od0) obj3;
        switch (b) {
            case u42.s /* 0 */:
                k33Var.getClass();
                d33Var.getClass();
                ar3 e = d33Var.e(od0.a(od0Var.a, 0, 0, 0, 0, 10));
                long j = od0Var.a;
                return k33Var.z0(od0.h(j), od0.g(j), t31Var, new r7(e, od0Var, f, (byte) 8));
            default:
                k33Var.getClass();
                d33Var.getClass();
                ar3 e2 = d33Var.e(od0.a(od0Var.a, 0, 0, 0, 0, 11));
                long j2 = od0Var.a;
                return k33Var.z0(od0.h(j2), od0.g(j2), t31Var, new lu0(e2, f, (byte) 1));
        }
    }
}
