package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vz implements i33 {
    public static final vz b = new vz(0);
    public static final vz c = new vz(1);
    public static final j1 d = new j1(19);
    public static final vz e = new vz(2);
    public static final vz f = new vz(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ vz(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        byte b2 = this.a;
        t31 t31Var = t31.o;
        switch (b2) {
            case u42.s /* 0 */:
                return k33Var.z0(od0.j(j), od0.i(j), t31Var, new j1((byte) 5));
            case 1:
                return k33Var.z0(od0.h(j), od0.g(j), t31Var, d);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return k33Var.z0(od0.j(j), od0.i(j), t31Var, new j1((byte) 26));
            default:
                return k33Var.z0(od0.f(j) ? od0.h(j) : 0, od0.e(j) ? od0.g(j) : 0, t31Var, new n64((byte) 25));
        }
    }
}
