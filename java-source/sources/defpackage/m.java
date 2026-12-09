package defpackage;

import android.content.Context;
import android.database.SQLException;
import android.graphics.BitmapShader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class m implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ m(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        byte b2 = 0;
        t45 t45Var = t45.a;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((u73) obj3).b((cv3) obj2);
                return t45Var;
            case 1:
                return new r72((wp2) obj3, new la((oa) obj2, b2));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                xt3 xt3Var = (xt3) obj3;
                xt3Var.setPositionProvider((zt3) obj2);
                xt3Var.p();
                return new wa((byte) 0);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((gl2) obj3).e0(((g53) obj).f((g53) obj2));
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((bg1) obj3).k(((s01) obj2).b.get(((Integer) obj).intValue()));
                return t45Var;
            case 5:
                vy3 vy3Var = (vy3) obj;
                vy3Var.getClass();
                ((pg1) obj3).f((gq2) obj2, vy3Var);
                return t45Var;
            case 6:
                fn fnVar = (fn) obj2;
                kf2 kf2Var = (kf2) obj;
                kf2Var.getClass();
                Map singletonMap = Collections.singletonMap("source", "app_library");
                singletonMap.getClass();
                ((y4) obj3).a(new c5("features_restore", singletonMap));
                y02 y02Var = fnVar.f;
                if (y02Var != null) {
                    kp0.M(x92.D(fnVar), null, new wm(y02Var, kf2Var, fnVar, (ne0) null), 3);
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ln lnVar = (ln) obj2;
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                try {
                    ((jn) ((kn) obj3).b.p).L(b54Var, lnVar);
                } catch (SQLException e) {
                    String message = e.getMessage();
                    if (message == null) {
                        throw e;
                    }
                    if (!ko4.t(message, "unique", true) && !ko4.t(message, "2067", false) && !ko4.t(message, "1555", false)) {
                        throw e;
                    }
                    i54 E = b54Var.E("UPDATE `app_overrides` SET `packageName` = ?,`activityName` = ?,`profileId` = ?,`label` = ?,`hidden` = ?,`icon` = ? WHERE `packageName` = ? AND `activityName` = ? AND `profileId` = ?");
                    try {
                        o63.k(E, lnVar);
                        E.A();
                        b33.u(E, null);
                        E = b54Var.E("SELECT changes()");
                        try {
                            E.A();
                            E.getLong(0);
                            b33.u(E, null);
                        } finally {
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                zv zvVar = (zv) obj3;
                aw awVar = (aw) obj2;
                ay4 ay4Var = zvVar.C;
                if (ay4Var != null) {
                    ay4Var.b();
                }
                zvVar.C = null;
                q90 q90Var = awVar.b;
                if (q90Var != null) {
                    q90Var.X(t45Var);
                }
                awVar.b = null;
                return t45Var;
            case 9:
                bg1 bg1Var = (bg1) obj2;
                bv4 bv4Var = (bv4) obj;
                if (!x92.j((bv4) obj3, bv4Var)) {
                    bg1Var.k(bv4Var);
                }
                return t45Var;
            case 10:
                ar3 ar3Var = (ar3) obj3;
                zq3 zq3Var = (zq3) obj;
                zq3Var.getClass();
                zq3.p(zq3Var, ar3Var, 0, 0, ((ty) obj2).C, 4);
                return t45Var;
            case 11:
                il2 il2Var = (il2) obj;
                il2Var.a();
                h01.w(il2Var, (ha) obj3, (w00) obj2, 0.0f, null, 60);
                return t45Var;
            case w17.c /* 12 */:
                il2 il2Var2 = (il2) obj;
                il2Var2.a();
                h01.w(il2Var2, ((ni3) obj3).h, (w00) obj2, 0.0f, null, 60);
                return t45Var;
            case 13:
                zq3 zq3Var2 = (zq3) obj;
                zq3Var2.getClass();
                zq3.p(zq3Var2, (ar3) obj3, 0, 0, new w(obj2, (byte) 12), 4);
                return t45Var;
            case 14:
                ((j00) obj3).a.j((wd0) obj2);
                return t45Var;
            case ho4.e /* 15 */:
                w83 w83Var = (w83) obj3;
                ez3 ez3Var = (ez3) obj2;
                ay ayVar = (ay) obj;
                if (!ayVar.b) {
                    w83Var.setValue(null);
                } else if (x92.j(ez3Var.o, Boolean.FALSE)) {
                    w83Var.setValue(new ns3(ayVar.a));
                }
                ez3Var.o = Boolean.valueOf(ayVar.b);
                return t45Var;
            case 16:
                sg0 sg0Var = (sg0) obj;
                sg0Var.getClass();
                ((w83) obj2).setValue(sg0Var);
                ((te0) obj3).k.k(sg0Var);
                return t45Var;
            case 17:
                List list = cg0.a;
                ((pm3) obj2).i(((Number) ((w83) obj3).getValue()).floatValue());
                return t45Var;
            case 18:
                vp2 vp2Var = (vp2) obj3;
                w00 w00Var = (w00) obj2;
                il2 il2Var3 = (il2) obj;
                il2Var3.a();
                if (((Boolean) vp2Var.s.getValue()).booleanValue() || ((Boolean) vp2Var.t.getValue()).booleanValue()) {
                    h01.G(il2Var3, w00Var, 0L, 0L, 0.0f, null, 0, 126);
                }
                return t45Var;
            case 19:
                ((rd4) obj3).B((String) ((ArrayList) obj2).get(((Integer) obj).intValue()));
                return t45Var;
            case 20:
                v42 v42Var = (v42) obj3;
                v42 v42Var2 = (v42) obj2;
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.k(hb4Var, v42Var == v42Var2);
                return t45Var;
            case 21:
                final fu0 fu0Var = (fu0) obj2;
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                final x00 x00Var = new x00(new BitmapShader(u42.h(((ru0) obj3).a), n63.Q(0), n63.Q(0)));
                final float width = r0.a.getWidth() / Float.intBitsToFloat((int) (m20Var.o.d() >> 32));
                final long g = qc3.g(Float.intBitsToFloat((int) (m20Var.o.d() >> 32)) / 402.0f, eu0.I(1));
                final float hypot = (float) Math.hypot(Float.intBitsToFloat((int) (m20Var.o.d() >> 32)), Float.intBitsToFloat((int) (m20Var.o.d() & 4294967295L)));
                return m20Var.a(new bg1() { // from class: ut0
                    @Override // defpackage.bg1
                    public final Object k(Object obj4) {
                        x00 x00Var2 = x00Var;
                        float f = hypot;
                        long j = g;
                        h01 h01Var = (h01) obj4;
                        h01Var.getClass();
                        float a = fu0.this.a();
                        float d = nz5.d(nz5.i(a, 760.0f, 1700.0f));
                        float d2 = 1.0f - nz5.d(nz5.i(a, 3000.0f, 3450.0f));
                        if (d > 0.0f && d2 > 0.0f) {
                            float f2 = width;
                            float f3 = 1.0f / f2;
                            sk L = h01Var.L();
                            long t = L.t();
                            L.i().o();
                            try {
                                ((m04) L.o).q(f3, f3, 0L);
                                h01.s0(h01Var, x00Var2, f * d * f2, qc3.g(f2, j), d2, 112);
                            } finally {
                                ru3.w(L, t);
                            }
                        }
                        return t45.a;
                    }
                });
            case 22:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                ((pg1) obj3).f(t24Var, Float.valueOf(((fu0) obj2).a()));
                return t45Var;
            case 23:
                g11 g11Var = (g11) obj2;
                bk bkVar = (bk) obj;
                bkVar.getClass();
                g11Var.X();
                pl6.c((Context) obj3, g11Var.c.m(bkVar.a));
                return t45Var;
            case 24:
                sn snVar = (sn) obj;
                snVar.getClass();
                ((g11) obj3).X();
                ((bg1) obj2).k(snVar);
                return t45Var;
            case 25:
                ((u73) obj3).b((f92) obj2);
                return t45Var;
            case 26:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.d(hb4Var2, (String) obj3);
                eb4.m(hb4Var2, (String) obj2);
                return t45Var;
            case 27:
                ar3 ar3Var2 = (ar3) obj3;
                zq3 zq3Var3 = (zq3) obj;
                zq3Var3.getClass();
                zq3.k(zq3Var3, ar3Var2, 0, 0);
                zq3.k(zq3Var3, (ar3) obj2, 0, ar3Var2.p);
                return t45Var;
            default:
                Float valueOf = Float.valueOf(b33.x(Float.intBitsToFloat((int) (((qc3) obj).a >> 32)) / ((int) (((xq4) ((ct3) obj3)).M >> 32)), 0.0f, 1.0f));
                t11 t11Var = ps1.a;
                ((w83) obj2).setValue(valueOf);
                return t45Var;
        }
    }
}
