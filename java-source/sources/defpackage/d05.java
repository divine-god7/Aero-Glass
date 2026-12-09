package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class d05 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ int r;
    public final /* synthetic */ w83 s;

    public /* synthetic */ d05(Object obj, Object obj2, int i, w83 w83Var, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = i;
        this.s = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        int i = this.r;
        w83 w83Var = this.s;
        Object obj = this.q;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((pg1) w83Var.getValue()).f((p12) obj2, ((b05) ((List) obj).get(i - 1)).a);
                return Boolean.TRUE;
            case 1:
                p12 p12Var = (p12) obj2;
                pg1 pg1Var = (pg1) w83Var.getValue();
                b05 b05Var = (b05) v70.x0(i + 2, (List) obj);
                pg1Var.f(p12Var, b05Var != null ? b05Var.a : null);
                return Boolean.TRUE;
            default:
                kp0.M((ai0) obj2, null, new di5((tl3) obj, this.r, (qm3) w83Var, null, (byte) 1), 3);
                return t45.a;
        }
    }
}
