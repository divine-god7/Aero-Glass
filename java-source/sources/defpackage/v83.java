package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class v83 extends xi4 {
    public static final int[] n = new int[0];
    public final bg1 e;
    public final bg1 f;
    public int g;
    public r83 h;
    public ArrayList i;
    public cj4 j;
    public int[] k;
    public int l;
    public boolean m;

    public v83(long j, cj4 cj4Var, bg1 bg1Var, bg1 bg1Var2) {
        super(j, cj4Var);
        this.e = bg1Var;
        this.f = bg1Var2;
        this.j = cj4.s;
        this.k = n;
        this.l = 1;
    }

    public final void A(long j) {
        synchronized (ej4.c) {
            this.j = this.j.h(j);
        }
    }

    public void B(r83 r83Var) {
        this.h = r83Var;
    }

    public v83 C(bg1 bg1Var, bg1 bg1Var2) {
        y93 y93Var;
        if (this.c) {
            cu3.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            cu3.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = ej4.c;
        synchronized (obj) {
            long j = ej4.e;
            ej4.e = j + 1;
            ej4.d = ej4.d.h(j);
            cj4 d = d();
            r(d.h(j));
            y93Var = new y93(j, ej4.a(d, g() + 1, j), ej4.i(bg1Var, e(), true), ej4.j(bg1Var2, i()), this);
        }
        if (this.m || this.c) {
            return y93Var;
        }
        long g = g();
        synchronized (obj) {
            long j2 = ej4.e;
            ej4.e = j2 + 1;
            s(j2);
            ej4.d = ej4.d.h(g());
        }
        r(ej4.a(d(), g + 1, g()));
        return y93Var;
    }

    @Override // defpackage.xi4
    public final void b() {
        ej4.d = ej4.d.d(g()).b(this.j);
    }

    @Override // defpackage.xi4
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (ej4.c) {
            o();
        }
        l();
    }

    @Override // defpackage.xi4
    public int h() {
        return this.g;
    }

    @Override // defpackage.xi4
    public bg1 i() {
        return this.f;
    }

    @Override // defpackage.xi4
    public void k() {
        this.l++;
    }

    @Override // defpackage.xi4
    public void l() {
        if (this.l <= 0) {
            cu3.a("no pending nested snapshots");
        }
        int i = this.l - 1;
        this.l = i;
        if (i != 0 || this.m) {
            return;
        }
        r83 x = x();
        if (x != null) {
            if (this.m) {
                cu3.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long g = g();
            Object[] objArr = x.b;
            long[] jArr = x.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (sn4 b = ((qn4) objArr[(i2 << 3) + i4]).b(); b != null; b = b.b) {
                                    long j2 = b.a;
                                    if (j2 == g || v70.p0(this.j, Long.valueOf(j2))) {
                                        n64 n64Var = ej4.a;
                                        b.a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        }
                    }
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.xi4
    public void m() {
        if (this.m || this.c) {
            return;
        }
        v();
    }

    @Override // defpackage.xi4
    public void n(qn4 qn4Var) {
        r83 x = x();
        if (x == null) {
            r83 r83Var = v64.a;
            x = new r83();
            B(x);
        }
        x.a(qn4Var);
    }

    @Override // defpackage.xi4
    public final void p() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            ej4.t(this.k[i]);
        }
        o();
    }

    @Override // defpackage.xi4
    public void t(int i) {
        this.g = i;
    }

    @Override // defpackage.xi4
    public xi4 u(bg1 bg1Var) {
        z93 z93Var;
        if (this.c) {
            cu3.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            cu3.b("Unsupported operation on a disposed or applied snapshot");
        }
        long g = g();
        A(g());
        Object obj = ej4.c;
        synchronized (obj) {
            long j = ej4.e;
            ej4.e = j + 1;
            ej4.d = ej4.d.h(j);
            z93Var = new z93(j, ej4.a(d(), g + 1, j), ej4.i(bg1Var, e(), true), this);
        }
        if (this.m || this.c) {
            return z93Var;
        }
        long g2 = g();
        synchronized (obj) {
            long j2 = ej4.e;
            ej4.e = j2 + 1;
            s(j2);
            ej4.d = ej4.d.h(g());
        }
        r(ej4.a(d(), g2 + 1, g()));
        return z93Var;
    }

    public final void v() {
        A(g());
        if (this.m || this.c) {
            return;
        }
        long g = g();
        synchronized (ej4.c) {
            long j = ej4.e;
            ej4.e = j + 1;
            s(j);
            ej4.d = ej4.d.h(g());
        }
        r(ej4.a(d(), g + 1, g()));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1 A[LOOP:1: B:31:0x00af->B:32:0x00b1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117 A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:37:0x00c0, B:39:0x00d0, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x00f8, B:50:0x0106, B:56:0x0117, B:59:0x0121, B:61:0x012b, B:63:0x0135, B:65:0x013b, B:67:0x0145, B:73:0x014d, B:75:0x0150, B:77:0x0154, B:79:0x015b, B:81:0x0167, B:87:0x010e), top: B:36:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0154 A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:37:0x00c0, B:39:0x00d0, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x00f8, B:50:0x0106, B:56:0x0117, B:59:0x0121, B:61:0x012b, B:63:0x0135, B:65:0x013b, B:67:0x0145, B:73:0x014d, B:75:0x0150, B:77:0x0154, B:79:0x015b, B:81:0x0167, B:87:0x010e), top: B:36:0x00c0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.b33 w() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v83.w():b33");
    }

    public r83 x() {
        return this.h;
    }

    @Override // defpackage.xi4
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public bg1 e() {
        return this.e;
    }

    public final b33 z(long j, r83 r83Var, HashMap hashMap, cj4 cj4Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        cj4 cj4Var2;
        Object[] objArr;
        long[] jArr;
        cj4 cj4Var3;
        Object[] objArr2;
        long[] jArr2;
        int i;
        long j2;
        ArrayList arrayList4;
        sn4 d;
        cj4 f = d().h(g()).f(this.j);
        Object[] objArr3 = r83Var.b;
        long[] jArr3 = r83Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            arrayList3 = null;
            arrayList2 = null;
            while (true) {
                long j3 = jArr3[i2];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            qn4 qn4Var = (qn4) objArr3[(i2 << 3) + i4];
                            jArr2 = jArr3;
                            sn4 b = qn4Var.b();
                            i = i4;
                            ArrayList arrayList5 = arrayList3;
                            sn4 r = ej4.r(b, j, cj4Var);
                            if (r == null) {
                                arrayList4 = arrayList2;
                                j2 = j3;
                            } else {
                                arrayList4 = arrayList2;
                                j2 = j3;
                                sn4 r2 = ej4.r(b, g(), f);
                                if (r2 != null && r2.a != 1 && !r.equals(r2)) {
                                    cj4Var3 = f;
                                    sn4 r3 = ej4.r(b, g(), d());
                                    if (r3 == null) {
                                        ej4.q();
                                        throw null;
                                    }
                                    if (hashMap == null || (d = (sn4) hashMap.get(r)) == null) {
                                        d = qn4Var.d(r2, r, r3);
                                    }
                                    if (d == null) {
                                        return new yi4(this);
                                    }
                                    if (!d.equals(r3)) {
                                        if (d.equals(r)) {
                                            ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList6.add(new dm3(qn4Var, r.b(g())));
                                            arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayList2.add(qn4Var);
                                            arrayList3 = arrayList6;
                                        } else {
                                            arrayList3 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList3.add(!d.equals(r2) ? new dm3(qn4Var, d) : new dm3(qn4Var, r2.b(g())));
                                            arrayList2 = arrayList4;
                                        }
                                    }
                                    arrayList3 = arrayList5;
                                    arrayList2 = arrayList4;
                                }
                            }
                            cj4Var3 = f;
                            arrayList3 = arrayList5;
                            arrayList2 = arrayList4;
                        } else {
                            cj4Var3 = f;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i = i4;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i4 = i + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        f = cj4Var3;
                    }
                    cj4Var2 = f;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i3 != 8) {
                        break;
                    }
                } else {
                    cj4Var2 = f;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i2 == length) {
                    arrayList = arrayList3;
                    break;
                }
                i2++;
                jArr3 = jArr;
                objArr3 = objArr;
                f = cj4Var2;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        arrayList3 = arrayList;
        if (arrayList3 != null) {
            v();
            int size = arrayList3.size();
            for (int i5 = 0; i5 < size; i5++) {
                dm3 dm3Var = (dm3) arrayList3.get(i5);
                qn4 qn4Var2 = (qn4) dm3Var.o;
                sn4 sn4Var = (sn4) dm3Var.p;
                sn4Var.a = j;
                synchronized (ej4.c) {
                    sn4Var.b = qn4Var2.b();
                    qn4Var2.e(sn4Var);
                }
            }
        }
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                r83Var.l((qn4) arrayList2.get(i6));
            }
            ArrayList arrayList7 = this.i;
            if (arrayList7 != null) {
                arrayList2 = v70.F0(arrayList7, arrayList2);
            }
            this.i = arrayList2;
        }
        return zi4.g;
    }
}
