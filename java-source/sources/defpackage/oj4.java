package defpackage;

import android.content.BroadcastReceiver;
import com.siddastic.launcher.core.data.widgets.WidgetRestoreReceiver;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oj4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public Object u;
    public Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj4(Object obj, Object obj2, Object obj3, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 1:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((oj4) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 6:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 9:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 10:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 11:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case w17.c /* 12 */:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 13:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 14:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case ho4.e /* 15 */:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 16:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((oj4) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                oj4 oj4Var = new oj4((pg1) this.v, (w83) obj2, ne0Var, (byte) 0);
                oj4Var.u = obj;
                return oj4Var;
            case 1:
                return new oj4((hm4) this.u, (sn) this.v, (bk) obj2, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new oj4((hm4) this.u, (bk) this.v, (vy3) obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new oj4((hu4) this.u, (bv3) this.v, (xs3) obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new oj4((dx4) obj2, ne0Var, (byte) 4);
            case 5:
                oj4 oj4Var2 = new oj4((File) obj2, ne0Var, (byte) 5);
                oj4Var2.u = obj;
                return oj4Var2;
            case 6:
                return new oj4((er2) this.u, (pg1) this.v, (w83) obj2, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new oj4((tl3) this.u, (List) this.v, (y4) obj2, ne0Var, (byte) 7);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new oj4((dd5) this.v, (yd5) obj2, ne0Var, (byte) 8);
            case 9:
                return new oj4((WidgetRestoreReceiver) this.u, (Map) this.v, (BroadcastReceiver.PendingResult) obj2, ne0Var, (byte) 9);
            case 10:
                return new oj4((pm3) this.u, (tl3) this.v, (w83) obj2, ne0Var, (byte) 10);
            case 11:
                return new oj4((re) this.u, (hn4) this.v, (w83) obj2, ne0Var, (byte) 11);
            case w17.c /* 12 */:
                return new oj4((jk5) this.u, (vq1) this.v, (String) obj2, ne0Var, (byte) 12);
            case 13:
                return new oj4((jk5) this.u, (p12) this.v, (p12) obj2, ne0Var, (byte) 13);
            case 14:
                return new oj4((jk5) this.u, (md1) this.v, (String) obj2, ne0Var, (byte) 14);
            case ho4.e /* 15 */:
                return new oj4((jk5) this.u, (p12) this.v, (jk4) obj2, ne0Var, (byte) 15);
            case 16:
                return new oj4((jk5) this.u, (p12) this.v, (dc5) obj2, ne0Var, (byte) 16);
            default:
                return new oj4((jk5) this.u, (nm4) this.v, (p12) obj2, ne0Var, (byte) 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v4, types: [z8] */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object Z;
        m93 m93Var;
        dx4 dx4Var;
        Object value;
        Object value2;
        rx4 rx4Var;
        LinkedHashMap linkedHashMap;
        Object Z2;
        yv3 yv3Var;
        yv3 yv3Var2;
        kn4 kn4Var;
        Object a;
        Object c;
        byte b = this.s;
        byte b2 = 5;
        final byte b3 = 0;
        t45 t45Var = t45.a;
        Object obj2 = this.w;
        bi0 bi0Var = bi0.o;
        final byte b4 = 1;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                ai0 ai0Var = (ai0) this.u;
                pg1 pg1Var = (pg1) this.v;
                yv3 yv3Var3 = new yv3((w83) obj2, ai0Var.j());
                this.t = true;
                return pg1Var.f(yv3Var3, this) == bi0Var ? bi0Var : t45Var;
            case 1:
                boolean z2 = this.t;
                if (z2) {
                    if (z2) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                sl4 sl4Var = ((hm4) this.u).e;
                if (sl4Var == null) {
                    return t45Var;
                }
                sn snVar = (sn) this.v;
                String str = snVar.a;
                uk ukVar = snVar.b;
                String str2 = snVar.c;
                String str3 = ((bk) obj2).b;
                str.getClass();
                ukVar.getClass();
                str2.getClass();
                str3.getClass();
                this.t = true;
                gk2 gk2Var = sl4Var.a;
                String str4 = ukVar.a;
                long j = ukVar.c;
                str4.getClass();
                Object m = gk2Var.m("shortcut:" + str4 + "/" + str + "#" + j, this);
                if (m != bi0Var) {
                    m = t45Var;
                }
                return m == bi0Var ? bi0Var : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                bk bkVar = (bk) this.v;
                hm4 hm4Var = (hm4) this.u;
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    lq0 lq0Var = vw0.a;
                    bq0 bq0Var = bq0.q;
                    fj2 fj2Var = new fj2(hm4Var, bkVar, ne0Var, (byte) 12);
                    this.t = true;
                    Z = kp0.Z(bq0Var, fj2Var, this);
                    if (Z == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z3) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                    Z = obj;
                }
                kn4 kn4Var2 = hm4Var.j;
                ol4 ol4Var = new ol4(bkVar, (vy3) obj2, o35.Y((List) Z));
                kn4Var2.getClass();
                kn4Var2.k(null, ol4Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z4 = this.t;
                if (z4) {
                    if (z4) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                hu4 hu4Var = (hu4) this.u;
                bv3 bv3Var = (bv3) this.v;
                long j2 = ((xs3) obj2).c;
                this.t = true;
                hu4 hu4Var2 = new hu4(hu4Var.v, hu4Var.w, this);
                hu4Var2.t = bv3Var;
                hu4Var2.u = j2;
                return hu4Var2.t(t45Var) == bi0Var ? bi0Var : t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                dx4 dx4Var2 = (dx4) obj2;
                boolean z5 = this.t;
                if (!z5) {
                    u42.R(obj);
                    m93Var = dx4Var2.g;
                    this.u = m93Var;
                    this.v = dx4Var2;
                    this.t = true;
                    if (m93Var.b(this) == bi0Var) {
                        return bi0Var;
                    }
                    dx4Var = dx4Var2;
                } else {
                    if (!z5) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dx4 dx4Var3 = (dx4) this.v;
                    m93 m93Var2 = (m93) this.u;
                    u42.R(obj);
                    m93Var = m93Var2;
                    dx4Var = dx4Var3;
                }
                try {
                    if (((rx4) dx4Var.f.getValue()).a == null) {
                        dx4Var.d();
                    }
                    kn4 kn4Var3 = dx4Var.f;
                    do {
                        value = kn4Var3.getValue();
                    } while (!kn4Var3.i(value, rx4.a((rx4) value, null, false, false, dx4Var.a.e(), null, null, null, 119)));
                    if (dx4Var.h == 0 || ((Number) dx4Var.e.a()).longValue() - dx4Var.h >= 21600000) {
                        dx4Var.b();
                    }
                    m93Var.e(null);
                    kn4 kn4Var4 = dx4Var2.f;
                    ow4 ow4Var = ((rx4) kn4Var4.getValue()).a;
                    List<l40> list = ow4Var != null ? ow4Var.b : null;
                    if (list == null) {
                        list = s31.o;
                    }
                    for (l40 l40Var : list) {
                        Map map = ((rx4) kn4Var4.getValue()).g;
                        String str5 = l40Var.a;
                        if (!map.containsKey(str5)) {
                            mx4 mx4Var = dx4Var2.a;
                            mx4Var.getClass();
                            gr4 gr4Var = mx4Var.e;
                            File file = new File((File) gr4Var.getValue(), str5 + "." + l40Var.b);
                            if (!file.isFile()) {
                                try {
                                    byte[] b5 = mx4Var.b(l40Var, l40Var.f);
                                    ((File) gr4Var.getValue()).mkdirs();
                                    File[] listFiles = ((File) gr4Var.getValue()).listFiles(new ix4(l40Var, (byte) 0));
                                    if (listFiles != null) {
                                        for (File file2 : listFiles) {
                                            file2.delete();
                                        }
                                    }
                                    mx4.h(file, b5);
                                } catch (IOException unused) {
                                    file = null;
                                }
                            }
                            if (file != null) {
                                do {
                                    value2 = kn4Var4.getValue();
                                    rx4Var = (rx4) value2;
                                    Map map2 = rx4Var.g;
                                    map2.getClass();
                                    if (map2.isEmpty()) {
                                        ?? singletonMap = Collections.singletonMap(str5, file);
                                        singletonMap.getClass();
                                        linkedHashMap = singletonMap;
                                    } else {
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map2);
                                        linkedHashMap2.put(str5, file);
                                        linkedHashMap = linkedHashMap2;
                                    }
                                } while (!kn4Var4.i(value2, rx4.a(rx4Var, null, false, false, null, null, null, linkedHashMap, 63)));
                            }
                        }
                    }
                    return t45Var;
                } finally {
                    m93Var.e(null);
                }
            case 5:
                yv3 yv3Var4 = (yv3) this.u;
                boolean z6 = this.t;
                if (!z6) {
                    u42.R(obj);
                    File file3 = (File) obj2;
                    yv3Var = yv3Var4;
                    if (file3 != null) {
                        lq0 lq0Var2 = vw0.a;
                        bq0 bq0Var2 = bq0.q;
                        j8 j8Var = new j8(file3, ne0Var, (byte) 18);
                        this.u = null;
                        this.v = yv3Var4;
                        this.t = true;
                        Z2 = kp0.Z(bq0Var2, j8Var, this);
                        yv3Var2 = yv3Var4;
                        if (Z2 == bi0Var) {
                            return bi0Var;
                        }
                    }
                    yv3Var.setValue(ne0Var);
                    return t45Var;
                }
                if (!z6) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yv3 yv3Var5 = (yv3) this.v;
                u42.R(obj);
                Z2 = obj;
                yv3Var2 = yv3Var5;
                yv3Var = yv3Var2;
                ne0Var = (z8) Z2;
                yv3Var.setValue(ne0Var);
                return t45Var;
            case 6:
                boolean z7 = this.t;
                if (z7) {
                    if (z7) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                er2 er2Var = (er2) this.u;
                pj4 pj4Var = new pj4(this.v, obj2, ne0Var, (byte) 6);
                this.t = true;
                return d7.J(er2Var, rq2.r, pj4Var, this) == bi0Var ? bi0Var : t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.t;
                if (z8) {
                    if (z8) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                ha1 z9 = w70.z(o35.W(new sz4((tl3) this.u, (byte) 0)));
                m10 m10Var = new m10((List) this.v, (y4) obj2, (byte) 11);
                this.t = true;
                return z9.b(m10Var, this) == bi0Var ? bi0Var : t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                boolean z10 = this.t;
                if (!z10) {
                    u42.R(obj);
                    kn4Var = ((dd5) this.v).e;
                    this.u = kn4Var;
                    this.t = true;
                    a = ((yd5) obj2).a(this);
                    if (a == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z10) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kn4 kn4Var5 = (kn4) this.u;
                    u42.R(obj);
                    kn4Var = kn4Var5;
                    a = obj;
                }
                kn4Var.j(a);
                return t45Var;
            case 9:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) obj2;
                boolean z11 = this.t;
                try {
                    if (!z11) {
                        u42.R(obj);
                        y02 y02Var = ((WidgetRestoreReceiver) this.u).c;
                        if (y02Var == null) {
                            x92.g0("home");
                            throw null;
                        }
                        Map map3 = (Map) this.v;
                        this.t = true;
                        c = y02Var.c(this, new iz1(map3, (byte) 1));
                        if (c == bi0Var) {
                            return bi0Var;
                        }
                    } else {
                        if (!z11) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u42.R(obj);
                        c = obj;
                    }
                    ((Boolean) c).getClass();
                    return t45Var;
                } finally {
                    pendingResult.finish();
                }
            case 10:
                boolean z12 = this.t;
                if (z12) {
                    if (z12) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                po0 W = o35.W(new qq3(this.u, this.v, (byte) 20));
                es1 es1Var = new es1((w83) obj2, b2);
                this.t = true;
                return W.b(es1Var, this) == bi0Var ? bi0Var : t45Var;
            case 11:
                w83 w83Var = (w83) obj2;
                boolean z13 = this.t;
                if (!z13) {
                    u42.R(obj);
                    hn4 hn4Var = (hn4) this.v;
                    lm4 lm4Var = tj5.a;
                    if (((og3) hn4Var.getValue()) == null && ((zf1) w83Var.getValue()) != null) {
                        re reVar = (re) this.u;
                        Float f = new Float(0.0f);
                        this.t = true;
                        if (reVar.e(this, f) == bi0Var) {
                            return bi0Var;
                        }
                    }
                } else {
                    if (!z13) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                lm4 lm4Var2 = tj5.a;
                w83Var.setValue(null);
                return t45Var;
            case w17.c /* 12 */:
                boolean z14 = this.t;
                if (z14) {
                    if (z14) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                y02 y02Var2 = ((jk5) this.u).b;
                final long j3 = ((vq1) this.v).a;
                final String str6 = (String) obj2;
                this.t = true;
                y02Var2.getClass();
                return y02Var2.c(this, new bg1() { // from class: xz1
                    @Override // defpackage.bg1
                    public final Object k(Object obj3) {
                        byte b6 = b3;
                        String str7 = str6;
                        long j4 = j3;
                        jz1 jz1Var = (jz1) obj3;
                        switch (b6) {
                            case u42.s /* 0 */:
                                jz1Var.getClass();
                                gz1 b7 = jz1Var.b(j4);
                                tq1 tq1Var = b7 instanceof tq1 ? (tq1) b7 : null;
                                return tq1Var != null ? jz1Var.n(tq1.c(tq1Var, null, str7, null, 23)) : jz1Var;
                            default:
                                jz1Var.getClass();
                                str7.getClass();
                                gz1 b8 = jz1Var.b(j4);
                                id1 id1Var = b8 instanceof id1 ? (id1) b8 : null;
                                return id1Var != null ? jz1Var.o(id1.c(id1Var, str7, null, null, 13)) : jz1Var;
                        }
                    }
                }) == bi0Var ? bi0Var : t45Var;
            case 13:
                boolean z15 = this.t;
                if (z15) {
                    if (z15) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                y02 y02Var3 = ((jk5) this.u).b;
                long id = ((p12) this.v).getId();
                p12 p12Var = (p12) obj2;
                Long l = p12Var != null ? new Long(p12Var.getId()) : null;
                this.t = true;
                y02Var3.getClass();
                return y02Var3.c(this, new cs0(id, (Object) l, (byte) 4)) == bi0Var ? bi0Var : t45Var;
            case 14:
                boolean z16 = this.t;
                if (z16) {
                    if (z16) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                y02 y02Var4 = ((jk5) this.u).b;
                final long j4 = ((md1) this.v).a;
                final String str7 = (String) obj2;
                this.t = true;
                y02Var4.getClass();
                return y02Var4.c(this, new bg1() { // from class: xz1
                    @Override // defpackage.bg1
                    public final Object k(Object obj3) {
                        byte b6 = b4;
                        String str72 = str7;
                        long j42 = j4;
                        jz1 jz1Var = (jz1) obj3;
                        switch (b6) {
                            case u42.s /* 0 */:
                                jz1Var.getClass();
                                gz1 b7 = jz1Var.b(j42);
                                tq1 tq1Var = b7 instanceof tq1 ? (tq1) b7 : null;
                                return tq1Var != null ? jz1Var.n(tq1.c(tq1Var, null, str72, null, 23)) : jz1Var;
                            default:
                                jz1Var.getClass();
                                str72.getClass();
                                gz1 b8 = jz1Var.b(j42);
                                id1 id1Var = b8 instanceof id1 ? (id1) b8 : null;
                                return id1Var != null ? jz1Var.o(id1.c(id1Var, str72, null, null, 13)) : jz1Var;
                        }
                    }
                }) == bi0Var ? bi0Var : t45Var;
            case ho4.e /* 15 */:
                boolean z17 = this.t;
                if (z17) {
                    if (z17) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                y02 y02Var5 = ((jk5) this.u).b;
                this.t = true;
                y02Var5.getClass();
                return y02Var5.c(this, new in(((p12) this.v).getId(), (jk4) obj2, y02Var5)) == bi0Var ? bi0Var : t45Var;
            case 16:
                boolean z18 = this.t;
                if (z18) {
                    if (z18) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                y02 y02Var6 = ((jk5) this.u).b;
                this.t = true;
                y02Var6.getClass();
                return y02Var6.c(this, new cs0(((p12) this.v).getId(), (dc5) obj2, b2)) == bi0Var ? bi0Var : t45Var;
            default:
                boolean z19 = this.t;
                if (z19) {
                    if (z19) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                y02 y02Var7 = ((jk5) this.u).b;
                final long j5 = ((nm4) this.v).a;
                final long id2 = ((p12) obj2).getId();
                this.t = true;
                y02Var7.getClass();
                return y02Var7.c(this, new bg1() { // from class: zz1
                    @Override // defpackage.bg1
                    public final Object k(Object obj3) {
                        jz1 jz1Var = (jz1) obj3;
                        jz1Var.getClass();
                        gz1 b6 = jz1Var.b(j5);
                        pd5 pd5Var = b6 instanceof pd5 ? (pd5) b6 : null;
                        if (pd5Var != null) {
                            Iterator it = pd5Var.c.iterator();
                            int i = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i = -1;
                                    break;
                                }
                                if (((qm4) it.next()).getId() == id2) {
                                    break;
                                }
                                i++;
                            }
                            Integer valueOf = Integer.valueOf(i);
                            if (i < 0) {
                                valueOf = null;
                            }
                            pd5 d = valueOf != null ? pd5Var.d(valueOf.intValue()) : null;
                            if (d != null) {
                                return jz1Var.o(d);
                            }
                        }
                        return jz1Var;
                    }
                }) == bi0Var ? bi0Var : t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj4(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj4(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = obj;
    }
}
