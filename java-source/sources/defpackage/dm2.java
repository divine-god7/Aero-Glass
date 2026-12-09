package defpackage;

import android.app.KeyguardManager;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import com.siddastic.launcher.lock.LockScreenActivity;
import com.siddastic.launcher.overlay.OverlayService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dm2 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ dm2(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [ne0] */
    /* JADX WARN: Type inference failed for: r8v15 */
    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        boolean z;
        aw4 aw4Var;
        byte b = this.o;
        byte b2 = 15;
        g70 g70Var = yb0.a;
        byte b3 = 10;
        dt4 dt4Var = 0;
        Integer num = null;
        int i = 0;
        byte b4 = 1;
        t45 t45Var = t45.a;
        Object obj3 = this.q;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                au1 au1Var = (au1) obj4;
                mp mpVar = (mp) obj3;
                tu0 tu0Var = (tu0) obj;
                od0 od0Var = (od0) obj2;
                if (od0.h(od0Var.a) == Integer.MAX_VALUE) {
                    k72.a("LazyVerticalGrid's width should be bound by parent.");
                }
                int h = od0.h(od0Var.a);
                ArrayList a = au1Var.a(tu0Var, h, tu0Var.d0(mpVar.b()));
                int size = a.size();
                int[] iArr = new int[size];
                int size2 = a.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj5 = a.get(i2);
                    i2++;
                    iArr[i] = ((Number) obj5).intValue();
                    i++;
                }
                int[] iArr2 = new int[size];
                mpVar.i(tu0Var, h, iArr, pk2.o, iArr2);
                return new q72(iArr, iArr2, b2);
            case 1:
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((cl1) obj4).g.i(floatValue);
                o35.P((ps2) obj3);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Float) obj).getClass();
                kp0.M((ai0) obj4, null, new jv2((bv2) obj3, ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                LockScreenActivity lockScreenActivity = (LockScreenActivity) obj4;
                KeyguardManager keyguardManager = (KeyguardManager) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i3 = LockScreenActivity.z0;
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    gk2 gk2Var = lockScreenActivity.O;
                    if (gk2Var == null) {
                        x92.g0("settings");
                        throw null;
                    }
                    byte b5 = 7;
                    xf2 xf2Var = (xf2) u42.l(gk2Var.c, ih1Var, 0, 7).getValue();
                    if (xf2Var != null) {
                        boolean h2 = ih1Var.h(lockScreenActivity);
                        Object P = ih1Var.P();
                        if (h2 || P == g70Var) {
                            P = new uw2(lockScreenActivity, dt4Var, b4);
                            ih1Var.m0(P);
                        }
                        kp0.n((pg1) P, ih1Var, t45Var);
                        xb3 xb3Var = lockScreenActivity.Q;
                        if (xb3Var == null) {
                            x92.g0("dots");
                            throw null;
                        }
                        w83 l = u42.l(xb3Var.j, ih1Var, 0, 7);
                        w83 l2 = u42.l(lockScreenActivity.t().f(), ih1Var, 0, 7);
                        la5 la5Var = lockScreenActivity.N;
                        if (la5Var == null) {
                            x92.g0("wallpapers");
                            throw null;
                        }
                        w83 j = u42.j(la5Var.p, ih1Var);
                        x33 t = lockScreenActivity.t();
                        boolean h3 = ih1Var.h(lockScreenActivity);
                        Object P2 = ih1Var.P();
                        if (h3 || P2 == g70Var) {
                            P2 = new rw2(lockScreenActivity, b5);
                            ih1Var.m0(P2);
                        }
                        b33.g(t, null, (bg1) P2, ih1Var, 0);
                        Object P3 = ih1Var.P();
                        if (P3 == g70Var) {
                            P3 = new zw1((byte) 23);
                            ih1Var.m0(P3);
                        }
                        n63.a(false, (zf1) P3, ih1Var, 48, 1);
                        Boolean valueOf = Boolean.valueOf(lockScreenActivity.r());
                        boolean h4 = ih1Var.h(lockScreenActivity);
                        Object P4 = ih1Var.P();
                        if (h4 || P4 == g70Var) {
                            P4 = new j8(lockScreenActivity, dt4Var, b5);
                            ih1Var.m0(P4);
                        }
                        kp0.n((pg1) P4, ih1Var, valueOf);
                        tw4.a(true, null, false, xf2Var.B0.o, xf2Var.C0.o, d7.I(1758484447, new nw2(xf2Var, lockScreenActivity, keyguardManager, j, l, l2), ih1Var), ih1Var, 196614, 6);
                    }
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                p12 p12Var = (p12) obj;
                vy3 vy3Var = (vy3) obj2;
                p12Var.getClass();
                vy3Var.getClass();
                ((pg1) obj4).f(p12Var, vy3Var);
                ((iq3) obj3).a(p12Var);
                return t45Var;
            case 5:
                xf2 xf2Var2 = (xf2) obj4;
                OverlayService overlayService = (OverlayService) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                aj3 aj3Var = OverlayService.R;
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    y50.c(xf2Var2.R, OverlayService.T, (ns3) overlayService.K.getValue(), null, ih1Var2, 48, 8);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case 6:
                OverlayService overlayService2 = (OverlayService) obj4;
                f44 f44Var = (f44) obj3;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                aj3 aj3Var2 = OverlayService.R;
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    overlayService2.a(false, d7.I(-429888829, new my2(overlayService2, f44Var, (byte) 17), ih1Var3), ih1Var3, 48, 1);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                bz3 bz3Var = (bz3) obj4;
                float floatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                bz3Var.o += ((xo2) obj3).b.a(floatValue2 - bz3Var.o);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                String str = (String) obj;
                zf1 zf1Var = (zf1) obj2;
                str.getClass();
                Map singletonMap = Collections.singletonMap("action", str);
                singletonMap.getClass();
                ((y4) obj4).a(new c5("payment_guard", singletonMap));
                ((w83) obj3).setValue(null);
                if (zf1Var != null) {
                }
                return t45Var;
            case 9:
                z8 z8Var = (z8) obj4;
                yq3 yq3Var = (yq3) obj3;
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    d53 d53Var = d53.a;
                    g53 d = th4.d(d53Var, 1.0f);
                    float f = ip1.a;
                    g53 D = u42.D(d, 16.0f, 12.0f);
                    u44 a2 = t44.a(new np(16.0f, true, new kp((byte) 0)), g70.z, ih1Var4, 54);
                    int hashCode = Long.hashCode(ih1Var4.T);
                    to3 l3 = ih1Var4.l();
                    g53 U = w70.U(ih1Var4, D);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(gl2.g0);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(c53.t, ih1Var4, a2);
                    lo4.d(c53.s, ih1Var4, l3);
                    lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode));
                    lo4.c(ih1Var4);
                    lo4.d(c53.r, ih1Var4, U);
                    if (z8Var != null) {
                        ih1Var4.d0(-1311098403);
                        n80 n80Var = rk.a;
                        o35.e(z8Var, th4.k(d53Var, 56.0f), null, 0.0f, null, ih1Var4, 48, 248);
                        z = false;
                    } else {
                        z = false;
                        ih1Var4.d0(-1989272752);
                    }
                    ih1Var4.q(z);
                    nv4.b(yq3Var.b, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var4, 0, 0, 131070);
                    ih1Var4.q(true);
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case 10:
                ((Integer) obj2).getClass();
                re4.j((zf1) obj4, (bg1) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 11:
                ((Integer) obj2).getClass();
                re4.d((kf2) obj4, (pg1) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case w17.c /* 12 */:
                ((Integer) obj2).getClass();
                y46.a((g53) obj4, (ab0) obj3, (ih1) obj, e44.Z(49));
                return t45Var;
            case 13:
                l61 l61Var = (l61) obj4;
                s32 s32Var = (s32) obj3;
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    kf2 kf2Var = l61Var.a;
                    float f2 = ip1.a;
                    rk.b(kf2Var, s32Var, 64.0f, null, ih1Var5, 0, 8);
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case 14:
                ((Integer) obj2).getClass();
                ((av6) obj4).c((Drawable) obj3, (ih1) obj, e44.Z(49));
                return t45Var;
            case ho4.e /* 15 */:
                tu4 tu4Var = (tu4) obj4;
                ai0 ai0Var = (ai0) obj3;
                et4 et4Var = (et4) obj;
                Context context = (Context) obj2;
                boolean h5 = tu4Var.h();
                rg k = tu4Var.k();
                String str2 = k != null ? k.p : null;
                aw4 aw4Var2 = tu4Var.v;
                if (aw4Var2 != null) {
                    long j2 = aw4Var2.a;
                    kx3 kx3Var = tu4Var.b;
                    int i4 = (int) (j2 >> 32);
                    kx3Var.a(i4);
                    int i5 = (int) (j2 & 4294967295L);
                    kx3Var.a(i5);
                    aw4Var = new aw4(im4.a(i4, i5));
                } else {
                    aw4Var = null;
                }
                rr3 rr3Var = tu4Var.i;
                cy2 cy2Var = new cy2(tu4Var, ai0Var, context, b2);
                t11 t11Var = tr3.a;
                if (str2 == null || aw4Var == null || rr3Var == null) {
                    String str3 = str2;
                    cy2Var.k(et4Var);
                    if (str3 != null && aw4Var != null) {
                        hz5.a(et4Var, context, h5, str3, aw4Var.a);
                    }
                } else {
                    long j3 = aw4Var.a;
                    Object obj6 = rr3Var.h;
                    m93 m93Var = rr3Var.e;
                    if (m93Var.f()) {
                        dt4 dt4Var2 = (dt4) rr3Var.g.getValue();
                        if (dt4Var2 == null || !aw4.b(j3, dt4Var2.b) || !x92.j(str2, dt4Var2.a)) {
                            dt4Var2 = null;
                        }
                        m93Var.e(null);
                        dt4Var = dt4Var2;
                    }
                    if (dt4Var == 0) {
                        cy2Var.k(et4Var);
                    } else {
                        ArrayList arrayList = dt4Var.d;
                        TextClassification textClassification = dt4Var.c;
                        if (!textClassification.getActions().isEmpty()) {
                            et4Var.a.a(new vt4(obj6, textClassification, 0, (Drawable) arrayList.get(0)));
                        } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                            et4Var.a.a(new vt4(obj6, textClassification, -1, textClassification.getIcon()));
                        }
                        cy2Var.k(et4Var);
                        List<RemoteAction> actions = textClassification.getActions();
                        int size3 = actions.size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            actions.get(i6);
                            if (i6 > 0) {
                                et4Var.a.a(new vt4(obj6, textClassification, i6, (Drawable) arrayList.get(i6)));
                            }
                        }
                    }
                    hz5.a(et4Var, context, h5, str2, aw4Var.a);
                }
                return t45Var;
            case 16:
                ox4 ox4Var = (ox4) obj3;
                String str4 = (String) obj;
                ((Integer) obj2).getClass();
                str4.getClass();
                Bitmap decodeFile = BitmapFactory.decodeFile(new File((File) obj4, str4).getPath());
                if (decodeFile != null) {
                    return new BitmapDrawable(ox4Var.c, decodeFile);
                }
                return null;
            case 17:
                y4 y4Var = (y4) obj4;
                pg1 pg1Var = (pg1) obj3;
                Object obj7 = (String) obj;
                Boolean bool = (Boolean) obj2;
                boolean booleanValue = bool.booleanValue();
                obj7.getClass();
                y4Var.a(new c5("tip_learn", v23.Z(new dm3("tip", obj7), new dm3("action", booleanValue ? "learned" : "unlearned"))));
                pg1Var.f(obj7, bool);
                return t45Var;
            case 18:
                List list = (List) obj4;
                qm3 qm3Var = (qm3) obj3;
                ih1 ih1Var6 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    Object obj8 = list.get(qm3Var.h());
                    Object P5 = ih1Var6.P();
                    if (P5 == g70Var) {
                        P5 = new gv4(b3);
                        ih1Var6.m0(P5);
                    }
                    gj0.b(obj8, null, (bg1) P5, null, "heroDemo", null, uy5.b, ih1Var6, 1597824, 42);
                } else {
                    ih1Var6.X();
                }
                return t45Var;
            case 19:
                ((Integer) obj2).getClass();
                t85.a((s85) obj4, (u85) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 20:
                pb5 pb5Var = (pb5) obj4;
                Map map = (Map) obj3;
                ih1 ih1Var7 = (ih1) obj;
                int intValue7 = ((Integer) obj2).intValue();
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 3) != 2)) {
                    yb5.f(pb5Var, (ve1) map.get(pb5Var), false, ih1Var7, 384);
                } else {
                    ih1Var7.X();
                }
                return t45Var;
            case 21:
                ((Integer) obj2).getClass();
                yb5.b((List) obj4, (Map) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 22:
                ab0 ab0Var = (ab0) obj4;
                h4 h4Var = (h4) obj3;
                hp4 hp4Var = (hp4) obj;
                od0 od0Var2 = (od0) obj2;
                hp4Var.getClass();
                long j4 = od0Var2.a;
                long a3 = od0.a(j4, 0, 0, 0, Integer.MAX_VALUE, 3);
                List O = hp4Var.O(new ab0(-35534255, true, new be4(ab0Var, (byte) 9)), ai4.o);
                ArrayList arrayList2 = new ArrayList(w70.s(O, 10));
                Iterator it = O.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((d33) it.next()).e(a3));
                }
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    Integer valueOf2 = Integer.valueOf(((ar3) it2.next()).p);
                    while (true) {
                        num = valueOf2;
                        while (it2.hasNext()) {
                            valueOf2 = Integer.valueOf(((ar3) it2.next()).p);
                            if (num.compareTo(valueOf2) < 0) {
                                break;
                            }
                        }
                    }
                }
                int intValue8 = num != null ? num.intValue() : 0;
                boolean c = od0.c(j4);
                t31 t31Var = t31.o;
                if (c && od0.g(j4) <= 0) {
                    return hp4Var.z0(od0.h(j4), 0, t31Var, new gv4((byte) 28));
                }
                if (!od0.c(j4) || intValue8 <= od0.g(j4)) {
                    List O2 = hp4Var.O(ab0Var, ai4.p);
                    ArrayList arrayList3 = new ArrayList(w70.s(O2, 10));
                    Iterator it3 = O2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((d33) it3.next()).e(j4));
                    }
                    return hp4Var.z0(od0.h(j4), od0.g(j4), t31Var, new ug(arrayList3, (byte) 5));
                }
                float g = od0.g(j4) / intValue8;
                float f3 = g < 0.2f ? 0.2f : g;
                int h6 = (int) (od0.h(od0Var2.a) / f3);
                if (h6 < 0) {
                    j72.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
                }
                long h7 = pd0.h(0, h6, 0, Integer.MAX_VALUE);
                List O3 = hp4Var.O(ab0Var, ai4.q);
                ArrayList arrayList4 = new ArrayList(w70.s(O3, 10));
                Iterator it4 = O3.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((d33) it4.next()).e(h7));
                }
                return hp4Var.z0(od0.h(j4), od0.g(j4), t31Var, new qu0((Serializable) arrayList4, f3, (Object) h4Var, (Object) od0Var2, (Object) hp4Var, (byte) 3));
            case 23:
                ((Integer) obj2).getClass();
                xc5.b((fc5) obj4, (s32) obj3, (ih1) obj, e44.Z(1));
                return t45Var;
            case 24:
                final int intValue9 = ((Integer) obj).intValue();
                final int intValue10 = ((Integer) obj2).intValue();
                Map singletonMap2 = Collections.singletonMap("action", "move");
                singletonMap2.getClass();
                ((y4) obj4).a(new c5("page_edit", singletonMap2));
                ((jk5) obj3).Y(new bg1() { // from class: wj5
                    @Override // defpackage.bg1
                    public final Object k(Object obj9) {
                        jz1 jz1Var = (jz1) obj9;
                        jz1Var.getClass();
                        List list2 = jz1Var.a;
                        int i7 = intValue9;
                        return (i7 < 0 || i7 >= list2.size()) ? jz1Var : jz1.a(jz1Var, wz6.a(list2, i7, intValue10), null, 0, null, 14);
                    }
                });
                return t45Var;
            case 25:
                jk5 jk5Var = (jk5) obj4;
                w83 w83Var = (w83) obj3;
                p12 p12Var2 = (p12) obj;
                vy3 vy3Var2 = (vy3) obj2;
                p12Var2.getClass();
                vy3Var2.getClass();
                if (!w55.g(p12Var2) || !((vj5) w83Var.getValue()).e) {
                    kp0.M(x92.D(jk5Var), null, new en0(p12Var2, jk5Var, vy3Var2, null, (byte) 11), 3);
                }
                return t45Var;
            case 26:
                jk5 jk5Var2 = (jk5) obj3;
                ne2 ne2Var = (ne2) obj;
                ne2 ne2Var2 = (ne2) obj2;
                ne2Var.getClass();
                ne2Var2.getClass();
                return ((ld1) obj4).a(w70.R(jk5Var2.Z(ne2Var), jk5Var2.Z(ne2Var2)));
            case 27:
                ab0 ab0Var2 = (ab0) obj4;
                Object obj9 = (dn1) obj3;
                ih1 ih1Var8 = (ih1) obj;
                int intValue11 = ((Integer) obj2).intValue();
                if (ih1Var8.U(intValue11 & 1, (intValue11 & 3) != 2)) {
                    ab0Var2.e(obj9, ih1Var8, 0);
                } else {
                    ih1Var8.X();
                }
                return t45Var;
            default:
                ((Integer) obj2).getClass();
                fl5.a((vq1) obj4, (ab0) obj3, (ih1) obj, e44.Z(49));
                return t45Var;
        }
    }

    public /* synthetic */ dm2(Object obj, Object obj2, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }
}
