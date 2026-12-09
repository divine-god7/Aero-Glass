package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yl0 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ yl0(zc1 zc1Var, zc1 zc1Var2, vy3 vy3Var, int i, rd rdVar) {
        this.q = zc1Var;
        this.r = zc1Var2;
        this.s = vy3Var;
        this.p = i;
        this.t = rdVar;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        int i = this.p;
        Object obj2 = this.t;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                final hn4 hn4Var = (hn4) obj5;
                final hn4 hn4Var2 = (hn4) obj4;
                final hn4 hn4Var3 = (hn4) obj3;
                final hn4 hn4Var4 = (hn4) obj2;
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                final to4 to4Var = new to4(m20Var.b() * hm0.b, 0.0f, 0, 0, 30);
                final int i2 = this.p;
                return m20Var.a(new bg1() { // from class: bm0
                    @Override // defpackage.bg1
                    public final Object k(Object obj6) {
                        int i3 = i2;
                        to4 to4Var2 = to4Var;
                        h01 h01Var = (h01) obj6;
                        h01Var.getClass();
                        float floatValue = ((Number) hn4.this.getValue()).floatValue();
                        float floatValue2 = ((Number) hn4Var2.getValue()).floatValue();
                        float floatValue3 = ((Number) hn4Var3.getValue()).floatValue();
                        float floatValue4 = ((Number) hn4Var4.getValue()).floatValue();
                        float r = hm0.r(h01Var, 285.0f);
                        float B = ru3.B(r, 402.0f, Float.intBitsToFloat((int) (h01Var.d() >> 32)), 2.0f);
                        ((m04) h01Var.L().o).s(B, 0.0f);
                        try {
                            hm0.l(h01Var, r, floatValue, floatValue2, floatValue3, floatValue4, i3, to4Var2);
                            ((m04) h01Var.L().o).s(-B, -0.0f);
                            return t45.a;
                        } catch (Throwable th) {
                            ((m04) h01Var.L().o).s(-B, -0.0f);
                            throw th;
                        }
                    }
                });
            case 1:
                zc1 zc1Var = (zc1) obj4;
                vy3 vy3Var = (vy3) obj3;
                rd rdVar = (rd) obj2;
                dy dyVar = (dy) obj;
                if (((zc1) obj5) != ((mc1) ((n6) x92.Y(zc1Var)).getFocusOwner()).f()) {
                    return Boolean.TRUE;
                }
                boolean k = jl6.k(i, rdVar, zc1Var, vy3Var);
                Boolean valueOf = Boolean.valueOf(k);
                if (k || !dyVar.a()) {
                    return valueOf;
                }
                return null;
            default:
                x41 x41Var = (x41) obj3;
                bg1 bg1Var = (bg1) obj2;
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.d(hb4Var, (String) obj5);
                eb4.m(hb4Var, (String) obj4);
                float f = i;
                j70 j70Var = new j70(0.0f, x41Var.size() - 1);
                int b2 = x41Var.b() - 2;
                if (b2 < 0) {
                    b2 = 0;
                }
                eb4.i(hb4Var, new iw3(f, j70Var, b2));
                eb4.h(hb4Var, new bk1(bg1Var, x41Var, (byte) 1));
                return t45.a;
        }
    }

    public /* synthetic */ yl0(hn4 hn4Var, hn4 hn4Var2, hn4 hn4Var3, hn4 hn4Var4, int i) {
        this.q = hn4Var;
        this.r = hn4Var2;
        this.s = hn4Var3;
        this.t = hn4Var4;
        this.p = i;
    }

    public /* synthetic */ yl0(String str, String str2, int i, x41 x41Var, bg1 bg1Var) {
        this.q = str;
        this.r = str2;
        this.p = i;
        this.s = x41Var;
        this.t = bg1Var;
    }
}
