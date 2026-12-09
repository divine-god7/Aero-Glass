package defpackage;

import android.graphics.Rect;
import android.util.LruCache;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class e6 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ e6(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float b;
        long floatToRawIntBits;
        int floatToRawIntBits2;
        List list;
        byte b2 = this.o;
        long j = 0;
        r9 = false;
        boolean z = false;
        Object obj2 = this.p;
        switch (b2) {
            case u42.s /* 0 */:
                s03 s03Var = (s03) obj;
                n6 n6Var = ((g6) obj2).D;
                if (n6Var.getInsetsListener().u.h() > 0) {
                    s73 s73Var = pf5.a;
                    s03Var.o = true;
                    u03 u03Var = s03Var.r;
                    ok2 K0 = u03Var.K0();
                    if (t82.a(s03Var.p, 9223372034707292159L)) {
                        s03Var.p = u42.M(K0.c(0L));
                        s03Var.q = K0.S();
                    }
                    u03Var.N0().U.b();
                    long S = K0.S();
                    q83 q83Var = n6Var.getInsetsListener().t;
                    int i = (int) (S >> 32);
                    int i2 = (int) (S & 4294967295L);
                    nf5[] nf5VarArr = pf5.b;
                    int length = nf5VarArr.length;
                    int i3 = 0;
                    while (i3 < length) {
                        nf5 nf5Var = nf5VarArr[i3];
                        Object g = q83Var.g(nf5Var);
                        g.getClass();
                        eg5 eg5Var = (eg5) g;
                        int i4 = i2;
                        int i5 = i;
                        pf5.a(s03Var, ((of5) nf5Var).c, eg5Var.h, i5, i4);
                        if (((Boolean) eg5Var.b.getValue()).booleanValue()) {
                            pf5.a(s03Var, eg5Var.f, eg5Var.j, i5, i4);
                            pf5.a(s03Var, eg5Var.g, eg5Var.k, i5, i4);
                        }
                        pf5.a(s03Var, ((of5) nf5Var).d, eg5Var.i, i5, i4);
                        i3++;
                        i = i5;
                        i2 = i4;
                    }
                    h83 h83Var = n6Var.getInsetsListener().v;
                    if (h83Var.j()) {
                        sj4 sj4Var = n6Var.getInsetsListener().w;
                        Object[] objArr = h83Var.a;
                        int i6 = h83Var.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            w83 w83Var = (w83) objArr[i7];
                            o72 o72Var = (o72) sj4Var.get(i7);
                            Rect rect = (Rect) w83Var.getValue();
                            s03Var.a(o72Var.b(), rect.left);
                            s03Var.a(o72Var.d(), rect.top);
                            s03Var.a(o72Var.c(), rect.right);
                            s03Var.a(o72Var.a(), rect.bottom);
                        }
                    }
                }
                return t45.a;
            case 1:
                ((b43) obj).getClass();
                ((x8) obj2).b.e();
                return t45.a;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                il2Var.a();
                h01.W(il2Var, (z8) obj2, 0.0f, null, 62);
                return t45.a;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                wb0 wb0Var = (wb0) obj2;
                wb wbVar = wb0Var.x;
                if (wbVar != null) {
                    return wbVar;
                }
                wb wbVar2 = new wb(wb0Var.a);
                wb0Var.x = wbVar2;
                return wbVar2;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ep0 ep0Var = (ep0) obj2;
                gr4 gr4Var = ep0Var.j;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    ep0Var.h.u(new h81(th));
                }
                if (gr4Var.a()) {
                    ((n71) gr4Var.getValue()).close();
                }
                return t45.a;
            case 5:
                x35 x35Var = (x35) obj;
                return ((qd1) obj2).a(new x35(null, x35Var.b, x35Var.c, x35Var.d, x35Var.e)).getValue();
            case 6:
                dn1 dn1Var = (dn1) obj2;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float floatValue = ((Number) dn1Var.b.d()).floatValue();
                long j2 = t24Var.F;
                float max = Math.max(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
                if (max <= 0.0f) {
                    b = 0.0f;
                } else {
                    b = (t24Var.b() * 14.0f) / max;
                    if (b > 0.15f) {
                        b = 0.15f;
                    }
                }
                float f = (b * floatValue) + 1.0f;
                float b3 = t24Var.H.b() * 6.0f;
                long j3 = ((qc3) dn1Var.d.getValue()).a;
                if (b3 > 0.0f) {
                    float f2 = 4.0f * b3;
                    j = (Float.floatToRawIntBits(((float) Math.tanh(Float.intBitsToFloat((int) (j3 & 4294967295L)) / f2)) * b3) & 4294967295L) | (Float.floatToRawIntBits(((float) Math.tanh(Float.intBitsToFloat((int) (j3 >> 32)) / f2)) * b3) << 32);
                }
                float d = qc3.d(j) / b3;
                if (d > 1.0f) {
                    d = 1.0f;
                }
                float f3 = d * 0.05f;
                int i8 = (int) (j >> 32);
                int i9 = (int) (j & 4294967295L);
                if (Math.abs(Float.intBitsToFloat(i8)) >= Math.abs(Float.intBitsToFloat(i9))) {
                    floatToRawIntBits = Float.floatToRawIntBits(f3 + 1.0f);
                    floatToRawIntBits2 = Float.floatToRawIntBits(1.0f - (f3 / 2.0f));
                } else {
                    floatToRawIntBits = Float.floatToRawIntBits(1.0f - (f3 / 2.0f));
                    floatToRawIntBits2 = Float.floatToRawIntBits(f3 + 1.0f);
                }
                long j4 = (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L);
                t24Var.p((((Float.intBitsToFloat((int) (j4 >> 32)) - 1.0f) * floatValue) + 1.0f) * f);
                t24Var.q((((Float.intBitsToFloat((int) (j4 & 4294967295L)) - 1.0f) * floatValue) + 1.0f) * f);
                t24Var.I(Float.intBitsToFloat(i8) * floatValue);
                t24Var.K(Float.intBitsToFloat(i9) * floatValue);
                return t45.a;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((w83) obj2).setValue((ay) obj);
                return t45.a;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                i10 i10Var = (i10) obj2;
                t45 t45Var = t45.a;
                if (xs1.b.compareAndSet(false, true)) {
                    i10Var.c(t45Var);
                }
                return t45Var;
            case 9:
                h01 h01Var = (h01) obj;
                b40 i10 = h01Var.L().i();
                pg1 pg1Var = ((vt1) obj2).r;
                if (pg1Var != null) {
                    pg1Var.f(i10, (tt1) h01Var.L().p);
                }
                return t45.a;
            case 10:
                eu1 eu1Var = (eu1) obj2;
                c65 c65Var = (c65) obj;
                eu1Var.g(c65Var);
                bg1 bg1Var = eu1Var.i;
                if (bg1Var != null) {
                    bg1Var.k(c65Var);
                }
                return t45.a;
            case 11:
                uk ukVar = (uk) obj;
                jf2 jf2Var = ((y02) obj2).i;
                if (jf2Var != null && jf2Var.a(ukVar)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case w17.c /* 12 */:
                return new qc3(((aa5) obj2).a(((Float) obj).floatValue()));
            case 13:
                b92 b92Var = (b92) obj;
                long j5 = b92Var.a;
                ((r12) obj2).a.setValue(b92Var);
                return t45.a;
            case 14:
                return new r3((ln2) obj2, true ? (byte) 1 : (byte) 0);
            case ho4.e /* 15 */:
                return new r3((zn2) obj2, (byte) 3);
            case 16:
                w54 w54Var = (w54) obj2;
                return Boolean.valueOf(w54Var != null ? w54Var.d(obj) : true);
            case 17:
                ((h83) obj2).a((e53) obj);
                return Boolean.TRUE;
            case 18:
                ez3 ez3Var = (ez3) obj2;
                l25 l25Var = (l25) obj;
                l25Var.getClass();
                eo2 eo2Var = ((n25) l25Var).C;
                List list2 = (List) ez3Var.o;
                if (list2 != null) {
                    list2.add(eo2Var);
                    list = list2;
                } else {
                    list = w70.W(eo2Var);
                }
                ez3Var.o = list;
                return k25.p;
            case 19:
                ((kc0) obj2).c(obj);
                return t45.a;
            case 20:
                ly3 ly3Var = (ly3) obj2;
                Throwable th2 = (Throwable) obj;
                CancellationException a = yv6.a("Recomposer effect job completed", th2);
                synchronized (ly3Var.c) {
                    try {
                        yb2 yb2Var = ly3Var.d;
                        if (yb2Var != null) {
                            kn4 kn4Var = ly3Var.u;
                            iy3 iy3Var = iy3.p;
                            kn4Var.getClass();
                            kn4Var.k(null, iy3Var);
                            yb2Var.e(a);
                            ly3Var.r = null;
                            yb2Var.w(new ow1(ly3Var, th2, (byte) 28));
                        } else {
                            ly3Var.e = a;
                            kn4 kn4Var2 = ly3Var.u;
                            iy3 iy3Var2 = iy3.o;
                            kn4Var2.getClass();
                            kn4Var2.k(null, iy3Var2);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return t45.a;
            case 21:
                LruCache lruCache = ((l14) obj2).t;
                b43 b43Var = (b43) obj;
                b43Var.getClass();
                int ordinal = b43Var.ordinal();
                if (ordinal == 0) {
                    lruCache.trimToSize(lruCache.maxSize() / 2);
                } else {
                    if (ordinal != 1) {
                        kp.r();
                        return null;
                    }
                    lruCache.evictAll();
                }
                return t45.a;
            case 22:
                w54 w54Var2 = ((u54) obj2).q;
                return Boolean.valueOf(w54Var2 != null ? w54Var2.d(obj) : true);
            case 23:
                x84 x84Var = (x84) obj2;
                return new qc3(x84Var.d(x84Var.k, ((qc3) obj).a, x84Var.j));
            case 24:
                eb4.j((hb4) obj, ((t34) obj2).a);
                return t45.a;
            case 25:
                ((List) obj).add((Float) ((no2) obj2).a());
                return true;
            case 26:
                obj.getClass();
                return ((l3) obj2).a();
            case 27:
                hh4 hh4Var = (hh4) obj2;
                t24 t24Var2 = (t24) obj;
                t24Var2.p(hh4Var.C);
                t24Var2.q(hh4Var.D);
                t24Var2.c(hh4Var.E);
                t24Var2.I(0.0f);
                t24Var2.K(0.0f);
                t24Var2.r(0.0f);
                t24Var2.k(0.0f);
                t24Var2.l(0.0f);
                t24Var2.o(0.0f);
                t24Var2.g(hh4Var.F);
                t24Var2.F(hh4Var.G);
                t24Var2.t(hh4Var.H);
                t24Var2.h(hh4Var.I);
                t24Var2.j(null);
                t24Var2.e(hh4Var.J);
                t24Var2.x(hh4Var.K);
                t24Var2.i(0);
                byte b4 = hh4Var.L;
                if (t24Var2.K != b4) {
                    t24Var2.o |= 524288;
                    t24Var2.K = b4;
                }
                kk2 kk2Var = hh4Var.M;
                if (!x92.j(t24Var2.G, kk2Var)) {
                    t24Var2.o |= 1048576;
                    t24Var2.G = kk2Var;
                }
                return t45.a;
            case 28:
                oh4 oh4Var = (oh4) obj2;
                pb4 pb4Var = oh4Var.f;
                pb4Var.getClass();
                if (!x92.j(oh4Var.f, pb4Var)) {
                    cu3.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                r83 r83Var = oh4Var.e;
                Object obj3 = oh4Var.c;
                if (r83Var != null) {
                    if (obj3 != null) {
                        cu3.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    r83Var.a(obj);
                } else if (obj3 == null) {
                    oh4Var.c = obj;
                } else {
                    r83 r83Var2 = v64.a;
                    r83 r83Var3 = new r83();
                    r83Var3.a(obj3);
                    r83Var3.a(obj);
                    oh4Var.e = r83Var3;
                    oh4Var.c = null;
                }
                return t45.a;
            default:
                xi4 xi4Var = (xi4) ((bg1) obj2).k((cj4) obj);
                synchronized (ej4.c) {
                    ej4.d = ej4.d.h(xi4Var.g());
                }
                return xi4Var;
        }
    }
}
