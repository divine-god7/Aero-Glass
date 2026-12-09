package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.media.MediaRouter2;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class l9 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ l9(zk0 zk0Var, kx3 kx3Var, bv4 bv4Var, vp2 vp2Var, ck4 ck4Var) {
        this.o = (byte) 17;
        this.q = zk0Var;
        this.r = kx3Var;
        this.p = bv4Var;
        this.s = vp2Var;
        this.t = ck4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [ne0] */
    /* JADX WARN: Type inference failed for: r12v1, types: [x75] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r1v52, types: [java.lang.Object] */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        MediaRouter2 mediaRouter2;
        boolean showSystemOutputSwitcher;
        Collection X;
        Object value;
        h01 h01Var;
        switch (this.o) {
            case u42.s /* 0 */:
                bv4 bv4Var = (bv4) this.p;
                p9 p9Var = (p9) this.q;
                j52 j52Var = (j52) this.r;
                cy2 cy2Var = (cy2) this.s;
                bg1 bg1Var = (bg1) this.t;
                wp2 wp2Var = (wp2) obj;
                pp2 pp2Var = p9Var.a;
                wp2Var.h = bv4Var;
                wp2Var.i = j52Var;
                wp2Var.c = cy2Var;
                wp2Var.d = bg1Var;
                wp2Var.e = pp2Var != null ? pp2Var.D : null;
                wp2Var.f = pp2Var != null ? pp2Var.E : null;
                wp2Var.g = pp2Var != null ? (x75) x92.s(pp2Var, qc0.t) : 0;
                break;
            case 1:
                xt3 xt3Var = (xt3) this.p;
                zf1 zf1Var = (zf1) this.q;
                au3 au3Var = (au3) this.r;
                String str = (String) this.s;
                pk2 pk2Var = (pk2) this.t;
                xt3Var.D.addView(xt3Var, xt3Var.E);
                xt3Var.m(zf1Var, au3Var, str, pk2Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                eg0 eg0Var = (eg0) this.p;
                ai0 ai0Var = (ai0) this.q;
                bz3 bz3Var = (bz3) this.r;
                ct3 ct3Var = (ct3) this.s;
                w83 w83Var = (w83) this.t;
                float floatValue = ((Float) obj).floatValue();
                if (eg0Var != null) {
                    kp0.M(ai0Var, null, new yf0(eg0Var, floatValue, r12, (byte) 0), 3);
                } else {
                    if (r47.d(bz3Var.o, floatValue) < (-(((xq4) ct3Var).b() * cg0.M))) {
                        ((zf1) w83Var.getValue()).a();
                    }
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                y4 y4Var = (y4) this.p;
                Context context = (Context) this.q;
                zf1 zf1Var2 = (zf1) this.r;
                qg0 qg0Var = (qg0) this.s;
                bg1 bg1Var2 = (bg1) this.t;
                re0 re0Var = (re0) obj;
                re0Var.getClass();
                String lowerCase = re0Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Map singletonMap = Collections.singletonMap("control", lowerCase);
                singletonMap.getClass();
                y4Var.a(new c5("control_use", singletonMap));
                if (re0Var == re0.G) {
                    Map singletonMap2 = Collections.singletonMap("source", "control_center");
                    singletonMap2.getClass();
                    y4Var.a(new c5("overlays_pause", singletonMap2));
                }
                if (re0Var == re0.v && Build.VERSION.SDK_INT >= 34) {
                    mediaRouter2 = MediaRouter2.getInstance(context);
                    showSystemOutputSwitcher = mediaRouter2.showSystemOutputSwitcher();
                    if (showSystemOutputSwitcher) {
                        zf1Var2.a();
                        break;
                    }
                }
                String packageName = context.getPackageName();
                packageName.getClass();
                Intent Y = qg0Var.Y(re0Var, packageName);
                if (Y != null) {
                    bg1Var2.k(Y);
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                y4 y4Var2 = (y4) this.p;
                zf1 zf1Var3 = (zf1) this.q;
                b32 b32Var = (b32) this.r;
                String str2 = (String) this.s;
                Context context2 = (Context) this.t;
                re0 re0Var2 = (re0) obj;
                re0Var2.getClass();
                switch (re0Var2.ordinal()) {
                    case u42.s /* 0 */:
                        X = qg0.X("android.settings.AIRPLANE_MODE_SETTINGS", "android.settings.WIRELESS_SETTINGS");
                        break;
                    case 1:
                        X = v70.F0(w70.Q(new Intent().setComponent(rg0.a)), qg0.X("android.settings.BLUETOOTH_SETTINGS"));
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        X = qg0.X("android.settings.WIFI_SETTINGS", "android.settings.WIRELESS_SETTINGS");
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        X = qg0.X("android.settings.DATA_ROAMING_SETTINGS", "android.settings.WIRELESS_SETTINGS");
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        X = qg0.X("android.settings.BLUETOOTH_SETTINGS", "android.settings.WIRELESS_SETTINGS");
                        break;
                    case 5:
                        X = v70.F0(w70.Q(new Intent().setComponent(rg0.c)), qg0.X("android.settings.WIRELESS_SETTINGS"));
                        break;
                    case 6:
                        X = qg0.X("android.settings.VPN_SETTINGS", "android.settings.WIRELESS_SETTINGS");
                        break;
                    case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    case 11:
                    case w17.c /* 12 */:
                    case 13:
                    case 14:
                    case 16:
                    case 17:
                    case 18:
                        X = s31.o;
                        break;
                    case su3.BYTES_FIELD_NUMBER /* 8 */:
                        X = qg0.X("android.settings.DISPLAY_SETTINGS");
                        break;
                    case 9:
                        X = qg0.X("android.settings.SOUND_SETTINGS");
                        break;
                    case 10:
                        X = qg0.X("android.settings.ZEN_MODE_SETTINGS", "android.settings.SOUND_SETTINGS");
                        break;
                    case ho4.e /* 15 */:
                        X = qg0.X("android.settings.CAST_SETTINGS", "android.settings.WIRELESS_SETTINGS");
                        break;
                    default:
                        g24.c();
                        break;
                }
                if (!X.isEmpty()) {
                    String lowerCase2 = re0Var2.name().toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    Map singletonMap3 = Collections.singletonMap("control", lowerCase2);
                    singletonMap3.getClass();
                    y4Var2.a(new c5("control_settings", singletonMap3));
                    zf1Var3.a();
                    Collection collection = X;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            if (pl6.b(context2, (Intent) it.next()) == me2.o) {
                            }
                        }
                    }
                    if (b32Var != null) {
                        b32Var.a(str2, true);
                    }
                }
                break;
            case 5:
                qg0 qg0Var2 = (qg0) this.p;
                y4 y4Var3 = (y4) this.q;
                bg1 bg1Var3 = (bg1) this.t;
                Context context3 = (Context) this.r;
                w83 w83Var2 = (w83) this.s;
                float floatValue2 = ((Float) obj).floatValue();
                dc dcVar = qg0Var2.b;
                Boolean bool = dcVar.k;
                if (bool != null ? bool.booleanValue() : Settings.System.canWrite(dcVar.a)) {
                    float x = b33.x(floatValue2, 0.0f, 1.0f);
                    kn4 kn4Var = dcVar.h;
                    do {
                        value = kn4Var.getValue();
                    } while (!kn4Var.i(value, tg0.a((tg0) value, x, 0.0f, 4094)));
                    if (dcVar.l.getAndSet(Float.valueOf(x)) == null) {
                        dcVar.a().post(new xb(dcVar, (byte) 3));
                    }
                } else if (!((Boolean) w83Var2.getValue()).booleanValue()) {
                    w83Var2.setValue(Boolean.TRUE);
                    s13 s13Var = new s13();
                    s13Var.put("permission", "modify_settings");
                    y4Var3.a(new c5("permission_request", s13Var.b()));
                    String packageName2 = context3.getPackageName();
                    packageName2.getClass();
                    bg1Var3.k(new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:".concat(packageName2))));
                }
                break;
            case 6:
                g11 g11Var = (g11) this.p;
                w83 w83Var3 = (w83) this.q;
                zf1 zf1Var4 = (zf1) this.r;
                b32 b32Var2 = (b32) this.s;
                String str3 = (String) this.t;
                bk bkVar = (bk) obj;
                bkVar.getClass();
                gn gnVar = (gn) w83Var3.getValue();
                Rect X2 = gnVar != null ? kp0.X(gnVar.b) : null;
                g11Var.X();
                tu6.b(g11Var, zf1Var4, b32Var2, str3, g11Var.c.j(bkVar.a, X2));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                qg1 qg1Var = (qg1) this.p;
                cu1 cu1Var = (cu1) this.q;
                w83 w83Var4 = (w83) this.r;
                w83 w83Var5 = (w83) this.s;
                qm3 qm3Var = (qm3) this.t;
                ic5 ic5Var = (ic5) obj;
                ic5Var.getClass();
                w83Var4.setValue(Boolean.FALSE);
                qg1Var.e(ic5Var, eo6.c(ic5Var.c, (r40) w83Var5.getValue(), cu1Var).a, Integer.valueOf(qm3Var.h()));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                o01 o01Var = (o01) this.p;
                w83 w83Var6 = (w83) this.q;
                w83 w83Var7 = (w83) this.r;
                w83 w83Var8 = (w83) this.s;
                w83 w83Var9 = (w83) this.t;
                bk bkVar2 = (bk) obj;
                bkVar2.getClass();
                Boolean bool2 = Boolean.FALSE;
                w83Var6.setValue(bool2);
                w83Var7.setValue("");
                if (((Boolean) w83Var8.getValue()).booleanValue()) {
                    o01Var.d();
                    w83Var8.setValue(bool2);
                }
                w83Var9.setValue(bkVar2.a);
                break;
            case 9:
                String str4 = (String) this.p;
                s52 s52Var = (s52) this.q;
                s52 s52Var2 = (s52) this.r;
                qm3 qm3Var2 = (qm3) this.s;
                w83 w83Var10 = (w83) this.t;
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.d(hb4Var, str4);
                int h = qm3Var2.h();
                eb4.m(hb4Var, (h < 0 || h >= s52Var.size()) ? (String) s52Var2.get(qm3Var2.h()) : s52Var.get(h));
                float h2 = qm3Var2.h();
                j70 j70Var = new j70(0.0f, w70.G(s52Var2));
                int size = s52Var2.size() - 2;
                eb4.i(hb4Var, new iw3(h2, j70Var, size < 0 ? 0 : size));
                eb4.h(hb4Var, new rd((Object) s52Var2, (Object) qm3Var2, (Object) w83Var10, (byte) 24));
                break;
            case 10:
                bv2 bv2Var = (bv2) this.p;
                ai0 ai0Var2 = (ai0) this.q;
                az3 az3Var = (az3) this.r;
                w83 w83Var11 = (w83) this.s;
                w83 w83Var12 = (w83) this.t;
                float f = -((Float) obj).floatValue();
                bv2Var.k = false;
                kp0.M(ai0Var2, null, new rp0(bv2Var, f, az3Var, w83Var11, w83Var12, null), 3);
                break;
            case 11:
                h63 h63Var = (h63) this.p;
                ez3 ez3Var = (ez3) this.q;
                bz3 bz3Var2 = (bz3) this.r;
                x84 x84Var = (x84) this.s;
                az3 az3Var2 = (az3) this.t;
                float floatValue3 = ((Float) obj).floatValue();
                d63 j = h63.j(h63Var.g);
                if (j != null) {
                    c23 c23Var = h63Var.e;
                    long j2 = j.b;
                    long j3 = j.a;
                    ((b75) c23Var.p).a(Float.intBitsToFloat((int) (j3 >> 32)), j2);
                    ((b75) c23Var.q).a(Float.intBitsToFloat((int) (j3 & 4294967295L)), j2);
                    d63 a = ((d63) ez3Var.o).a(j);
                    ez3Var.o = a;
                    bz3Var2.o = x84Var.j(x84Var.f(a.a));
                    az3Var2.o = !zk1.i(r1 - floatValue3);
                }
                break;
            case w17.c /* 12 */:
                ym4 ym4Var = (ym4) this.p;
                ef4 ef4Var = (ef4) this.q;
                List list = (List) this.r;
                ve4 ve4Var = (ve4) this.s;
                bg1 bg1Var4 = (bg1) this.t;
                ef4 ef4Var2 = (ef4) obj;
                ef4Var2.getClass();
                if (((ff4) ym4Var.q.getValue()) == null && !ef4Var2.equals(ef4Var)) {
                    ym4Var.h.i(list.indexOf(ef4Var2) > list.indexOf(ef4Var) ? 1.0f : -1.0f);
                    ve4Var.a();
                    bg1Var4.k(ef4Var2);
                }
                break;
            case 13:
                xe4 xe4Var = (xe4) this.p;
                long j4 = xe4Var.g;
                hn4 hn4Var = (hn4) this.q;
                re reVar = (re) this.r;
                hn4 hn4Var2 = (hn4) this.s;
                hn4 hn4Var3 = (hn4) this.t;
                h01 h01Var2 = (h01) obj;
                t45 t45Var = t45.a;
                Float valueOf = Float.valueOf(1.0f);
                h01Var2.getClass();
                float floatValue4 = ((Number) hn4Var2.getValue()).floatValue();
                Float valueOf2 = Float.valueOf(0.0f);
                if (floatValue4 > 0.0f) {
                    long j5 = b80.b;
                    dm3[] dm3VarArr = {new dm3(valueOf2, new b80(b80.b(((Number) hn4Var2.getValue()).floatValue() * 0.25f, j5))), new dm3(Float.valueOf(0.22f), new b80(b80.b(((Number) hn4Var2.getValue()).floatValue() * 0.86f, j5))), new dm3(valueOf, new b80(b80.b(((Number) hn4Var2.getValue()).floatValue() * 0.86f, j5)))};
                    long d = h01Var2.d();
                    h01.G(h01Var2, o63.t(dm3VarArr, j4, Math.max(Float.intBitsToFloat((int) ((d >> 32) & 2147483647L)), Float.intBitsToFloat((int) (d & 2147483647L))), 8), 0L, 0L, 0.0f, null, 0, 126);
                    h01 h01Var3 = h01Var2;
                    float z = ru3.z(hn4Var != null ? ((Number) hn4Var.getValue()).floatValue() : 0.0f, 0.08f, 1.0f, h01Var3.D(rf3.t0));
                    long f2 = qc3.f(j4, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(h01Var3.D(rf3.u0)) & 4294967295L));
                    h01.s0(h01Var3, o63.t(new dm3[]{new dm3(valueOf2, new b80(b80.b(b80.c(((b80) hn4Var3.getValue()).a) * 0.55f * ((Number) hn4Var2.getValue()).floatValue(), ((b80) hn4Var3.getValue()).a))), new dm3(Float.valueOf(0.45f), new b80(b80.b(((Number) hn4Var2.getValue()).floatValue() * b80.c(((b80) hn4Var3.getValue()).a) * 0.55f * 0.35f, ((b80) hn4Var3.getValue()).a))), new dm3(valueOf, new b80(b80.k))}, f2, z, 8), z, f2, 0.0f, 120);
                    float floatValue5 = ((Number) reVar.d()).floatValue();
                    float f3 = 1.0f;
                    if (floatValue5 < 1.0f) {
                        float f4 = xe4Var.c * 62.5f;
                        int i = 0;
                        while (i < 3) {
                            float f5 = i;
                            float x2 = b33.x(floatValue5 - (0.12f * f5), 0.0f, f3);
                            if (x2 <= 0.0f || x2 >= f3) {
                                h01Var = h01Var3;
                            } else {
                                float f6 = f3 - x2;
                                h01Var = h01Var3;
                                h01.a0(h01Var, b80.b(((Number) hn4Var2.getValue()).floatValue() * ru3.C(f5, 0.3f, f3, 0.7f * f6), ((b80) hn4Var3.getValue()).a), (Float.intBitsToFloat((int) (h01Var3.d() >> 32)) * x2 * 0.75f) + f4, xe4Var.g, 0.0f, new to4((h01Var3.D(rf3.v0) * f6) + 1.0f, 0.0f, 0, 0, 30), 104);
                            }
                            i++;
                            h01Var3 = h01Var;
                            f3 = 1.0f;
                        }
                        break;
                    }
                }
                break;
            case 14:
                bm4 bm4Var = (bm4) this.p;
                si1 si1Var = (si1) this.q;
                s32 s32Var = (s32) this.r;
                nu nuVar = (nu) this.s;
                List list2 = (List) this.t;
                ro2 ro2Var = (ro2) obj;
                ro2Var.getClass();
                if (ko4.C(bm4Var.a)) {
                    if (!bm4Var.c.isEmpty()) {
                        ro2.c0(ro2Var, "suggestions", new ab0(1197048489, true, new vj((Object) bm4Var, si1Var, s32Var, nuVar, (byte) 9)), 2);
                    }
                    if (!bm4Var.d.isEmpty()) {
                        ro2.c0(ro2Var, "pinned", new ab0(643736394, true, new tk4(bm4Var, nuVar, s32Var)), 2);
                    }
                } else {
                    f94 f94Var = bm4Var.b;
                    s20 s20Var = f94Var.b;
                    if (s20Var != null) {
                        ro2.c0(ro2Var, "calculation", new ab0(-70896168, true, new hk1(s20Var, si1Var, nuVar, (byte) 9)), 2);
                    }
                    ug0 ug0Var = f94Var.c;
                    if (ug0Var != null) {
                        ro2.c0(ro2Var, "conversion", new ab0(-1957826528, true, new hk1(ug0Var, si1Var, nuVar, (byte) 10)), 2);
                    }
                    if (!f94Var.d.isEmpty()) {
                        ro2.c0(ro2Var, "apps", new ab0(-2069415487, true, new vj((Object) f94Var, si1Var, s32Var, nuVar, (byte) 10)), 2);
                    }
                    if (!list2.isEmpty()) {
                        ro2.c0(ro2Var, "liquidOs", new ab0(405708074, true, new hk1(list2, nuVar, s32Var, (byte) 11)), 2);
                    }
                    if (!f94Var.e.isEmpty()) {
                        ro2.c0(ro2Var, "shortcuts", new ab0(100073545, true, new hk1(f94Var, nuVar, s32Var, (byte) 12)), 2);
                    }
                    if (!f94Var.f.isEmpty()) {
                        ro2.c0(ro2Var, "settings", new ab0(-205560984, true, new vj(f94Var, nuVar, bm4Var, s32Var)), 2);
                    }
                    if (!f94Var.g.isEmpty()) {
                        ro2.c0(ro2Var, "contacts", new ab0(-511195513, true, new my2(f94Var, nuVar, (byte) 19)), 2);
                    }
                    ro2.c0(ro2Var, "web", new ab0(2145264316, true, new my2(bm4Var, nuVar, (byte) 20)), 2);
                    ro2.c0(ro2Var, "elsewhere", new ab0(558838629, true, new tk4(nuVar, bm4Var, s32Var)), 2);
                }
                break;
            case ho4.e /* 15 */:
                hm4 hm4Var = (hm4) this.p;
                w83 w83Var13 = (w83) this.q;
                b32 b32Var3 = (b32) this.r;
                String str5 = (String) this.s;
                zf1 zf1Var5 = (zf1) this.t;
                bk bkVar3 = (bk) obj;
                bkVar3.getClass();
                ol4 ol4Var = (ol4) w83Var13.getValue();
                Rect X3 = ol4Var != null ? kp0.X(ol4Var.b) : null;
                hm4Var.X();
                a66.c(b32Var3, str5, hm4Var, zf1Var5, hm4Var.c.j(bkVar3.a, X3));
                break;
            case 16:
                y4 y4Var4 = (y4) this.p;
                zf1 zf1Var6 = (zf1) this.q;
                bg1 bg1Var5 = (bg1) this.t;
                hm4 hm4Var2 = (hm4) this.r;
                zf1 zf1Var7 = (zf1) this.s;
                kf2 kf2Var = (kf2) obj;
                kf2Var.getClass();
                Map singletonMap4 = Collections.singletonMap("kind", "feature");
                singletonMap4.getClass();
                y4Var4.a(new c5("search_result_open", singletonMap4));
                zf1Var6.a();
                hm4Var2.Z();
                zf1Var7.a();
                bg1Var5.k(kf2Var);
                break;
            case 17:
                zk0 zk0Var = (zk0) this.q;
                kx3 kx3Var = (kx3) this.r;
                bv4 bv4Var2 = (bv4) this.p;
                vp2 vp2Var = (vp2) this.s;
                ck4 ck4Var = (ck4) this.t;
                il2 il2Var = (il2) obj;
                il2Var.a();
                float h3 = zk0Var.c.h();
                if (h3 != 0.0f) {
                    long j6 = bv4Var2.b;
                    int i2 = aw4.c;
                    int i3 = (int) (j6 >> 32);
                    kx3Var.a(i3);
                    rv4 d2 = vp2Var.d();
                    vy3 c = d2 != null ? d2.a.c(i3) : new vy3(0.0f, 0.0f, 0.0f, 0.0f);
                    float floor = (float) Math.floor(il2Var.D(2.0f));
                    float f7 = floor < 1.0f ? 1.0f : floor;
                    float f8 = f7 / 2.0f;
                    float f9 = c.a + f8;
                    float intBitsToFloat = Float.intBitsToFloat((int) (il2Var.o.d() >> 32)) - f8;
                    if (f9 > intBitsToFloat) {
                        f9 = intBitsToFloat;
                    }
                    if (f9 >= f8) {
                        f8 = f9;
                    }
                    float floor2 = ((int) f7) % 2 == 1 ? ((float) Math.floor(f8)) + 0.5f : (float) Math.rint(f8);
                    h01.P0(il2Var, ck4Var, (Float.floatToRawIntBits(floor2) << 32) | (Float.floatToRawIntBits(c.b) & 4294967295L), (Float.floatToRawIntBits(floor2) << 32) | (Float.floatToRawIntBits(c.d) & 4294967295L), f7, h3, 432);
                }
                break;
            case 18:
                ai0 ai0Var3 = (ai0) this.p;
                hn4 hn4Var4 = (hn4) this.q;
                w83 w83Var14 = (w83) this.r;
                dx4 dx4Var = (dx4) this.s;
                y4 y4Var5 = (y4) this.t;
                l40 l40Var = (l40) obj;
                l40Var.getClass();
                if (((rx4) hn4Var4.getValue()).f == null && !x92.j(((rx4) hn4Var4.getValue()).e, l40Var.a)) {
                    w83Var14.setValue(null);
                    kp0.M(ai0Var3, null, new o9(dx4Var, l40Var, y4Var5, w83Var14, null, (byte) 15), 3);
                }
                break;
            default:
                zf1 zf1Var8 = (zf1) this.p;
                vy3 vy3Var = (vy3) this.q;
                vy3 vy3Var2 = (vy3) this.r;
                tu0 tu0Var = (tu0) this.s;
                vy3 vy3Var3 = (vy3) this.t;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float floatValue6 = ((Number) zf1Var8.a()).floatValue();
                float f10 = vy3Var.a;
                float f11 = vy3Var2.a;
                float f12 = vy3Var2.d;
                float b = x47.b(f10, f11, floatValue6);
                float f13 = vy3Var.b;
                float f14 = vy3Var2.b;
                float b2 = x47.b(f13, f14, floatValue6);
                float f15 = vy3Var.c - f10;
                float f16 = vy3Var2.c - f11;
                float b3 = x47.b(f15, f16, floatValue6);
                if (b3 < 1.0f) {
                    b3 = 1.0f;
                }
                float f17 = f12 - f14;
                float b4 = x47.b(vy3Var.d - f13, f17, floatValue6);
                if (b4 < 1.0f) {
                    b4 = 1.0f;
                }
                t24Var.F(ok4.a(0.0f, 0.0f));
                t24Var.p(b3 / f16);
                t24Var.q(b4 / f17);
                t24Var.I(b);
                t24Var.K(b2);
                float D = (1.0f - floatValue6) * tu0Var.D(26.0f);
                float f18 = t24Var.p;
                if (f18 < 0.05f) {
                    f18 = 0.05f;
                }
                t24Var.t(new qe0(tu0Var.O0(D / f18)));
                t24Var.h(true);
                t24Var.c(vy3Var3 == null ? b33.x(floatValue6, 0.0f, 1.0f) : 1.0f);
                break;
        }
        return t45.a;
    }

    public /* synthetic */ l9(qg0 qg0Var, y4 y4Var, zf1 zf1Var, b32 b32Var, String str, Context context) {
        this.o = (byte) 4;
        this.p = y4Var;
        this.q = zf1Var;
        this.r = b32Var;
        this.s = str;
        this.t = context;
    }

    public /* synthetic */ l9(Object obj, Object obj2, bg1 bg1Var, Object obj3, Object obj4, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.t = bg1Var;
        this.r = obj3;
        this.s = obj4;
    }

    public /* synthetic */ l9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
        this.t = obj5;
    }
}
