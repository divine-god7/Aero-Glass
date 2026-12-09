package defpackage;

import com.siddastic.launcher.pin.PinWidgetActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sq3 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ PinWidgetActivity p;
    public final /* synthetic */ ic5 q;
    public final /* synthetic */ int r;

    public /* synthetic */ sq3(PinWidgetActivity pinWidgetActivity, ic5 ic5Var, int i, byte b) {
        this.o = b;
        this.p = pinWidgetActivity;
        this.q = ic5Var;
        this.r = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        int i = this.r;
        ic5 ic5Var = this.q;
        PinWidgetActivity pinWidgetActivity = this.p;
        g70 g70Var = yb0.a;
        t45 t45Var = t45.a;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i2 = PinWidgetActivity.T;
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    tw4.a(false, null, false, null, null, d7.I(-1832178517, new sq3(pinWidgetActivity, ic5Var, i, b3), ih1Var), ih1Var, 196608, 31);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                int i3 = PinWidgetActivity.T;
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Object P = ih1Var2.P();
                    if (P == g70Var) {
                        P = new el1();
                        ih1Var2.m0(P);
                    }
                    kl1.a(mo1.o, (el1) P, 0.0f, null, null, d7.I(-254333666, new sq3(pinWidgetActivity, ic5Var, i, b2), ih1Var2), ih1Var2, 196662, 28);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            default:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                int i4 = PinWidgetActivity.T;
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    PinWidgetActivity pinWidgetActivity2 = this.p;
                    boolean h = ih1Var3.h(pinWidgetActivity2);
                    ic5 ic5Var2 = this.q;
                    boolean f = h | ih1Var3.f(ic5Var2);
                    int i5 = this.r;
                    boolean d = ih1Var3.d(i5) | f;
                    Object P2 = ih1Var3.P();
                    ne0 ne0Var = null;
                    if (d || P2 == g70Var) {
                        qk qkVar = new qk((Object) pinWidgetActivity2, (Object) ic5Var2, i5, ne0Var, (byte) 1);
                        ih1Var3.m0(qkVar);
                        P2 = qkVar;
                    }
                    w83 O = or4.O((pg1) P2, ih1Var3, null);
                    boolean h2 = ih1Var3.h(pinWidgetActivity2) | ih1Var3.f(ic5Var2);
                    Object P3 = ih1Var3.P();
                    if (h2 || P3 == g70Var) {
                        P3 = new o9(pinWidgetActivity2, ic5Var2, (ne0) null, (byte) 13);
                        ih1Var3.m0(P3);
                    }
                    w83 O2 = or4.O((pg1) P3, ih1Var3, null);
                    y02 y02Var = pinWidgetActivity2.N;
                    if (y02Var == null) {
                        x92.g0("home");
                        throw null;
                    }
                    b33.f(true, null, true, d7.I(76784486, new tt0(ic5Var2, pinWidgetActivity2, O, O2, u42.l(y02Var.q, ih1Var3, 0, 7), (byte) 5), ih1Var3), ih1Var3, 3462, 2);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
        }
    }
}
