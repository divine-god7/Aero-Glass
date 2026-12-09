package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ax2 implements ia1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ gx2 p;

    public /* synthetic */ ax2(gx2 gx2Var, byte b) {
        this.o = b;
        this.p = gx2Var;
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        switch (this.o) {
            case u42.s /* 0 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                this.p.e = booleanValue;
                xb3 xb3Var = this.p.c;
                if (xb3Var.f != booleanValue) {
                    xb3Var.f = booleanValue;
                    if (!booleanValue) {
                        xb3Var.d.k(null, s31.o);
                    }
                    je jeVar = xb3Var.g;
                    if (jeVar != null) {
                        jeVar.a();
                    }
                }
                Boolean bool = xu2.a;
                xu2.a(this.p.a, booleanValue);
                break;
            default:
                this.p.g = ((Boolean) obj).booleanValue();
                gx2 gx2Var = this.p;
                ai0 ai0Var = gx2Var.i;
                if (ai0Var != null) {
                    kp0.M(ai0Var, gx2Var.j, new fj2(gx2Var, null, (byte) 5), 2);
                }
                break;
        }
        return t45.a;
    }
}
