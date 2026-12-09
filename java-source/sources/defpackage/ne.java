package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ne implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ ne(y4 y4Var, bg1 bg1Var, w83 w83Var, String str) {
        this.o = (byte) 14;
        this.p = y4Var;
        this.r = bg1Var;
        this.q = w83Var;
        this.s = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v20, types: [pg1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [ne0] */
    /* JADX WARN: Type inference failed for: r7v5, types: [ok2] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        vy3 vy3Var;
        byte b = this.o;
        byte b2 = 2;
        byte b3 = 26;
        int i = 0;
        gz1 gz1Var = null;
        byte b4 = 1;
        t45 t45Var = t45.a;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.q;
        Object obj5 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                re reVar = (re) obj5;
                gg ggVar = (gg) obj4;
                bg1 bg1Var = (bg1) obj3;
                az3 az3Var = (az3) obj2;
                eg egVar = (eg) obj;
                gg ggVar2 = reVar.c;
                ig6.i(egVar, ggVar2);
                tm3 tm3Var = egVar.e;
                Object b5 = reVar.b(tm3Var.getValue());
                if (x92.j(b5, tm3Var.getValue())) {
                    if (bg1Var != null) {
                        bg1Var.k(reVar);
                        break;
                    }
                } else {
                    ggVar2.p.setValue(b5);
                    ggVar.p.setValue(b5);
                    if (bg1Var != null) {
                        bg1Var.k(reVar);
                    }
                    egVar.a();
                    az3Var.o = true;
                    break;
                }
                break;
            case 1:
                gm2 gm2Var = (gm2) obj;
                gm2Var.getClass();
                s52 s52Var = ((gq2) obj5).b;
                gm2Var.d0(s52Var.size(), new na(new w5((byte) 26), s52Var, (byte) 6), new jj(s52Var, (byte) 4), new ab0(-1117249557, true, new pm(s52Var, (s32) obj4, (pg1) obj3, (pg1) obj2, (byte) 0)));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                bk bkVar = (bk) obj5;
                pg1 pg1Var = (pg1) obj4;
                w83 w83Var = (w83) obj2;
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.d(hb4Var, bkVar.b);
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, null, new yl((pg1) obj3, bkVar, w83Var, (byte) 2));
                if (pg1Var != null) {
                    hb4Var.b(sa4.c, new r1(null, new yl(pg1Var, bkVar, w83Var, (byte) 3)));
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                List list = (List) obj5;
                gm2 gm2Var2 = (gm2) obj;
                gm2Var2.getClass();
                gm2Var2.d0(list.size(), new jj(new mn((byte) 13), list), new jj(list, (byte) 6), new ab0(-1117249557, true, new pm(list, (String) obj4, (s32) obj2, (bg1) obj3)));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Context context = (Context) obj4;
                b32 b32Var = (b32) obj3;
                String str = (String) obj2;
                Intent intent = (Intent) obj;
                intent.getClass();
                ((zf1) obj5).a();
                ?? r0 = false;
                while (intent != null && r0 == false) {
                    r0 = pl6.b(context, intent) == me2.o;
                    if (r0 == false) {
                        ComponentName componentName = rg0.d;
                        ComponentName componentName2 = rg0.b;
                        ComponentName component = intent.getComponent();
                        if (x92.j(component, rg0.a)) {
                            intent = new Intent().setComponent(componentName2);
                        } else if (x92.j(component, componentName2)) {
                            intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        } else if (x92.j(component, rg0.c)) {
                            intent = new Intent().setComponent(componentName);
                        } else if (x92.j(component, componentName)) {
                            intent = new Intent("android.settings.WIRELESS_SETTINGS");
                        } else if (x92.j(component, rg0.e)) {
                            intent = new Intent("android.media.action.STILL_IMAGE_CAMERA");
                        } else {
                            String action = intent.getAction();
                            if (action != null) {
                                switch (action.hashCode()) {
                                    case 205844698:
                                        if (action.equals("android.settings.VPN_SETTINGS")) {
                                            intent = new Intent("android.settings.WIRELESS_SETTINGS");
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 464243859:
                                        if (action.equals("android.settings.panel.action.INTERNET_CONNECTIVITY")) {
                                            intent = new Intent("android.settings.WIRELESS_SETTINGS");
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1193780471:
                                        if (action.equals("android.settings.CAST_SETTINGS")) {
                                            intent = new Intent("android.settings.WIRELESS_SETTINGS");
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 2057152695:
                                        if (action.equals("android.settings.panel.action.WIFI")) {
                                            intent = new Intent("android.settings.WIFI_SETTINGS");
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            }
                            intent = null;
                        }
                    }
                }
                if (r0 == false && b32Var != null) {
                    b32Var.a(str, true);
                    break;
                }
                break;
            case 5:
                vp2 vp2Var = (vp2) obj5;
                fv4 fv4Var = (fv4) obj4;
                bv4 bv4Var = (bv4) obj3;
                j52 j52Var = (j52) obj2;
                if (vp2Var.b()) {
                    q72 q72Var = vp2Var.d;
                    yg0 yg0Var = vp2Var.v;
                    yg0 yg0Var2 = vp2Var.w;
                    ez3 ez3Var = new ez3();
                    cy2 cy2Var = new cy2(q72Var, yg0Var, ez3Var, (byte) 13);
                    xr3 xr3Var = fv4Var.a;
                    xr3Var.h(bv4Var, j52Var, cy2Var, yg0Var2);
                    jv4 jv4Var = new jv4(fv4Var, xr3Var);
                    fv4Var.b.set(jv4Var);
                    ez3Var.o = jv4Var;
                    vp2Var.e = jv4Var;
                }
                break;
            case 6:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                h01.w(h01Var, (ha) obj5, (bs2) obj4, 0.0f, null, 60);
                h01.E(h01Var, (ha) obj3, b80.b(0.35f, b80.d), 0.0f, (to4) obj2, 52);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ?? r02 = (pg1) obj5;
                g11 g11Var = (g11) obj4;
                w83 w83Var2 = (w83) obj3;
                w83 w83Var3 = (w83) obj2;
                String str2 = (String) obj;
                str2.getClass();
                if (!((Boolean) w83Var2.getValue()).booleanValue()) {
                    if (r02 == null || ko4.C(str2)) {
                        kn4 kn4Var = g11Var.j;
                        kn4Var.getClass();
                        kn4Var.k(null, str2);
                        break;
                    } else {
                        w83Var2.setValue(Boolean.TRUE);
                        ok2 ok2Var = (ok2) w83Var3.getValue();
                        if (ok2Var != null) {
                            r7 = ok2Var.e0() ? ok2Var : 0;
                            if (r7 != 0) {
                                vy3Var = w70.p(r7, true);
                                r02.f(str2, vy3Var);
                                break;
                            }
                        }
                        vy3Var = vy3.e;
                        r02.f(str2, vy3Var);
                    }
                }
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                y4 y4Var = (y4) obj5;
                u32 u32Var = (u32) obj;
                u32Var.getClass();
                Map singletonMap = Collections.singletonMap("action", "used");
                singletonMap.getClass();
                y4Var.a(new c5("icon_pack_offer", singletonMap));
                y4Var.a(t57.A("icon_pack", "custom"));
                ((w83) obj3).setValue(null);
                kp0.M((ai0) obj4, null, new gy1((gk2) obj2, u32Var, (ne0) r7, b2), 3);
                break;
            case 9:
                c72 c72Var = (c72) obj4;
                bz3 bz3Var = (bz3) obj3;
                ai0 ai0Var = (ai0) obj2;
                long longValue = ((Long) obj).longValue();
                hn4 hn4Var = (hn4) ((w83) obj5).getValue();
                long longValue2 = hn4Var != null ? ((Number) hn4Var.getValue()).longValue() : longValue;
                long j = c72Var.c;
                z83 z83Var = c72Var.a;
                if (j == Long.MIN_VALUE || bz3Var.o != ig6.h(ai0Var.j())) {
                    c72Var.c = longValue;
                    Object[] objArr = z83Var.o;
                    int i2 = z83Var.q;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ((b72) objArr[i3]).t = true;
                    }
                    bz3Var.o = ig6.h(ai0Var.j());
                }
                float f = bz3Var.o;
                if (f == 0.0f) {
                    Object[] objArr2 = z83Var.o;
                    int i4 = z83Var.q;
                    while (i < i4) {
                        b72 b72Var = (b72) objArr2[i];
                        b72Var.q.setValue(b72Var.r.c);
                        b72Var.t = true;
                        i++;
                    }
                    break;
                } else {
                    long j2 = (long) ((longValue2 - c72Var.c) / f);
                    Object[] objArr3 = z83Var.o;
                    int i5 = z83Var.q;
                    boolean z = true;
                    for (int i6 = 0; i6 < i5; i6++) {
                        b72 b72Var2 = (b72) objArr3[i6];
                        boolean z2 = b72Var2.s;
                        if (!z2) {
                            b72Var2.v.b.setValue(Boolean.FALSE);
                            if (b72Var2.t) {
                                b72Var2.t = false;
                                b72Var2.u = j2;
                            }
                            long j3 = j2 - b72Var2.u;
                            b72Var2.q.setValue(b72Var2.r.b(j3));
                            z2 = b72Var2.r.g(j3);
                            b72Var2.s = z2;
                        }
                        if (!z2) {
                            z = false;
                        }
                    }
                    c72Var.d.setValue(Boolean.valueOf(!z));
                    break;
                }
                break;
            case 10:
                tu0 tu0Var = (tu0) obj5;
                vy3 vy3Var2 = (vy3) obj4;
                ((tu0) obj).getClass();
                break;
            case 11:
                List list2 = (List) obj5;
                cz3 cz3Var = (cz3) obj4;
                List list3 = (List) obj3;
                pm2 pm2Var = (pm2) obj2;
                vu3 vu3Var = (vu3) obj;
                fp4 fp4Var = vu3Var.e;
                int d = fp4Var != null ? fp4Var.d() : 0;
                int i7 = 0;
                while (i < d) {
                    li3 li3Var = pm2Var.r;
                    fp4 fp4Var2 = vu3Var.e;
                    i7 += (int) (li3Var == li3.o ? (fp4Var2 != null ? fp4Var2.c(i) : 0L) & 4294967295L : (fp4Var2 != null ? fp4Var2.c(i) : 0L) >> 32);
                    i++;
                }
                if (list2 != null) {
                    list2.add(Integer.valueOf(i7));
                }
                if (cz3Var.o != list3.size()) {
                    cz3Var.o++;
                    break;
                }
                break;
            case w17.c /* 12 */:
                bv2 bv2Var = (bv2) obj5;
                pm3 pm3Var = bv2Var.c;
                bz3 bz3Var2 = (bz3) obj3;
                bv2Var.k = true;
                ((az3) obj2).o = bv2Var.b();
                kp0.M((ai0) obj4, null, new iv2(bv2Var, r7, b4), 1);
                float floatValue = ((Number) bv2Var.a.d()).floatValue();
                pm3 pm3Var2 = bv2Var.d;
                if (floatValue < (-pm3Var2.h())) {
                    floatValue = (-pm3Var2.h()) - mv2.c((-pm3Var2.h()) - floatValue, bv2Var.j);
                } else if (floatValue > pm3Var.h()) {
                    floatValue = mv2.c(floatValue - pm3Var.h(), bv2Var.j) + pm3Var.h();
                }
                bz3Var2.o = floatValue;
                break;
            case 13:
                bz3 bz3Var3 = (bz3) obj5;
                h63 h63Var = (h63) obj4;
                v84 v84Var = (v84) obj3;
                l9 l9Var = (l9) obj2;
                eg egVar2 = (eg) obj;
                float floatValue2 = ((Number) egVar2.e.getValue()).floatValue() - bz3Var3.o;
                if (!zk1.i(floatValue2)) {
                    if (!zk1.i(floatValue2 - h63Var.d(v84Var, floatValue2))) {
                        egVar2.a();
                        break;
                    } else {
                        bz3Var3.o += floatValue2;
                    }
                }
                if (((Boolean) l9Var.k(Float.valueOf(bz3Var3.o))).booleanValue()) {
                    egVar2.a();
                    break;
                }
                break;
            case 14:
                y4 y4Var2 = (y4) obj5;
                bg1 bg1Var2 = (bg1) obj3;
                w83 w83Var4 = (w83) obj4;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                str4.getClass();
                if (!str4.equals((String) w83Var4.getValue())) {
                    w83Var4.setValue(str4);
                    String str5 = str4.equals(str3) ? null : str4;
                    y4Var2.a(new c5("setting_change", v23.Z(new dm3("setting", "language"), new dm3("value", str5 == null ? "system" : str5), new dm3("source", "setup"))));
                    bg1Var2.k(str5);
                    break;
                }
                break;
            case ho4.e /* 15 */:
                w83 w83Var5 = (w83) obj5;
                w83 w83Var6 = (w83) obj4;
                w83 w83Var7 = (w83) obj3;
                w83 w83Var8 = (w83) obj2;
                t11 t11Var = ng3.a;
                if (((Boolean) w83Var5.getValue()).booleanValue()) {
                    ng3.f(w83Var5, w83Var6, w83Var7);
                    break;
                } else {
                    w83Var8.setValue(Boolean.TRUE);
                    break;
                }
            case 16:
                String str6 = (String) obj;
                str6.getClass();
                Map singletonMap2 = Collections.singletonMap("kind", "feature_suggestion");
                singletonMap2.getClass();
                ((y4) obj5).a(new c5("feedback_send", singletonMap2));
                ((w83) obj2).setValue(null);
                ((pg1) obj3).f((z61) obj4, str6);
                break;
            case 17:
                hm4 hm4Var = (hm4) obj5;
                y4 y4Var3 = (y4) obj4;
                b32 b32Var2 = (b32) obj3;
                String str7 = (String) obj2;
                sn snVar = (sn) obj;
                snVar.getClass();
                ol4 ol4Var = (ol4) hm4Var.j.getValue();
                if (ol4Var != null) {
                    bk bkVar2 = ol4Var.a;
                    hm4Var.X();
                    kp0.M(x92.D(hm4Var), null, new oj4(hm4Var, snVar, bkVar2, null, (byte) 1), 3);
                }
                Map singletonMap3 = Collections.singletonMap("action", "pin");
                singletonMap3.getClass();
                y4Var3.a(new c5("shortcut_pin", singletonMap3));
                if (b32Var2 != null) {
                    b32Var2.a(str7, false);
                    break;
                }
                break;
            case 18:
                xh4 xh4Var = (xh4) obj5;
                gv0 gv0Var = (gv0) obj4;
                w83 w83Var9 = (w83) obj2;
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                if (((rm3) obj3).h() >= 0 && !xh4Var.e.isEmpty()) {
                    if (gv0Var == null) {
                        xh4Var.b(h01Var2, null);
                        break;
                    } else {
                        xh4Var.b(h01Var2, Boolean.FALSE);
                        ((m95) gv0Var).a(h01Var2, o35.i(((qc3) w83Var9.getValue()).a, h01Var2.d()), new iv0());
                        xh4Var.b(h01Var2, Boolean.TRUE);
                        break;
                    }
                }
                break;
            case 19:
                y4 y4Var4 = (y4) obj4;
                w83 w83Var10 = (w83) obj3;
                w83 w83Var11 = (w83) obj2;
                ((fr2) obj).getClass();
                w83Var10.setValue(Boolean.valueOf(((jk5) obj5).d.e()));
                if (((Boolean) w83Var11.getValue()).booleanValue()) {
                    w83Var11.setValue(Boolean.FALSE);
                    y4Var4.a(t57.w(ro3.r, ((Boolean) w83Var10.getValue()).booleanValue(), 4));
                }
                break;
            case 20:
                Integer num = (Integer) obj;
                num.getClass();
                ((jk5) obj5).c0(new pj4(num, r7, b3));
                ((w83) obj4).setValue(num);
                ((w83) obj3).setValue(Boolean.FALSE);
                ((w83) obj2).setValue(Boolean.TRUE);
                break;
            case 21:
                p12 p12Var = (p12) obj5;
                fy4 fy4Var = (fy4) obj4;
                jk5 jk5Var = (jk5) obj3;
                ld1 ld1Var = (ld1) obj2;
                jz1 jz1Var = (jz1) obj;
                ws2 x = w70.x();
                if (fy4Var == fy4.s) {
                    oz1 h = jz1Var.h(p12Var.getId());
                    if (h instanceof mz1) {
                        mz1 mz1Var = (mz1) h;
                        gz1Var = (gz1) v70.x0(mz1Var.b - 1, ((pz1) jz1Var.a.get(mz1Var.a)).b);
                    } else if (h instanceof kz1) {
                        gz1Var = (gz1) v70.x0(((kz1) h).a - 1, jz1Var.b);
                    }
                    if (gz1Var != null) {
                        x.add(jk5Var.Z(gz1Var));
                    }
                }
                gz1 b6 = jz1Var.b(p12Var.getId());
                if (b6 != null) {
                    x.add(jk5Var.Z(b6));
                }
                break;
            case 22:
                HashMap hashMap = (HashMap) obj5;
                p12 p12Var2 = (p12) obj4;
                tt1 tt1Var = (tt1) obj3;
                ok2 ok2Var2 = (ok2) obj;
                ge.p(ok2Var2, ok2Var2, true, (w83) obj2);
                if (hashMap != null) {
                    hashMap.put(Long.valueOf(p12Var2.getId()), new ed5(o35.i(ok2Var2.j(0L), x92.j0(ok2Var2.S())), tt1Var));
                    break;
                }
                break;
            default:
                ((bz3) obj5).o = 0.0f;
                ((bz3) obj4).o = 0.0f;
                jk4 jk4Var = ((gd5) obj3).b;
                t11 t11Var2 = fl5.a;
                ((w83) obj2).setValue(jk4Var);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ne(bv2 bv2Var, az3 az3Var, ai0 ai0Var, bz3 bz3Var) {
        this.o = (byte) 12;
        this.p = bv2Var;
        this.s = az3Var;
        this.q = ai0Var;
        this.r = bz3Var;
    }

    public /* synthetic */ ne(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }

    public /* synthetic */ ne(ArrayList arrayList, cz3 cz3Var, List list, int i, pm2 pm2Var) {
        this.o = (byte) 11;
        this.p = arrayList;
        this.q = cz3Var;
        this.r = list;
        this.s = pm2Var;
    }

    public /* synthetic */ ne(List list, String str, s32 s32Var, bg1 bg1Var) {
        this.o = (byte) 3;
        this.p = list;
        this.q = str;
        this.s = s32Var;
        this.r = bg1Var;
    }
}
