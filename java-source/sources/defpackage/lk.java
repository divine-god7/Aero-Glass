package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lk implements pg1 {
    public final /* synthetic */ byte o = 2;
    public final /* synthetic */ Object p;
    public final /* synthetic */ float q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ lk(float f, bg1 bg1Var, String str, String str2, g53 g53Var, int i) {
        this.q = f;
        this.p = bg1Var;
        this.r = str;
        this.s = str2;
        this.t = g53Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        float f = this.q;
        t45 t45Var = t45.a;
        Object obj3 = this.t;
        Object obj4 = this.p;
        Object obj5 = this.s;
        Object obj6 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                rk.c((String) obj6, (String) obj5, (s32) obj4, (g53) obj3, this.q, (ih1) obj, e44.Z(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                qm.k((List) obj5, (s32) obj4, this.q, (String) obj6, (zf1) obj3, (ih1) obj, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                vl1.e(this.q, (bg1) obj4, (String) obj6, (String) obj5, (g53) obj3, (ih1) obj, e44.Z(24577));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                fm1.a(this.q, (float[]) obj6, (si1) obj5, (g53) obj3, (ab0) obj4, (ih1) obj, e44.Z(24577));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                bz3 bz3Var = (bz3) obj6;
                bz3 bz3Var2 = (bz3) obj5;
                vu1 vu1Var = (vu1) obj4;
                w83 w83Var = (w83) obj3;
                xs3 xs3Var = (xs3) obj;
                float floatValue = ((Float) obj2).floatValue();
                xs3Var.getClass();
                xs3Var.a();
                float x = b33.x((bz3Var2.o / (f < 1.0f ? 1.0f : f)) + bz3Var.o, 1.0f, 4.1f);
                float f2 = bz3Var2.o + floatValue;
                bz3Var2.o = f2;
                float f3 = bz3Var.o;
                if (f < 1.0f) {
                    f = 1.0f;
                }
                float x2 = b33.x((f2 / f) + f3, 1.0f, 4.1f);
                if (x2 != x && (x2 == 1.0f || x2 == 4.1f)) {
                    vu1Var.a(26);
                }
                int i = ou2.b;
                ((bg1) w83Var.getValue()).k(Float.valueOf(x2));
                break;
            case 5:
                bz3 bz3Var3 = (bz3) obj5;
                ai0 ai0Var = (ai0) obj4;
                re reVar = (re) obj3;
                float floatValue2 = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                if (((Number) ((re) obj6).d()).floatValue() == 0.0f) {
                    bz3Var3.o += floatValue2;
                    kp0.M(ai0Var, null, new uy2(reVar, bz3Var3, f, (ne0) null), 1);
                    break;
                }
                break;
            default:
                ((Integer) obj2).getClass();
                xc5.a((uq1) obj6, this.q, (r40) obj5, (si1) obj4, (bg1) obj3, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ lk(float f, float[] fArr, si1 si1Var, g53 g53Var, ab0 ab0Var, int i) {
        this.q = f;
        this.r = fArr;
        this.s = si1Var;
        this.t = g53Var;
        this.p = ab0Var;
    }

    public /* synthetic */ lk(re reVar, bz3 bz3Var, ai0 ai0Var, re reVar2, float f) {
        this.r = reVar;
        this.s = bz3Var;
        this.p = ai0Var;
        this.t = reVar2;
        this.q = f;
    }

    public /* synthetic */ lk(uq1 uq1Var, float f, r40 r40Var, si1 si1Var, bg1 bg1Var, int i) {
        this.r = uq1Var;
        this.q = f;
        this.s = r40Var;
        this.p = si1Var;
        this.t = bg1Var;
    }

    public /* synthetic */ lk(bz3 bz3Var, bz3 bz3Var2, float f, vu1 vu1Var, w83 w83Var) {
        this.r = bz3Var;
        this.s = bz3Var2;
        this.q = f;
        this.p = vu1Var;
        this.t = w83Var;
    }

    public /* synthetic */ lk(String str, String str2, s32 s32Var, g53 g53Var, float f, int i) {
        this.r = str;
        this.s = str2;
        this.p = s32Var;
        this.t = g53Var;
        this.q = f;
    }

    public /* synthetic */ lk(List list, s32 s32Var, float f, String str, zf1 zf1Var, int i) {
        this.s = list;
        this.p = s32Var;
        this.q = f;
        this.r = str;
        this.t = zf1Var;
    }
}
