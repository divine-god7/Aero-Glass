package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bb0 implements vg1 {
    @Override // defpackage.vg1
    public final Object b(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, ih1 ih1Var, Integer num) {
        int i;
        String str = (String) obj;
        boolean booleanValue = bool.booleanValue();
        ge0 ge0Var = (ge0) obj2;
        qg1 qg1Var = (qg1) obj3;
        zf1 zf1Var = (zf1) obj4;
        int intValue = num.intValue();
        int i2 = intValue & 6;
        d53 d53Var = d53.a;
        if (i2 == 0) {
            i = (ih1Var.f(d53Var) ? 4 : 2) | intValue;
        } else {
            i = intValue;
        }
        if ((intValue & 48) == 0) {
            i |= ih1Var.f(str) ? 32 : 16;
        }
        if ((intValue & 384) == 0) {
            i |= ih1Var.g(booleanValue) ? 256 : 128;
        }
        if ((intValue & 3072) == 0) {
            i |= ih1Var.f(ge0Var) ? 2048 : 1024;
        }
        if ((intValue & 24576) == 0) {
            i |= ih1Var.h(qg1Var) ? 16384 : 8192;
        }
        if ((intValue & 196608) == 0) {
            i |= ih1Var.h(zf1Var) ? 131072 : 65536;
        }
        if (ih1Var.U(i & 1, (599187 & i) != 599186)) {
            le0.c(str, booleanValue, ge0Var, d53Var, qg1Var, zf1Var, ih1Var, (i & 458752) | ((i >> 3) & 1022) | ((i << 9) & 7168) | (57344 & i));
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
