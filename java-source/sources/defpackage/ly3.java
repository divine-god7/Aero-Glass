package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ly3 extends fc0 {
    public final md a;
    public final sk b;
    public final Object c;
    public yb2 d;
    public Throwable e;
    public final ArrayList f;
    public List g;
    public r83 h;
    public final z83 i;
    public final ArrayList j;
    public final ArrayList k;
    public final q83 l;
    public final f44 m;
    public final q83 n;
    public final q83 o;
    public ArrayList p;
    public r83 q;
    public x30 r;
    public final kn4 s;
    public boolean t;
    public final kn4 u;
    public final sk v;
    public final ac2 w;
    public final rh0 x;
    public final g70 y;
    public static final kn4 z = o35.f(zp3.r);
    public static final AtomicReference A = new AtomicReference(Boolean.FALSE);

    public ly3(rh0 rh0Var) {
        md mdVar = new md(new gy3(this, (byte) 0));
        this.a = mdVar;
        gy3 gy3Var = new gy3(this, (byte) 1);
        sk skVar = new sk();
        skVar.o = new mq(0);
        skVar.p = new k5();
        skVar.q = new ic(skVar, gy3Var, (byte) 10);
        this.b = skVar;
        this.c = new Object();
        this.f = new ArrayList();
        this.h = new r83();
        this.i = new z83(new kc0[16]);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new q83();
        this.m = new f44((byte) 9);
        this.n = new q83();
        this.o = new q83();
        this.s = o35.f(null);
        this.u = o35.f(iy3.q);
        this.v = new sk((byte) 15);
        ac2 ac2Var = new ac2((yb2) rh0Var.q(c53.x));
        byte b = 20;
        ac2Var.w(new e6(this, b));
        this.w = ac2Var;
        this.x = rh0Var.l(mdVar).l(ac2Var);
        this.y = new g70(b);
    }

    public static final void B(ly3 ly3Var, k63 k63Var, k63 k63Var2) {
        List e = k63Var2.e();
        if (e != null) {
            int size = e.size();
            for (int i = 0; i < size; i++) {
                k63 k63Var3 = (k63) e.get(i);
                f44 f44Var = ly3Var.m;
                i63 c = k63Var3.c();
                x93 x93Var = new x93(k63Var3, k63Var);
                g73.a((q83) f44Var.p, c, x93Var);
                g73.a((q83) f44Var.q, x93Var.a(), c);
                B(ly3Var, k63Var, k63Var3);
            }
        }
    }

    public static final void K(ArrayList arrayList, ly3 ly3Var, kc0 kc0Var) {
        arrayList.clear();
        synchronized (ly3Var.c) {
            Iterator it = ly3Var.k.iterator();
            while (it.hasNext()) {
                k63 k63Var = (k63) it.next();
                if (k63Var.b().equals(kc0Var)) {
                    arrayList.add(k63Var);
                    it.remove();
                }
            }
        }
    }

    public static void z(v83 v83Var) {
        try {
            if (v83Var.w() instanceof yi4) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            v83Var.c();
        }
    }

    public final void A() {
        synchronized (this.c) {
            if (((iy3) this.u.getValue()).compareTo(iy3.s) >= 0) {
                kn4 kn4Var = this.u;
                iy3 iy3Var = iy3.p;
                kn4Var.getClass();
                kn4Var.k(null, iy3Var);
            }
        }
        this.w.e(null);
    }

    public final w30 C() {
        kn4 kn4Var = this.u;
        int compareTo = ((iy3) kn4Var.getValue()).compareTo(iy3.p);
        kn4 kn4Var2 = this.s;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.j;
        z83 z83Var = this.i;
        if (compareTo > 0) {
            Object value = kn4Var2.getValue();
            iy3 iy3Var = iy3.t;
            iy3 iy3Var2 = iy3.q;
            if (value == null) {
                if (this.d == null) {
                    this.h = new r83();
                    z83Var.g();
                    if (D() || F()) {
                        iy3Var2 = iy3.r;
                    }
                } else {
                    iy3Var2 = (z83Var.q != 0 || this.h.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || D() || F() || this.l.j()) ? iy3Var : iy3.s;
                }
            }
            kn4Var.k(null, iy3Var2);
            if (iy3Var2 != iy3Var) {
                return null;
            }
            x30 x30Var = this.r;
            this.r = null;
            return x30Var;
        }
        List H = H();
        int size = H.size();
        for (int i = 0; i < size; i++) {
        }
        this.f.clear();
        this.g = s31.o;
        this.h = new r83();
        z83Var.g();
        arrayList2.clear();
        arrayList.clear();
        this.p = null;
        x30 x30Var2 = this.r;
        if (x30Var2 != null) {
            x30Var2.p(null);
        }
        this.r = null;
        kn4Var2.j(null);
        return null;
    }

    public final boolean D() {
        return !this.t && (((mq) ((k5) this.a.q).c).get() & 134217727) > 0;
    }

    public final boolean E() {
        return this.i.q != 0 || D() || F() || this.l.j();
    }

    public final boolean F() {
        return !this.t && (((mq) ((k5) this.b.p).c).get() & 134217727) > 0;
    }

    public final boolean G() {
        boolean z2;
        synchronized (this.c) {
            if (!this.h.h() && this.i.q == 0 && !D()) {
                z2 = F();
            }
        }
        return z2;
    }

    public final List H() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f;
        List arrayList2 = arrayList.isEmpty() ? s31.o : new ArrayList(arrayList);
        this.g = arrayList2;
        return arrayList2;
    }

    public final void I() {
        w30 C;
        synchronized (this.c) {
            C = C();
            if (((iy3) this.u.getValue()).compareTo(iy3.p) <= 0) {
                throw yv6.a("Recomposer shutdown; frame clock awaiter will never resume", this.e);
            }
        }
        if (C != null) {
            ((x30) C).h(t45.a);
        }
    }

    public final void J(kc0 kc0Var) {
        synchronized (this.c) {
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((k63) arrayList.get(i)).b().equals(kc0Var)) {
                    ArrayList arrayList2 = new ArrayList();
                    K(arrayList2, this, kc0Var);
                    while (!arrayList2.isEmpty()) {
                        L(arrayList2, null);
                        K(arrayList2, this, kc0Var);
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0168, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016d, code lost:
    
        if (r4 >= r3) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0177, code lost:
    
        if (((defpackage.dm3) r10.get(r4)).p == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0179, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017c, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018a, code lost:
    
        if (r8 >= r4) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018c, code lost:
    
        r11 = (defpackage.dm3) r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0194, code lost:
    
        if (r11.p != null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0196, code lost:
    
        r11 = (defpackage.k63) r11.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x019f, code lost:
    
        if (r11 == null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a1, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x019d, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a7, code lost:
    
        r4 = r16.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a9, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01aa, code lost:
    
        defpackage.a80.k0(r16.k, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01af, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b0, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01be, code lost:
    
        if (r8 >= r4) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c0, code lost:
    
        r11 = r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01c9, code lost:
    
        if (((defpackage.dm3) r11).p == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01cb, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ce, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01d1, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List L(java.util.List r17, defpackage.r83 r18) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly3.L(java.util.List, r83):java.util.List");
    }

    public final kc0 M(kc0 kc0Var, r83 r83Var) {
        v83 C;
        if (kc0Var.J.F || kc0Var.K == 3) {
            return null;
        }
        r83 r83Var2 = this.q;
        if (r83Var2 == null || !r83Var2.c(kc0Var)) {
            e6 e6Var = new e6(kc0Var, (byte) 19);
            v4 v4Var = new v4(kc0Var, r83Var, (byte) 12);
            xi4 h = ej4.h();
            v83 v83Var = h instanceof v83 ? (v83) h : null;
            if (v83Var == null || (C = v83Var.C(e6Var, v4Var)) == null) {
                kp.w("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    xi4 j = C.j();
                    if (r83Var != null) {
                        try {
                            if (r83Var.h()) {
                                ic icVar = new ic(r83Var, kc0Var, (byte) 11);
                                ih1 ih1Var = kc0Var.J;
                                if (ih1Var.F) {
                                    cc0.a("Preparing a composition while composing is not supported");
                                }
                                ih1Var.F = true;
                                try {
                                    icVar.a();
                                    ih1Var.F = false;
                                } catch (Throwable th) {
                                    ih1Var.F = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            xi4.q(j);
                            throw th2;
                        }
                    }
                    boolean y = kc0Var.y();
                    xi4.q(j);
                    if (y) {
                        return kc0Var;
                    }
                } finally {
                    z(C);
                }
            }
        }
        return null;
    }

    public final void N(Throwable th, kc0 kc0Var) {
        if (!((Boolean) A.get()).booleanValue() || (th instanceof lb0)) {
            synchronized (this.c) {
                am6.b("Error was captured in composition.", th);
                hy3 hy3Var = (hy3) this.s.getValue();
                if (hy3Var != null) {
                    throw hy3Var.a();
                }
                kn4 kn4Var = this.s;
                hy3 hy3Var2 = new hy3(th);
                kn4Var.getClass();
                kn4Var.k(null, hy3Var2);
            }
            throw th;
        }
        synchronized (this.c) {
            try {
                am6.b("Error was captured in composition while live edit was enabled.", th);
                this.j.clear();
                this.i.g();
                this.h = new r83();
                this.k.clear();
                this.l.a();
                this.n.a();
                kn4 kn4Var2 = this.s;
                hy3 hy3Var3 = new hy3(th);
                kn4Var2.getClass();
                kn4Var2.k(null, hy3Var3);
                if (kc0Var != null) {
                    P(kc0Var);
                }
                if (C() != null) {
                    cc0.a("expected to go to inactive state due to composition error");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean O() {
        boolean E;
        synchronized (this.c) {
            if (this.h.g()) {
                return E();
            }
            List H = H();
            w64 w64Var = new w64(this.h);
            this.h = new r83();
            try {
                int size = H.size();
                for (int i = 0; i < size; i++) {
                    ((kc0) H.get(i)).z(w64Var);
                    if (((iy3) this.u.getValue()).compareTo(iy3.p) <= 0) {
                        break;
                    }
                }
                synchronized (this.c) {
                    if (C() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    E = E();
                }
                return E;
            } catch (Throwable th) {
                synchronized (this.c) {
                    r83 r83Var = this.h;
                    int i2 = r83Var.d;
                    Iterator<E> it = w64Var.iterator();
                    while (it.hasNext()) {
                        r83Var.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void P(kc0 kc0Var) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        if (!arrayList.contains(kc0Var)) {
            arrayList.add(kc0Var);
        }
        if (this.f.remove(kc0Var)) {
            this.g = null;
        }
    }

    @Override // defpackage.fc0
    public final void a(kc0 kc0Var, pg1 pg1Var) {
        iy3 iy3Var;
        boolean contains;
        v83 C;
        boolean z2 = kc0Var.J.F;
        synchronized (this.c) {
            iy3 iy3Var2 = (iy3) this.u.getValue();
            iy3Var = iy3.p;
            contains = iy3Var2.compareTo(iy3Var) > 0 ? true ^ H().contains(kc0Var) : true;
        }
        try {
            e6 e6Var = new e6(kc0Var, (byte) 19);
            v4 v4Var = new v4(kc0Var, null, (byte) 12);
            xi4 h = ej4.h();
            v83 v83Var = h instanceof v83 ? (v83) h : null;
            if (v83Var == null || (C = v83Var.C(e6Var, v4Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                xi4 j = C.j();
                try {
                    kc0Var.m(pg1Var);
                    synchronized (this.c) {
                        if (((iy3) this.u.getValue()).compareTo(iy3Var) > 0 && !H().contains(kc0Var)) {
                            this.f.add(kc0Var);
                            this.g = null;
                        }
                    }
                    if (!z2) {
                        ej4.h().m();
                    }
                    try {
                        J(kc0Var);
                        try {
                            kc0Var.g();
                            kc0Var.i();
                            if (z2) {
                                return;
                            }
                            ej4.h().m();
                        } catch (Throwable th) {
                            N(th, null);
                        }
                    } catch (Throwable th2) {
                        N(th2, kc0Var);
                    }
                } finally {
                    xi4.q(j);
                }
            } finally {
                z(C);
            }
        } catch (Throwable th3) {
            if (contains) {
                synchronized (this.c) {
                }
            }
            N(th3, kc0Var);
        }
    }

    @Override // defpackage.fc0
    public final r83 b(kc0 kc0Var, ch4 ch4Var, pg1 pg1Var) {
        sk skVar = this.v;
        try {
            ch4 ch4Var2 = kc0Var.D;
            kc0Var.D = ch4Var;
            try {
                a(kc0Var, pg1Var);
                r83 r83Var = (r83) skVar.h();
                if (r83Var == null) {
                    r83Var = v64.a;
                    r83Var.getClass();
                }
                return r83Var;
            } finally {
                kc0Var.D = ch4Var2;
            }
        } finally {
            skVar.z(null);
        }
    }

    @Override // defpackage.fc0
    public final void c(k63 k63Var) {
        w30 C;
        synchronized (this.c) {
            try {
                g73.a(this.l, k63Var.c(), k63Var);
                if (k63Var.e() != null) {
                    B(this, k63Var, k63Var);
                }
                C = C();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (C != null) {
            ((x30) C).h(t45.a);
        }
    }

    @Override // defpackage.fc0
    public final rh0 k() {
        return this.x;
    }

    @Override // defpackage.fc0
    public final void m(k63 k63Var) {
        w30 C;
        synchronized (this.c) {
            this.k.add(k63Var);
            C = C();
        }
        if (C != null) {
            ((x30) C).h(t45.a);
        }
    }

    @Override // defpackage.fc0
    public final void n(kc0 kc0Var) {
        w30 w30Var;
        synchronized (this.c) {
            if (this.i.h(kc0Var)) {
                w30Var = null;
            } else {
                this.i.b(kc0Var);
                w30Var = C();
            }
        }
        if (w30Var != null) {
            ((x30) w30Var).h(t45.a);
        }
    }

    @Override // defpackage.fc0
    public final void o(k63 k63Var, j63 j63Var, xo xoVar) {
        h83 h83Var;
        synchronized (this.c) {
            this.n.m(k63Var, j63Var);
            Object g = this.o.g(k63Var);
            if (g == null) {
                h83Var = hc3.b;
                h83Var.getClass();
            } else if (g instanceof h83) {
                h83Var = (h83) g;
            } else {
                Object[] objArr = hc3.a;
                h83 h83Var2 = new h83(1);
                h83Var2.a(g);
                h83Var = h83Var2;
            }
            if (h83Var.j()) {
                q83 e = j63Var.a().e(xoVar, h83Var);
                Object[] objArr2 = e.b;
                Object[] objArr3 = e.c;
                long[] jArr = e.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    Object obj = objArr2[i4];
                                    this.n.m((k63) obj, (j63) objArr3[i4]);
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.fc0
    public final j63 p(k63 k63Var) {
        j63 j63Var;
        synchronized (this.c) {
            j63Var = (j63) this.n.k(k63Var);
        }
        return j63Var;
    }

    @Override // defpackage.fc0
    public final r83 q(kc0 kc0Var, ch4 ch4Var, r83 r83Var) {
        sk skVar = this.v;
        try {
            O();
            kc0Var.z(new w64(r83Var));
            ch4 ch4Var2 = kc0Var.D;
            kc0Var.D = ch4Var;
            try {
                kc0 M = M(kc0Var, null);
                if (M != null) {
                    J(kc0Var);
                    M.g();
                    M.i();
                }
                r83 r83Var2 = (r83) skVar.h();
                if (r83Var2 == null) {
                    r83Var2 = v64.a;
                    r83Var2.getClass();
                }
                return r83Var2;
            } finally {
                kc0Var.D = ch4Var2;
            }
        } finally {
            skVar.z(null);
        }
    }

    @Override // defpackage.fc0
    public final void t(ey3 ey3Var) {
        sk skVar = this.v;
        r83 r83Var = (r83) skVar.h();
        if (r83Var == null) {
            r83 r83Var2 = v64.a;
            r83Var = new r83();
            skVar.z(r83Var);
        }
        r83Var.a(ey3Var);
    }

    @Override // defpackage.fc0
    public final void u(kc0 kc0Var) {
        synchronized (this.c) {
            try {
                r83 r83Var = this.q;
                if (r83Var == null) {
                    r83 r83Var2 = v64.a;
                    r83Var = new r83();
                    this.q = r83Var;
                }
                r83Var.a(kc0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fc0
    public final y30 v(e9 e9Var) {
        sk skVar = this.b;
        return ((k5) skVar.p).a(new oa3(e9Var), (ic) skVar.q);
    }

    @Override // defpackage.fc0
    public final void y(kc0 kc0Var) {
        synchronized (this.c) {
            if (this.f.remove(kc0Var)) {
                this.g = null;
            }
            this.i.j(kc0Var);
            this.j.remove(kc0Var);
        }
    }
}
