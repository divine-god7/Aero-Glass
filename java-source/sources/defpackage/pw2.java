package defpackage;

import android.app.RemoteAction;
import android.graphics.RectF;
import android.view.textclassifier.TextClassification;
import com.siddastic.launcher.HomeActivity;
import com.siddastic.launcher.lock.LockScreenActivity;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pw2 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ pw2(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        boolean i;
        h11 h11Var;
        byte b = this.o;
        byte b2 = 7;
        byte b3 = 2;
        byte b4 = 1;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                r12 r12Var = (r12) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i2 = LockScreenActivity.z0;
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    or4.d(r12Var, th4.c, 0.0f, false, ih1Var, 48, 12);
                } else {
                    ih1Var.X();
                }
                return t45.a;
            case 1:
                vy3 d = i16.d((RectF) obj);
                vy3 d2 = i16.d((RectF) obj2);
                switch (((g24) obj3).o) {
                    case 10:
                        i = d.i(d2);
                        break;
                    default:
                        i = d2.a(d.c());
                        break;
                }
                return Boolean.valueOf(i);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                vs6.d((tu4) obj3, (ih1) obj, e44.Z(1));
                return t45.a;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ij3 ij3Var = (ij3) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    vl1.a(ho4.d(2131755613, ih1Var2), (zf1) ij3Var.c, kp0.V(d53.a, "gesturesTurnOnOverlays"), false, false, ih1Var2, 384, 24);
                } else {
                    ih1Var2.X();
                }
                return t45.a;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ih1 ih1Var3 = (ih1) obj;
                ((Integer) obj2).getClass();
                ih1Var3.d0(666084174);
                String str = ((ot4) obj3).b;
                ih1Var3.q(false);
                return str;
            case 5:
                g11 g11Var = (g11) obj3;
                bk bkVar = (bk) obj;
                String str2 = (String) obj2;
                bkVar.getClass();
                str2.getClass();
                nj njVar = new nj(bkVar, str2);
                g11Var.X();
                kn4 kn4Var = g11Var.h;
                kn4Var.getClass();
                kn4Var.k(null, njVar);
                return t45.a;
            case 6:
                qg1 qg1Var = (qg1) obj3;
                Object obj4 = x44.a;
                ih1 ih1Var4 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    qg1Var.e(obj4, ih1Var4, 0);
                } else {
                    ih1Var4.X();
                }
                return t45.a;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ps1.t((ay) obj3, (ih1) obj, e44.Z(1));
                return t45.a;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                ps1.I((lc5) obj3, (ih1) obj, e44.Z(1));
                return t45.a;
            case 9:
                HomeActivity homeActivity = (HomeActivity) obj3;
                uq1 uq1Var = (uq1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                int i3 = HomeActivity.J0;
                uq1Var.getClass();
                y4 u = homeActivity.u();
                String lowerCase = uq1Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Map singletonMap = Collections.singletonMap("kind", lowerCase);
                singletonMap.getClass();
                u.a(new c5("widget_add", singletonMap));
                kp0.M(n63.w(homeActivity), null, new mm(homeActivity, uq1Var, intValue4, null, (byte) 1), 3);
                return t45.a;
            case 10:
                ((Integer) obj2).getClass();
                qy1.C((fb5) obj3, (ih1) obj, e44.Z(1));
                return t45.a;
            case 11:
                u32 u32Var = (u32) obj3;
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    q07.b(u32Var.a, ih1Var5, 0);
                } else {
                    ih1Var5.X();
                }
                return t45.a;
            case w17.c /* 12 */:
                b62 b62Var = (b62) obj3;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                b62Var.D.e.i(floatValue);
                o35.P(b62Var);
                return t45.a;
            case 13:
                ((Integer) obj2).getClass();
                ((c72) obj3).a(e44.Z(1), (ih1) obj);
                return t45.a;
            case 14:
                float floatValue2 = ((Float) obj).floatValue();
                float floatValue3 = ((Float) obj2).floatValue();
                m95 m95Var = (m95) ((gv0) obj3);
                bv0 b5 = m95Var.b();
                if (b5 == null || (h11Var = (h11) m95Var.a.a()) == null) {
                    return null;
                }
                if (!h11Var.a.equals(b5.c)) {
                    h11Var = null;
                }
                if (h11Var == null) {
                    return null;
                }
                vy3 vy3Var = b5.b;
                float f = vy3Var.c;
                float f2 = vy3Var.a;
                long j = h11Var.b;
                long j2 = h11Var.c;
                qx4 qx4Var = new qx4(b5, b3);
                float f3 = (int) (j >> 32);
                float f4 = (int) (j2 >> 32);
                Float f5 = (Float) qx4Var.f(Float.valueOf(b33.x((((floatValue2 + f3) / f4) - f2) / (f - f2), 0.0f, 1.0f)), Float.valueOf(b33.x((((floatValue3 + f3) / f4) - f2) / (f - f2), 0.0f, 1.0f)));
                if (f5 == null) {
                    return null;
                }
                float floatValue4 = f5.floatValue();
                float f6 = vy3Var.b;
                return Float.valueOf(((((vy3Var.d - f6) * floatValue4) + f6) * ((int) (j2 & 4294967295L))) - ((int) (4294967295L & j)));
            case ho4.e /* 15 */:
                ((cu4) obj3).e(((qc3) obj2).a);
                return t45.a;
            case 16:
                i63 i63Var = (i63) obj3;
                ih1 ih1Var6 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    ih1Var6.G(i63Var, ih1Var6.l(), null, false);
                } else {
                    ih1Var6.X();
                }
                return t45.a;
            case 17:
                f73 f73Var = (f73) obj3;
                Set set = (Set) obj;
                ez3 ez3Var = new ez3();
                synchronized (f73Var.a) {
                    q83 q83Var = f73Var.b;
                    cy2 cy2Var = new cy2(set, f73Var, ez3Var, b4);
                    o35.l(1, cy2Var);
                    Object[] objArr = q83Var.b;
                    long[] jArr = q83Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j3 = jArr[i4];
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i5 = 8 - ((~(i4 - length)) >>> 31);
                                for (int i6 = 0; i6 < i5; i6++) {
                                    if ((255 & j3) < 128) {
                                        cy2Var.k(objArr[(i4 << 3) + i6]);
                                    }
                                    j3 >>= 8;
                                }
                                if (i5 != 8) {
                                }
                            }
                            if (i4 != length) {
                                i4++;
                            }
                        }
                    }
                    List list = (List) ez3Var.o;
                    if (list != null) {
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((pb4) list.get(i7)).c(t45.a);
                        }
                    }
                }
                return t45.a;
            case 18:
                ((Integer) obj2).getClass();
                ((xt3) obj3).a(e44.Z(1), (ih1) obj);
                return t45.a;
            case 19:
                m64 m64Var = (m64) obj3;
                s54 s54Var = (s54) obj;
                w83 w83Var = (w83) obj2;
                if (!(w83Var instanceof jj4)) {
                    kp.q("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                    return null;
                }
                jj4 jj4Var = (jj4) w83Var;
                Object d3 = m64Var.d(s54Var, jj4Var.getValue());
                if (d3 == null) {
                    return null;
                }
                lj4 c = jj4Var.c();
                c.getClass();
                return new tm3(d3, c);
            case 20:
                ((xs3) obj).a();
                ((dz3) obj3).o = ((qc3) obj2).a;
                return t45.a;
            case 21:
                pg1 pg1Var = (pg1) obj3;
                ih1 ih1Var7 = (ih1) obj;
                int intValue7 = ((Integer) obj2).intValue();
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 3) != 2)) {
                    Iterator it = re4.D.iterator();
                    while (it.hasNext()) {
                        re4.d((kf2) it.next(), pg1Var, ih1Var7, 0);
                    }
                } else {
                    ih1Var7.X();
                }
                return t45.a;
            case 22:
                od odVar = (od) obj3;
                ih1 ih1Var8 = (ih1) obj;
                int intValue8 = ((Integer) obj2).intValue();
                if (ih1Var8.U(intValue8 & 1, (intValue8 & 3) != 2)) {
                    String d4 = ho4.d(2131755697, ih1Var8);
                    g53 V = kp0.V(d53.a, "helpPrivacyPolicy");
                    boolean h = ih1Var8.h(odVar);
                    Object P = ih1Var8.P();
                    if (h || P == yb0.a) {
                        P = new vf3(odVar, b2);
                        ih1Var8.m0(P);
                    }
                    vl1.c(d4, V, null, (zf1) P, false, null, 0L, null, null, ih1Var8, 48, 500);
                } else {
                    ih1Var8.X();
                }
                return t45.a;
            case 23:
                hn4 hn4Var = (hn4) obj3;
                ih1 ih1Var9 = (ih1) obj;
                int intValue9 = ((Integer) obj2).intValue();
                if (ih1Var9.U(intValue9 & 1, (intValue9 & 3) != 2)) {
                    String str3 = (String) hn4Var.getValue();
                    iw4 iw4Var = uo.j;
                    long j4 = ml1.a(ih1Var9).b;
                    g53 d5 = th4.d(d53.a, 1.0f);
                    float f7 = ip1.a;
                    nv4.b(str3, kp0.V(u42.D(d5, 16.0f, re4.x), "helpLicenseText"), j4, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var9, 0, 0, 131064);
                } else {
                    ih1Var9.X();
                }
                return t45.a;
            case 24:
                kf2 kf2Var = (kf2) obj3;
                ih1 ih1Var10 = (ih1) obj;
                int intValue10 = ((Integer) obj2).intValue();
                if (ih1Var10.U(intValue10 & 1, (intValue10 & 3) != 2)) {
                    am3 a = bx5.a(rk.f(kf2Var), 0, ih1Var10);
                    o63 o63Var = ae0.a;
                    d53 d53Var = d53.a;
                    float f8 = ml1.a;
                    o35.d(a, d7.g(th4.k(d53Var, 28.0f), ux5.M(new vn1(7.0f))), null, o63Var, 0.0f, null, ih1Var10, 24632, 104);
                } else {
                    ih1Var10.X();
                }
                return t45.a;
            case 25:
                ze1 ze1Var = (ze1) obj3;
                ih1 ih1Var11 = (ih1) obj;
                int intValue11 = ((Integer) obj2).intValue();
                if (ih1Var11.U(intValue11 & 1, (intValue11 & 3) != 2)) {
                    xf6.i(ze1Var.c, ih1Var11, 0);
                } else {
                    ih1Var11.X();
                }
                return t45.a;
            case 26:
                CharSequence charSequence = (CharSequence) obj;
                int intValue12 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int B = ko4.B(charSequence, (char[]) obj3, intValue12, false);
                if (B < 0) {
                    return null;
                }
                return new dm3(Integer.valueOf(B), 1);
            case 27:
                ih1 ih1Var12 = (ih1) obj;
                ((Integer) obj2).intValue();
                ih1Var12.d0(950061013);
                String valueOf = String.valueOf(((TextClassification) obj3).getLabel());
                ih1Var12.q(false);
                return valueOf;
            case 28:
                ih1 ih1Var13 = (ih1) obj;
                ((Integer) obj2).intValue();
                ih1Var13.d0(-1376593684);
                String obj5 = ((RemoteAction) obj3).getTitle().toString();
                ih1Var13.q(false);
                return obj5;
            default:
                ((Integer) obj2).getClass();
                ((uv4) obj3).a(e44.Z(1), (ih1) obj);
                return t45.a;
        }
    }

    public /* synthetic */ pw2(Object obj, int i, byte b) {
        this.o = b;
        this.p = obj;
    }
}
