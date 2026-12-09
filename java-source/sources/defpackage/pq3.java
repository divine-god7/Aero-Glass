package defpackage;

import com.siddastic.launcher.pin.PinShortcutActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pq3 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ yq3 p;
    public final /* synthetic */ z8 q;
    public final /* synthetic */ PinShortcutActivity r;

    public /* synthetic */ pq3(yq3 yq3Var, z8 z8Var, PinShortcutActivity pinShortcutActivity, byte b) {
        this.o = b;
        this.p = yq3Var;
        this.q = z8Var;
        this.r = pinShortcutActivity;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        PinShortcutActivity pinShortcutActivity = this.r;
        z8 z8Var = this.q;
        yq3 yq3Var = this.p;
        Object obj3 = yb0.a;
        t45 t45Var = t45.a;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i = PinShortcutActivity.O;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    tw4.a(false, null, false, null, null, d7.I(66720295, new pq3(yq3Var, z8Var, pinShortcutActivity, b3), ih1Var), ih1Var, 196608, 31);
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                int i2 = PinShortcutActivity.O;
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    Object P = ih1Var2.P();
                    if (P == obj3) {
                        P = new el1();
                        ih1Var2.m0(P);
                    }
                    kl1.a(mo1.o, (el1) P, 0.0f, null, null, d7.I(-2107989734, new pq3(yq3Var, z8Var, pinShortcutActivity, b2), ih1Var2), ih1Var2, 196662, 28);
                    break;
                }
            default:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                int i3 = PinShortcutActivity.O;
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                } else {
                    Object P2 = ih1Var3.P();
                    if (P2 == obj3) {
                        P2 = new nr4(b80.c);
                        ih1Var3.m0(P2);
                    }
                    nr4 nr4Var = (nr4) P2;
                    Object obj4 = this.r;
                    boolean h = ih1Var3.h(obj4);
                    yq3 yq3Var2 = this.p;
                    boolean h2 = h | ih1Var3.h(yq3Var2);
                    Object P3 = ih1Var3.P();
                    if (h2 || P3 == obj3) {
                        P3 = new qq3(obj4, yq3Var2, (byte) 0);
                        ih1Var3.m0(P3);
                    }
                    zf1 zf1Var = (zf1) P3;
                    boolean h3 = ih1Var3.h(obj4);
                    Object P4 = ih1Var3.P();
                    if (h3 || P4 == obj3) {
                        Object jeVar = new je(0, obj4, PinShortcutActivity.class, "finish", "finish()V", 0, (byte) 28);
                        ih1Var3.m0(jeVar);
                        P4 = jeVar;
                    }
                    l46.a(yq3Var2, this.q, nr4Var, zf1Var, (zf1) ((ah1) P4), null, ih1Var3, 384);
                    break;
                }
        }
        return t45Var;
    }
}
