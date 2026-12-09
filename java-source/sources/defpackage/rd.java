package defpackage;

import android.app.KeyguardManager;
import android.app.RemoteAction;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.AndroidRuntimeException;
import android.view.textclassifier.TextClassification;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rd implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ rd(dv1 dv1Var, String str, String str2, iu3 iu3Var) {
        this.o = (byte) 15;
        this.p = str;
        this.q = str2;
        this.r = iu3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v4, types: [java.lang.String, jk4, p40] */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        BiometricPrompt.Builder deviceCredentialAllowed;
        b40 b40Var;
        byte b;
        Object obj2;
        cz2 cz2Var;
        Set set;
        int i;
        pu2 pu2Var;
        float f;
        iu2 iu2Var;
        float f2;
        boolean z;
        float f3;
        ArrayList arrayList;
        ju2 ju2Var;
        byte b2 = this.o;
        byte b3 = 21;
        byte b4 = 4;
        boolean z2 = false;
        Throwable th = null;
        t45 t45Var = t45.a;
        Object obj3 = this.r;
        Object obj4 = this.q;
        Object obj5 = this.p;
        switch (b2) {
            case u42.s /* 0 */:
                y75 y75Var = (y75) obj5;
                gl2 gl2Var = (gl2) obj3;
                y75 y75Var2 = (y75) obj4;
                b40 i2 = ((h01) obj).L().i();
                if (y75Var.p.getVisibility() != 8) {
                    y75Var.M = true;
                    wj3 wj3Var = gl2Var.B;
                    n6 n6Var = wj3Var instanceof n6 ? (n6) wj3Var : null;
                    if (n6Var != null) {
                        Canvas b5 = p5.b(i2);
                        n6Var.getAndroidViewsHandler$ui().getClass();
                        y75Var2.draw(b5);
                    }
                    y75Var.M = false;
                }
                return t45Var;
            case 1:
                return kp0.M((ai0) obj5, null, new mm((bp2) obj4, (List) obj3, ((Integer) obj).intValue(), null, (byte) 0), 3);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Context context = (Context) obj5;
                String str = (String) obj4;
                zf1 zf1Var = (zf1) obj;
                zf1Var.getClass();
                if (((Boolean) ((hn4) obj3).getValue()).booleanValue()) {
                    context.getClass();
                    str.getClass();
                    KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
                    if (keyguardManager == null || !keyguardManager.isDeviceSecure()) {
                        zf1Var.a();
                    } else {
                        zj zjVar = new zj(zf1Var);
                        BiometricPrompt.Builder title = new BiometricPrompt.Builder(context).setTitle(str);
                        title.getClass();
                        if (Build.VERSION.SDK_INT >= 30) {
                            deviceCredentialAllowed = title.setAllowedAuthenticators(33023);
                            deviceCredentialAllowed.getClass();
                        } else {
                            deviceCredentialAllowed = title.setDeviceCredentialAllowed(true);
                            deviceCredentialAllowed.getClass();
                        }
                        BiometricPrompt build = deviceCredentialAllowed.build();
                        build.getClass();
                        build.authenticate(new CancellationSignal(), context.getMainExecutor(), zjVar);
                    }
                } else {
                    zf1Var.a();
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                bg1 bg1Var = (bg1) obj5;
                w83 w83Var = (w83) obj3;
                bv4 bv4Var = (bv4) obj;
                ((w83) obj4).setValue(bv4Var);
                boolean j = x92.j((String) w83Var.getValue(), bv4Var.a.p);
                rg rgVar = bv4Var.a;
                w83Var.setValue(rgVar.p);
                if (!j) {
                    bg1Var.k(rgVar.p);
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                zd0 zd0Var = (zd0) obj5;
                yb2 yb2Var = (yb2) obj4;
                v84 v84Var = (v84) obj3;
                float floatValue = ((Float) obj).floatValue();
                float f4 = zd0Var.E ? 1.0f : -1.0f;
                x84 x84Var = zd0Var.D;
                long f5 = x84Var.f(x84Var.i(f4 * floatValue));
                x84 x84Var2 = v84Var.a;
                float h = x84Var.h(x84Var.f(x84Var2.d(x84Var2.k, f5, 1))) * f4;
                if (Math.abs(h) < Math.abs(floatValue)) {
                    yb2Var.e(yv6.a(ru3.m("Scroll animation cancelled because scroll was not consumed (", h, " < ", floatValue, ")"), null));
                }
                return t45Var;
            case 5:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.f(hb4Var, w70.Q(new bl0((String) obj5, new cf0((pg1) obj4, (re0) obj3, (byte) 1))));
                return t45Var;
            case 6:
                bg1 bg1Var2 = (bg1) obj4;
                re0 re0Var = (re0) obj3;
                ((vu1) obj5).a(((Boolean) obj).booleanValue() ? 21 : 22);
                bg1Var2.k(re0Var);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                g70 g70Var = g70.J;
                vp2 vp2Var = (vp2) obj5;
                bv4 bv4Var2 = (bv4) obj4;
                kx3 kx3Var = (kx3) obj3;
                h01 h01Var = (h01) obj;
                rv4 d = vp2Var.d();
                if (d != null) {
                    b40 i3 = h01Var.L().i();
                    long j2 = ((aw4) vp2Var.A.getValue()).a;
                    long j3 = ((aw4) vp2Var.B.getValue()).a;
                    qv4 qv4Var = d.a;
                    pv4 pv4Var = qv4Var.a;
                    aa aaVar = vp2Var.y;
                    long j4 = vp2Var.z;
                    if (!aw4.c(j2)) {
                        aaVar.e(j4);
                        int f6 = aw4.f(j2);
                        kx3Var.a(f6);
                        int e = aw4.e(j2);
                        kx3Var.a(e);
                        if (f6 != e) {
                            i3.i(qv4Var.j(f6, e), aaVar);
                        }
                    } else if (!aw4.c(j3)) {
                        long b6 = pv4Var.b.b();
                        b80 b80Var = b6 == 16 ? null : new b80(b6);
                        long j5 = b80Var != null ? b80Var.a : b80.b;
                        aaVar.e(b80.b(b80.c(j5) * 0.2f, j5));
                        int f7 = aw4.f(j3);
                        kx3Var.a(f7);
                        int e2 = aw4.e(j3);
                        kx3Var.a(e2);
                        if (f7 != e2) {
                            i3.i(qv4Var.j(f7, e2), aaVar);
                        }
                    } else if (!aw4.c(bv4Var2.b)) {
                        aaVar.e(j4);
                        long j6 = bv4Var2.b;
                        int f8 = aw4.f(j6);
                        kx3Var.a(f8);
                        int e3 = aw4.e(j6);
                        kx3Var.a(e3);
                        if (f8 != e3) {
                            i3.i(qv4Var.j(f8, e3), aaVar);
                        }
                    }
                    boolean z3 = qv4Var.d() && pv4Var.f != 3;
                    if (z3) {
                        long j7 = qv4Var.c;
                        vy3 i4 = o35.i(0L, (Float.floatToRawIntBits((int) (j7 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j7 & 4294967295L)) & 4294967295L));
                        i3.o();
                        b40.n(i3, i4);
                    }
                    kk4 kk4Var = pv4Var.b.a;
                    yt4 yt4Var = kk4Var.m;
                    cv4 cv4Var = kk4Var.a;
                    if (yt4Var == null) {
                        yt4Var = yt4.b;
                    }
                    yt4 yt4Var2 = yt4Var;
                    mf4 mf4Var = kk4Var.n;
                    if (mf4Var == null) {
                        mf4Var = mf4.d;
                    }
                    mf4 mf4Var2 = mf4Var;
                    ux5 ux5Var = kk4Var.o;
                    if (ux5Var == null) {
                        ux5Var = b81.k;
                    }
                    ux5 ux5Var2 = ux5Var;
                    try {
                        w00 j8 = cv4Var.j();
                        try {
                            if (j8 != null) {
                                b40Var = i3;
                                r63.j(qv4Var.b, b40Var, j8, cv4Var != g70Var ? cv4Var.l() : 1.0f, mf4Var2, yt4Var2, ux5Var2);
                            } else {
                                b40Var = i3;
                                qv4Var.b.i(b40Var, cv4Var != g70Var ? cv4Var.c() : b80.b, mf4Var2, yt4Var2, ux5Var2);
                            }
                            if (z3) {
                                b40Var.l();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (z3) {
                                i3.l();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                bz3 bz3Var = (bz3) obj5;
                eg egVar = (eg) obj;
                float floatValue2 = ((Number) egVar.e.getValue()).floatValue() - bz3Var.o;
                float a = ((t84) obj4).a(floatValue2);
                bz3Var.o = ((Number) egVar.e.getValue()).floatValue();
                ((bz3) obj3).o = ((Number) egVar.a.b.k(egVar.f)).floatValue();
                if (Math.abs(floatValue2 - a) > 0.5f) {
                    egVar.a();
                }
                return t45Var;
            case 9:
                Context context2 = (Context) obj4;
                ut4 ut4Var = (ut4) obj3;
                he0 he0Var = (he0) obj;
                List list = ((gt4) obj5).a;
                int size = list.size();
                int i5 = 0;
                while (i5 < size) {
                    ft4 ft4Var = (ft4) list.get(i5);
                    if (ft4Var instanceof ot4) {
                        ot4 ot4Var = (ot4) ft4Var;
                        he0.b(he0Var, new pw2(ot4Var, b4), ot4Var.c == 0 ? null : new ab0(-1930700965, true, new uq0(ot4Var, null == true ? 1 : 0)), new v5(ot4Var, ut4Var, b3), 6);
                    } else {
                        if (ft4Var instanceof vt4) {
                            vt4 vt4Var = (vt4) ft4Var;
                            if (context2 != null) {
                                int i6 = vt4Var.c;
                                TextClassification textClassification = vt4Var.b;
                                Drawable drawable = vt4Var.d;
                                if (i6 < 0) {
                                    b = 10;
                                    he0.b(he0Var, new pw2(textClassification, (byte) 27), drawable != null ? new ab0(-1123224187, true, new mt4(drawable, null == true ? 1 : 0)) : null, new qq3(context2, textClassification, b), 6);
                                } else {
                                    b = 10;
                                    RemoteAction remoteAction = textClassification.getActions().get(i6);
                                    he0.b(he0Var, new pw2(remoteAction, (byte) 28), drawable != null ? new ab0(1106162332, true, new mt4(drawable, (byte) 1)) : null, new vf3(remoteAction, (byte) 13), 6);
                                }
                            }
                        } else {
                            b = 10;
                            if (ft4Var instanceof tt4) {
                                he0Var.a.add(rw5.b);
                            }
                        }
                        i5++;
                        b3 = 21;
                        b4 = 4;
                    }
                    b = 10;
                    i5++;
                    b3 = 21;
                    b4 = 4;
                }
                return t45Var;
            case 10:
                String str2 = (String) obj;
                str2.getClass();
                kp0.M((ai0) obj5, (th0) obj4, new hm((w) obj3, str2, null, b4), 2);
                return t45Var;
            case 11:
                mc1 mc1Var = (mc1) obj4;
                bg1 bg1Var3 = (bg1) obj3;
                zc1 zc1Var = (zc1) obj;
                if (!x92.j(zc1Var, (zc1) obj5)) {
                    if (x92.j(zc1Var, mc1Var.c)) {
                        kp.w("Focus search landed at the root.");
                        return null;
                    }
                    z2 = ((Boolean) bg1Var3.k(zc1Var)).booleanValue();
                }
                return Boolean.valueOf(z2);
            case w17.c /* 12 */:
                hn4 hn4Var = (hn4) obj5;
                hn4 hn4Var2 = (hn4) obj4;
                float[] fArr = (float[]) obj3;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float floatValue3 = hn4Var != null ? ((Number) hn4Var.getValue()).floatValue() : 1.0f;
                t24Var.p(floatValue3);
                t24Var.q(floatValue3);
                t24Var.c(b33.x(hn4Var2 != null ? ((Number) hn4Var2.getValue()).floatValue() : 1.0f, 0.0f, 1.0f));
                t24Var.F(ok4.a(fArr[0], fArr[1]));
                return t45Var;
            case 13:
                ((bg1) ((w83) obj3).getValue()).k(((bg1) obj5).k(((qt0) obj4).k(Float.valueOf(Float.intBitsToFloat((int) (((qc3) obj).a >> 32))))));
                return t45Var;
            case 14:
                ((pm3) obj3).i(((Number) ((w83) obj4).getValue()).floatValue());
                ((bg1) obj5).k(Boolean.TRUE);
                return t45Var;
            case ho4.e /* 15 */:
                String str3 = (String) obj5;
                String str4 = (String) obj4;
                iu3 iu3Var = (iu3) obj3;
                m83 m83Var = (m83) obj;
                iu3 iu3Var2 = dv1.c;
                iu3 iu3Var3 = dv1.d;
                String str5 = "";
                if (((String) m17.a(m83Var, iu3Var3, "")).equals(str3)) {
                    iu3 c = dv1.c(m83Var, str3);
                    if (c == null || c.a.equals(str4)) {
                        return null;
                    }
                    iu3 c2 = dv1.c(m83Var, str3);
                    if (c2 != null) {
                        HashSet hashSet = new HashSet((Collection) m17.a(m83Var, c2, new HashSet()));
                        hashSet.remove(str3);
                        if (hashSet.isEmpty()) {
                            m83Var.d(c2);
                        } else {
                            m83Var.f(c2, hashSet);
                        }
                    }
                    HashSet hashSet2 = new HashSet((Collection) m17.a(m83Var, iu3Var, new HashSet()));
                    hashSet2.add(str3);
                    m83Var.f(iu3Var, hashSet2);
                    return null;
                }
                long longValue = ((Long) m17.a(m83Var, iu3Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) m17.a(m83Var, iu3Var2, 0L)).longValue();
                    Set hashSet3 = new HashSet();
                    String str6 = null;
                    for (Map.Entry entry : m83Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set2 = (Set) entry.getValue();
                            for (String str7 : set2) {
                                if (str6 == null || str6.compareTo(str7) > 0) {
                                    str5 = ((iu3) entry.getKey()).a;
                                    hashSet3 = set2;
                                    str6 = str7;
                                }
                            }
                        }
                    }
                    HashSet hashSet4 = new HashSet(hashSet3);
                    hashSet4.remove(str6);
                    str5.getClass();
                    m83Var.f(new iu3(str5), hashSet4);
                    longValue = longValue2 - 1;
                    m83Var.f(iu3Var2, Long.valueOf(longValue));
                }
                HashSet hashSet5 = new HashSet((Collection) m17.a(m83Var, iu3Var, new HashSet()));
                hashSet5.add(str3);
                m83Var.f(iu3Var, hashSet5);
                m83Var.f(iu3Var2, Long.valueOf(longValue + 1));
                m83Var.f(iu3Var3, str3);
                return null;
            case 16:
                y4 y4Var = (y4) obj4;
                k13 k13Var = (k13) obj3;
                String str8 = (String) obj;
                str8.getClass();
                ((w83) obj5).setValue(str8);
                ro3 F = qy1.F(str8);
                if (F != null) {
                    s13 s13Var = new s13();
                    s13Var.put("permission", F.o);
                    y4Var.a(new c5("permission_request", s13Var.b()));
                }
                try {
                    k13Var.X(str8);
                } catch (ActivityNotFoundException | AndroidRuntimeException | SecurityException unused) {
                }
                return t45Var;
            case 17:
                kp0.M((ai0) obj5, null, new hy1(((Boolean) obj).booleanValue(), (fv0) obj4, (gk2) obj3, null, (byte) 0), 3);
                return t45Var;
            case 18:
                mo3 mo3Var = (mo3) obj5;
                ai0 ai0Var = (ai0) obj4;
                kc5 kc5Var = (kc5) obj3;
                List list2 = (List) obj;
                list2.getClass();
                bg1 bg1Var4 = mo3Var.a;
                mo3Var.a = null;
                if (bg1Var4 != null) {
                    kp0.M(ai0Var, null, new o9(bg1Var4, kc5Var, list2, (ne0) null), 3);
                }
                return t45Var;
            case 19:
                y84 y84Var = (y84) obj4;
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                float h2 = ((o01) obj5).a.h();
                t24Var2.K(Float.intBitsToFloat((int) (t24Var2.F & 4294967295L)) * (1.0f - h2));
                t24Var2.c(b33.x(1.0f - (((Boolean) ((w83) obj3).getValue()).booleanValue() ? (y84Var != null ? y84Var.a.h() : 1.0f) / 0.5f : 0.0f), 0.0f, 1.0f) * b33.x(h2 / 0.33f, 0.0f, 1.0f));
                return t45Var;
            case 20:
                uq1 uq1Var = (uq1) obj;
                uq1Var.getClass();
                ((w83) obj4).setValue(Boolean.FALSE);
                ((pg1) obj5).f(uq1Var, Integer.valueOf(((qm3) obj3).h()));
                return t45Var;
            case 21:
                xy1 xy1Var = (xy1) obj5;
                q22 q22Var = (q22) obj4;
                cu1 cu1Var = (cu1) obj3;
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                boolean c3 = xy1Var.c();
                gz1 gz1Var = xy1Var.a;
                if (c3) {
                    gz1Var.getClass();
                    long j9 = jz1Var.j();
                    uk ukVar = ((tk) gz1Var).b;
                    ukVar.getClass();
                    gz1Var = new tk(j9, ukVar);
                }
                jz1 e4 = xy1Var.e(jz1Var, q22Var, gz1Var, cu1Var);
                if (e4 != null) {
                    return e4.w();
                }
                return null;
            case 22:
                Collection collection = (Collection) obj5;
                y02 y02Var = (y02) obj4;
                Long l = (Long) obj3;
                jz1 jz1Var2 = (jz1) obj;
                jz1Var2.getClass();
                List list3 = jz1Var2.a;
                Iterator it = list3.iterator();
                int i7 = 0;
                while (true) {
                    if (it.hasNext()) {
                        long j10 = ((pz1) it.next()).a;
                        if (l == null || j10 != l.longValue()) {
                            i7++;
                        }
                    } else {
                        i7 = -1;
                    }
                }
                if (i7 < 0) {
                    i7 = 0;
                }
                cu1 cu1Var2 = (cu1) y02Var.q.o.getValue();
                collection.getClass();
                cu1Var2.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = kf2.t.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    kf2 kf2Var = (kf2) next;
                    if (collection.contains(kf2Var) && !jz1Var2.e().contains(kf2Var)) {
                        arrayList2.add(next);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return null;
                }
                long j11 = jz1Var2.j();
                ArrayList arrayList3 = new ArrayList(w70.s(arrayList2, 10));
                int size2 = arrayList2.size();
                int i8 = 0;
                int i9 = 0;
                while (i9 < size2) {
                    Object obj6 = arrayList2.get(i9);
                    i9++;
                    int i10 = i8 + 1;
                    if (i8 < 0) {
                        Throwable th4 = th;
                        w70.g0();
                        throw th4;
                    }
                    arrayList3.add(new m61(i8 + j11, (kf2) obj6));
                    size2 = size2;
                    i8 = i10;
                    th = th;
                }
                ?? r23 = th;
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    a80.k0(arrayList4, ((pz1) it3.next()).b);
                }
                ArrayList F0 = v70.F0(arrayList4, jz1Var2.b);
                ArrayList arrayList5 = new ArrayList();
                int size3 = F0.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj7 = F0.get(i11);
                    i11++;
                    if (obj7 instanceof id1) {
                        arrayList5.add(obj7);
                    }
                }
                int size4 = arrayList5.size();
                int i12 = 0;
                while (true) {
                    if (i12 < size4) {
                        obj2 = arrayList5.get(i12);
                        i12++;
                        List list4 = ((id1) obj2).c;
                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                            Iterator it4 = list4.iterator();
                            while (it4.hasNext()) {
                                if (((ne2) it4.next()) instanceof m61) {
                                }
                            }
                        }
                    } else {
                        obj2 = r23;
                    }
                }
                id1 id1Var = (id1) obj2;
                int y = b33.y(i7, 0, list3.size());
                return id1Var != null ? jz1Var2.o(id1.c(id1Var, r23, v70.F0(id1Var.c, arrayList3), r23, 11)) : arrayList3.size() == 1 ? jz1Var2.l((gz1) v70.H0(arrayList3), y, r23, cu1Var2) : jz1Var2.l(new id1(j11 + arrayList3.size(), "Liquid OS", arrayList3), y, r23, cu1Var2);
            case 23:
                az3 az3Var = (az3) obj5;
                String str9 = (String) obj4;
                LocalDate localDate = (LocalDate) obj3;
                jz1 jz1Var3 = (jz1) obj;
                jz1Var3.getClass();
                if (!jz1Var3.d.isEmpty()) {
                    return jz1Var3;
                }
                az3Var.o = true;
                long j12 = jz1Var3.j();
                str9.getClass();
                localDate.getClass();
                tq1 tq1Var = new tq1(j12, uq1.G, (jk4) null, v70.A0(w70.Q(y02.y), "\n", null, null, new gv4((byte) 26), 30), 20);
                uq1 uq1Var2 = uq1.A;
                LocalDate of = LocalDate.of(localDate.getYear() + 1, 1, 1);
                of.getClass();
                String localDate2 = of.toString();
                localDate2.getClass();
                return jz1.a(jz1Var3, null, null, 0, w70.R(tq1Var, new tq1(j12 + 1, uq1Var2, (jk4) null, ru3.o(localDate2, "|", str9), 20), new tq1(j12 + 2, uq1.C, (jk4) null, (String) null, 28), new tq1(j12 + 3, uq1.t, (jk4) null, (String) null, 28)), 7);
            case 24:
                int y2 = b33.y(b33.W(((Float) obj).floatValue()), 0, w70.G((s52) obj5));
                ((qm3) obj4).i(y2);
                ((bg1) ((w83) obj3).getValue()).k(Integer.valueOf(y2));
                return Boolean.TRUE;
            case 25:
                int i13 = ou2.b;
                ((bz3) obj5).o = ((Number) ((w83) obj3).getValue()).floatValue();
                ((bz3) obj4).o = 0.0f;
                return t45Var;
            case 26:
                w83 w83Var2 = (w83) obj4;
                w83 w83Var3 = (w83) obj3;
                ju2 ju2Var2 = (ju2) obj;
                ju2Var2.getClass();
                if (((l21) obj5).a) {
                    cz2Var = (cz2) w83Var2.getValue();
                    set = null;
                    i = 1919;
                    pu2Var = null;
                    f = 0.0f;
                    iu2Var = null;
                    f2 = 0.0f;
                    z = false;
                    f3 = 0.0f;
                    arrayList = null;
                    ju2Var = null;
                } else {
                    cz2Var = (cz2) w83Var2.getValue();
                    set = null;
                    i = 1791;
                    pu2Var = null;
                    f = 0.0f;
                    iu2Var = null;
                    f2 = 0.0f;
                    z = false;
                    f3 = 0.0f;
                    arrayList = null;
                    ju2Var = ju2Var2;
                    ju2Var2 = null;
                }
                w83Var2.setValue(cz2.a(cz2Var, pu2Var, f, iu2Var, f2, z, f3, arrayList, ju2Var2, ju2Var, set, i));
                w83Var3.setValue(null);
                return t45Var;
            case 27:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.d(hb4Var2, (String) obj5);
                eb4.j(hb4Var2, 0);
                eb4.c(hb4Var2, null, new uj((bg1) obj4, (w83) obj3, (byte) 5));
                return t45Var;
            case 28:
                ((bg1) obj5).k(cz2.a((cz2) obj4, (pu2) obj3, 0.0f, null, 0.0f, false, 0.0f, null, null, null, null, 2046));
                return t45Var;
            default:
                ((bg1) obj5).k(cz2.a((cz2) obj4, null, 0.0f, (iu2) obj3, 0.0f, false, 0.0f, null, null, null, null, 2043));
                return t45Var;
        }
    }

    public /* synthetic */ rd(zd0 zd0Var, m55 m55Var, yb2 yb2Var, v84 v84Var) {
        this.o = (byte) 4;
        this.p = zd0Var;
        this.q = yb2Var;
        this.r = v84Var;
    }

    public /* synthetic */ rd(bz3 bz3Var, t84 t84Var, bz3 bz3Var2, sp0 sp0Var) {
        this.o = (byte) 8;
        this.p = bz3Var;
        this.q = t84Var;
        this.r = bz3Var2;
    }

    public /* synthetic */ rd(y75 y75Var, gl2 gl2Var, y75 y75Var2) {
        this.o = (byte) 0;
        this.p = y75Var;
        this.r = gl2Var;
        this.q = y75Var2;
    }

    public /* synthetic */ rd(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }
}
