package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ji5 implements PointerInputEventHandler {
    public final /* synthetic */ de5 a;
    public final /* synthetic */ pk2 b;
    public final /* synthetic */ de5 c;
    public final /* synthetic */ w83 d;
    public final /* synthetic */ w83 e;
    public final /* synthetic */ w83 f;
    public final /* synthetic */ pm3 g;
    public final /* synthetic */ ai0 h;
    public final /* synthetic */ float i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ pg1 k;
    public final /* synthetic */ o01 l;
    public final /* synthetic */ eg0 m;
    public final /* synthetic */ w83 n;
    public final /* synthetic */ w83 o;
    public final /* synthetic */ w83 p;

    public ji5(me meVar, pk2 pk2Var, me meVar2, w83 w83Var, w83 w83Var2, w83 w83Var3, pm3 pm3Var, ai0 ai0Var, float f, boolean z, pg1 pg1Var, o01 o01Var, eg0 eg0Var, w83 w83Var4, w83 w83Var5, w83 w83Var6) {
        this.a = meVar;
        this.b = pk2Var;
        this.c = meVar2;
        this.d = w83Var;
        this.e = w83Var2;
        this.f = w83Var3;
        this.g = pm3Var;
        this.h = ai0Var;
        this.i = f;
        this.j = z;
        this.k = pg1Var;
        this.l = o01Var;
        this.m = eg0Var;
        this.n = w83Var4;
        this.o = w83Var5;
        this.p = w83Var6;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final ct3 ct3Var, ne0 ne0Var) {
        final bz3 bz3Var = new bz3();
        final az3 az3Var = new az3();
        final az3 az3Var2 = new az3();
        final az3 az3Var3 = new az3();
        final az3 az3Var4 = new az3();
        final az3 az3Var5 = new az3();
        final de5 de5Var = this.a;
        final pk2 pk2Var = this.b;
        final de5 de5Var2 = this.c;
        final w83 w83Var = this.d;
        final w83 w83Var2 = this.e;
        final w83 w83Var3 = this.f;
        final pm3 pm3Var = this.g;
        bg1 bg1Var = new bg1() { // from class: hi5
            /* JADX WARN: Removed duplicated region for block: B:10:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x009e  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
            @Override // defpackage.bg1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object k(java.lang.Object r17) {
                /*
                    Method dump skipped, instructions count: 268
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hi5.k(java.lang.Object):java.lang.Object");
            }
        };
        final ai0 ai0Var = this.h;
        final float f = this.i;
        final boolean z = this.j;
        final pg1 pg1Var = this.k;
        final o01 o01Var = this.l;
        final eg0 eg0Var = this.m;
        final w83 w83Var4 = this.n;
        final w83 w83Var5 = this.o;
        final w83 w83Var6 = this.p;
        Object b = r47.b(ct3Var, li3.o, bg1Var, new bg1() { // from class: ii5
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                float floatValue = ((Float) obj).floatValue();
                boolean z2 = az3.this.o;
                ai0 ai0Var2 = ai0Var;
                ne0 ne0Var2 = null;
                if (z2) {
                    kp0.M(ai0Var2, null, new nb0(o01Var, floatValue, ne0Var2, (byte) 4), 3);
                } else {
                    byte b2 = 1;
                    if (az3Var5.o) {
                        kp0.M(ai0Var2, null, new yf0(eg0Var, floatValue, ne0Var2, b2), 3);
                    } else if (!az3Var.o) {
                        float d = r47.d(bz3Var.o, floatValue);
                        float f2 = f;
                        int ordinal = (d < (-f2) ? m75.o : d > f2 ? m75.p : m75.q).ordinal();
                        if (ordinal == 0) {
                            lm4 lm4Var = li5.a;
                            ((zf1) w83Var4.getValue()).a();
                        } else if (ordinal != 1) {
                            if (ordinal != 2) {
                                g24.c();
                                return null;
                            }
                        } else if (!z) {
                            if (az3Var2.o) {
                                lm4 lm4Var2 = li5.a;
                                zf1 zf1Var = (zf1) w83Var2.getValue();
                                if (zf1Var != null) {
                                    zf1Var.a();
                                }
                            } else {
                                boolean z3 = az3Var3.o;
                                pg1 pg1Var2 = pg1Var;
                                if (z3) {
                                    lm4 lm4Var3 = li5.a;
                                    pg1Var2.f("swipe_down_end", (yy1) w83Var5.getValue());
                                } else {
                                    lm4 lm4Var4 = li5.a;
                                    pg1Var2.f("swipe_down", (yy1) w83Var6.getValue());
                                }
                            }
                        }
                    }
                }
                return t45.a;
            }
        }, new sa(az3Var4, ai0Var, az3Var5, o01Var, eg0Var, (byte) 12), new qx1(bz3Var, az3Var4, az3Var5, o01Var, az3Var, z, az3Var2, az3Var3, eg0Var, w83Var5, w83Var6), ne0Var);
        return b == bi0.o ? b : t45.a;
    }
}
