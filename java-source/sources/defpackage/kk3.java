package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kk3 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ kk3(si1 si1Var, zf1 zf1Var) {
        this.o = (byte) 1;
        this.p = si1Var;
        this.q = zf1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        Object k24Var;
        byte b = this.o;
        d53 d53Var = d53.a;
        g70 g70Var = yb0.a;
        int i = 0;
        int i2 = 0;
        byte b2 = 1;
        t45 t45Var = t45.a;
        Object obj3 = this.p;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                p12 p12Var = (p12) obj4;
                si1 si1Var = (si1) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    vq1 vq1Var = (vq1) p12Var;
                    ps1.r(vq1Var.b, si1Var, u42.C(th4.c, fl5.b), null, null, vq1Var.c, null, ih1Var, 0, 88);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                si1 si1Var2 = (si1) obj3;
                zf1 zf1Var = (zf1) obj4;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    c81 c81Var = th4.c;
                    boolean f = ih1Var2.f(zf1Var);
                    Object P = ih1Var2.P();
                    if (f || P == g70Var) {
                        P = new eg3(zf1Var, (byte) 12);
                        ih1Var2.m0(P);
                    }
                    d7.b(si1Var2, n63.C(c81Var, (bg1) P), new wn1(0.0f), b33.Q(0.0f, ih1Var2, 48, 1), null, null, null, new b80(b80.d), xy5.a, ih1Var2, 113246208, 112);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ab0 ab0Var = (ab0) obj4;
                Object obj5 = (dk3) obj3;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ab0Var.n(th4.c, obj5, ih1Var3, 6);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                k7 k7Var = (k7) obj3;
                int intValue4 = ((Integer) obj).intValue();
                ya4 ya4Var = (ya4) obj2;
                if (!((za4) obj4).b.c(ya4Var.f)) {
                    k7Var.i(intValue4, ya4Var);
                    k7Var.u.c(t45Var);
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Resources resources = (Resources) obj4;
                String str = (String) obj;
                int intValue5 = ((Integer) obj2).intValue();
                str.getClass();
                int identifier = resources.getIdentifier(str, "drawable", (String) obj3);
                if (identifier == 0) {
                    return null;
                }
                try {
                    k24Var = resources.getDrawableForDensity(identifier, intValue5, null);
                } catch (Throwable th) {
                    k24Var = new k24(th);
                }
                return (Drawable) (k24Var instanceof k24 ? null : k24Var);
            case 5:
                ((Integer) obj2).getClass();
                mj.j((s01) obj4, (bg1) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 6:
                w83 w83Var = (w83) obj4;
                bk bkVar = (bk) obj3;
                ih1 ih1Var4 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    String str2 = (String) w83Var.getValue();
                    boolean f2 = ih1Var4.f(w83Var);
                    Object P2 = ih1Var4.P();
                    if (f2 || P2 == g70Var) {
                        P2 = new uc(w83Var, b2);
                        ih1Var4.m0(P2);
                    }
                    bg1 bg1Var = (bg1) P2;
                    String str3 = bkVar.h;
                    if (str3 == null) {
                        str3 = bkVar.b;
                    }
                    iz6.a(str2, bg1Var, str3, null, 0, ih1Var4, 0, 24);
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ik.b((String) obj4, (g53) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                w83 w83Var2 = (w83) obj3;
                kf2 kf2Var = (kf2) obj;
                vy3 vy3Var = (vy3) obj2;
                kf2Var.getClass();
                vy3Var.getClass();
                if (!((um) obj4).d.contains(kf2Var)) {
                    w83Var2.setValue(new dm3(kf2Var, vy3Var));
                }
                return t45Var;
            case 9:
                ((Integer) obj2).getClass();
                y50.b((o50) obj4, (si1) obj3, d53Var, (ih1) obj, e44.Z(1));
                return t45Var;
            case 10:
                w83 w83Var3 = (w83) obj4;
                w83 w83Var4 = (w83) obj3;
                xs3 xs3Var = (xs3) obj;
                qc3 qc3Var = (qc3) obj2;
                xs3Var.getClass();
                xs3Var.a();
                qc3 qc3Var2 = (qc3) w83Var3.getValue();
                long floatToRawIntBits = qc3Var2 != null ? qc3Var2.a : (Float.floatToRawIntBits(Float.intBitsToFloat((int) (((rh4) w83Var4.getValue()).a >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (((rh4) w83Var4.getValue()).a & 4294967295L)) / 2.0f) & 4294967295L);
                w83Var3.setValue(new qc3((Float.floatToRawIntBits(b33.x(Float.intBitsToFloat((int) (qc3Var.a & 4294967295L)) + Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)), 0.0f, Float.intBitsToFloat((int) (((rh4) w83Var4.getValue()).a & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(b33.x(Float.intBitsToFloat((int) (qc3Var.a >> 32)) + Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), 0.0f, Float.intBitsToFloat((int) (((rh4) w83Var4.getValue()).a >> 32)))) << 32)));
                return t45Var;
            case 11:
                ((Integer) obj2).getClass();
                ((he0) obj4).a((ge0) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case w17.c /* 12 */:
                ArrayList arrayList = (ArrayList) obj4;
                bg1 bg1Var2 = (bg1) obj3;
                ih1 ih1Var5 = (ih1) obj;
                int intValue7 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue7 & 1, (intValue7 & 3) != 2)) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        re0 re0Var = (re0) obj6;
                        String d = ho4.d(cg0.y(re0Var), ih1Var5);
                        d52 x = cg0.x(re0Var);
                        boolean f3 = ih1Var5.f(bg1Var2) | ih1Var5.d(re0Var.ordinal());
                        Object P3 = ih1Var5.P();
                        if (f3 || P3 == g70Var) {
                            P3 = new jf0(bg1Var2, re0Var, (byte) 1);
                            ih1Var5.m0(P3);
                        }
                        vl1.c(d, null, null, (zf1) P3, false, x, 0L, null, uw5.c, ih1Var5, 100663296, 214);
                    }
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case 13:
                eg0 eg0Var = (eg0) obj3;
                float floatValue = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                ((bz3) obj4).o += floatValue;
                if (eg0Var != null) {
                    eg0Var.a(floatValue);
                }
                return t45Var;
            case 14:
                y4 y4Var = (y4) obj4;
                qg0 qg0Var = (qg0) obj3;
                re0 re0Var2 = (re0) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                re0Var2.getClass();
                String str4 = booleanValue ? "remove" : "add";
                String lowerCase = re0Var2.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                s13 s13Var = new s13();
                s13Var.put("action", str4);
                s13Var.put("control", lowerCase);
                y4Var.a(new c5("control_edit", s13Var.b()));
                kp0.M(x92.D(qg0Var), null, new mg0((Object) qg0Var, (Object) re0Var2, booleanValue, (ne0) null, (byte) 0), 3);
                return t45Var;
            case ho4.e /* 15 */:
                ht4 ht4Var = (ht4) obj4;
                ut4 ut4Var = (ut4) obj3;
                ih1 ih1Var6 = (ih1) obj;
                int intValue8 = ((Integer) obj2).intValue();
                if (ih1Var6.U(intValue8 & 1, (intValue8 & 3) != 2)) {
                    boolean f4 = ih1Var6.f(ht4Var);
                    Object P4 = ih1Var6.P();
                    if (f4 || P4 == g70Var) {
                        P4 = mj4.b(new je(0, ht4Var, ht4.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, (byte) 6));
                        ih1Var6.m0(P4);
                    }
                    vq0.a(ut4Var, (gt4) ((hn4) P4).getValue(), ih1Var6, 0);
                } else {
                    ih1Var6.X();
                }
                return t45Var;
            case 16:
                ((Integer) obj2).getClass();
                vq0.a((ut4) obj4, (gt4) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 17:
                bk bkVar2 = (bk) obj;
                bkVar2.getClass();
                ((g11) obj4).Y();
                bg1 bg1Var3 = (bg1) ((w83) obj3).getValue();
                if (bg1Var3 != null) {
                    bg1Var3.k(bkVar2);
                }
                return t45Var;
            case 18:
                qc1 qc1Var = (qc1) obj4;
                w83 w83Var5 = (w83) obj3;
                ih1 ih1Var7 = (ih1) obj;
                int intValue9 = ((Integer) obj2).intValue();
                if (ih1Var7.U(intValue9 & 1, (intValue9 & 3) != 2)) {
                    String str5 = (String) w83Var5.getValue();
                    String d2 = ho4.d(2131755728, ih1Var7);
                    g53 V = kp0.V(w16.b(d53Var, qc1Var), "feedbackField");
                    boolean f5 = ih1Var7.f(w83Var5);
                    Object P5 = ih1Var7.P();
                    if (f5 || P5 == g70Var) {
                        P5 = new uc(w83Var5, (byte) 15);
                        ih1Var7.m0(P5);
                    }
                    iz6.a(str5, (bg1) P5, d2, V, 5, ih1Var7, 24576, 0);
                } else {
                    ih1Var7.X();
                }
                return t45Var;
            case 19:
                i63 i63Var = (i63) obj4;
                ih1 ih1Var8 = (ih1) obj;
                int intValue10 = ((Integer) obj2).intValue();
                if (ih1Var8.U(intValue10 & 1, (intValue10 & 3) != 2)) {
                    i63Var.a.e(obj3, ih1Var8, 0);
                } else {
                    ih1Var8.X();
                }
                return t45Var;
            case 20:
                ((Integer) obj2).getClass();
                g26.a((zf1) obj4, (g53) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 21:
                jd5 jd5Var = (jd5) obj4;
                bg1 bg1Var4 = (bg1) obj3;
                ih1 ih1Var9 = (ih1) obj;
                int intValue11 = ((Integer) obj2).intValue();
                if (ih1Var9.U(intValue11 & 1, (intValue11 & 3) != 2)) {
                    for (Object obj7 : jd5Var.a) {
                        int i3 = i + 1;
                        if (i < 0) {
                            w70.g0();
                            throw null;
                        }
                        String f6 = sq1.f((vg4) obj7, ih1Var9);
                        boolean f7 = ih1Var9.f(bg1Var4) | ih1Var9.f(jd5Var) | ih1Var9.d(i);
                        Object P6 = ih1Var9.P();
                        if (f7 || P6 == g70Var) {
                            P6 = new oq1(bg1Var4, jd5Var, i, (byte) 1);
                            ih1Var9.m0(P6);
                        }
                        vl1.a(f6, (zf1) P6, null, false, false, ih1Var9, 0, 28);
                        i = i3;
                    }
                } else {
                    ih1Var9.X();
                }
                return t45Var;
            case 22:
                ((Integer) obj2).getClass();
                ps1.o((ZonedDateTime) obj4, (e70) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 23:
                bk bkVar3 = (bk) obj;
                vy3 vy3Var2 = (vy3) obj2;
                bkVar3.getClass();
                vy3Var2.getClass();
                ((zn) obj4).a.g(bkVar3.a, kp0.X(vy3Var2), (Bundle) ((bg1) obj3).k(vy3Var2));
                return t45Var;
            case 24:
                ((Integer) obj2).getClass();
                ps1.a((ZonedDateTime) obj4, (ZonedDateTime) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 25:
                ((Integer) obj2).getClass();
                ps1.b((ZonedDateTime) obj4, (cw0) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 26:
                ((Integer) obj2).getClass();
                ps1.n((hi0) obj4, (ZonedDateTime) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 27:
                xs3 xs3Var2 = (xs3) obj;
                ((Float) obj2).getClass();
                xs3Var2.getClass();
                xs3Var2.a();
                Float valueOf = Float.valueOf(b33.x(Float.intBitsToFloat((int) (xs3Var2.c >> 32)) / ((int) (((xq4) ((ct3) obj4)).M >> 32)), 0.0f, 1.0f));
                t11 t11Var = ps1.a;
                ((w83) obj3).setValue(valueOf);
                return t45Var;
            case 28:
                String str6 = (String) obj;
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                str6.getClass();
                kp0.M((ai0) obj4, null, new mg0(obj3, (Object) str6, booleanValue2, (ne0) null, (byte) 2), 3);
                return t45Var;
            default:
                String str7 = (String) obj4;
                u32 u32Var = (u32) obj3;
                ih1 ih1Var10 = (ih1) obj;
                int intValue12 = ((Integer) obj2).intValue();
                if (ih1Var10.U(intValue12 & 1, (intValue12 & 3) != 2)) {
                    if (x92.j(str7, u32Var.a)) {
                        ih1Var10.d0(1363676628);
                        o26.c(0, ih1Var10);
                    } else {
                        ih1Var10.d0(-675691724);
                    }
                    ih1Var10.q(false);
                } else {
                    ih1Var10.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ kk3(Resources resources, String str, x8 x8Var) {
        this.o = (byte) 4;
        this.q = resources;
        this.p = str;
    }

    public /* synthetic */ kk3(Object obj, Object obj2, byte b) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
    }

    public /* synthetic */ kk3(Object obj, Object obj2, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
    }
}
