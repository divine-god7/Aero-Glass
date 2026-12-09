package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class k7 implements eq0, View.OnAttachStateChangeListener {
    public final z A;
    public final n6 o;
    public final i6 p;
    public td0 q;
    public final ArrayList r = new ArrayList();
    public g7 s = g7.o;
    public boolean t = true;
    public final i10 u = e44.g(1, 6, null);
    public s73 v;
    public long w;
    public final s73 x;
    public za4 y;
    public boolean z;

    public k7(n6 n6Var, i6 i6Var) {
        this.o = n6Var;
        this.p = i6Var;
        new Handler(Looper.getMainLooper());
        s73 s73Var = s82.a;
        s73Var.getClass();
        this.v = s73Var;
        this.x = new s73();
        this.y = new za4(n6Var.getSemanticsOwner().a(), s73Var);
        this.A = new z(this, (byte) 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (defpackage.w70.y(100, r0) == r4) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0083 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.pe0 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.j7
            if (r0 == 0) goto L13
            r0 = r9
            j7 r0 = (defpackage.j7) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            j7 r0 = new j7
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.s
            int r1 = r0.u
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2d
            d10 r1 = r0.r
            defpackage.u42.R(r9)
        L2b:
            r9 = r1
            goto L44
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            r8 = 0
            return r8
        L34:
            d10 r1 = r0.r
            defpackage.u42.R(r9)
            goto L52
        L3a:
            defpackage.u42.R(r9)
            d10 r9 = new d10
            i10 r1 = r8.u
            r9.<init>(r1)
        L44:
            r0.r = r9
            r0.u = r3
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r4) goto L4f
            goto L85
        L4f:
            r7 = r1
            r1 = r9
            r9 = r7
        L52:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L86
            r1.c()
            boolean r9 = r8.d()
            if (r9 == 0) goto L66
            r8.g()
        L66:
            n6 r9 = r8.o
            android.os.Handler r9 = r9.getHandler()
            boolean r5 = r8.z
            if (r5 != 0) goto L79
            if (r9 == 0) goto L79
            r8.z = r3
            z r5 = r8.A
            r9.post(r5)
        L79:
            r0.r = r1
            r0.u = r2
            r5 = 100
            java.lang.Object r9 = defpackage.w70.y(r5, r0)
            if (r9 != r4) goto L2b
        L85:
            return r4
        L86:
            t45 r8 = defpackage.t45.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k7.a(pe0):java.lang.Object");
    }

    public final void b(r82 r82Var) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long[] jArr3;
        za4 za4Var;
        int i3;
        long[] jArr4;
        za4 za4Var2;
        String str;
        long j3;
        String str2;
        int i4;
        r82 r82Var2 = r82Var;
        int[] iArr3 = r82Var2.b;
        long[] jArr5 = r82Var2.a;
        int length = jArr5.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j4 = jArr5[i5];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8;
                int i7 = 8 - ((~(i5 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((j4 & 255) < 128) {
                        int i9 = iArr3[(i5 << 3) + i8];
                        c = c2;
                        za4 za4Var3 = (za4) this.x.b(i9);
                        ab4 ab4Var = (ab4) r82Var2.b(i9);
                        ya4 ya4Var = ab4Var != null ? ab4Var.a : null;
                        if (ya4Var == null) {
                            throw ru3.d("no value for specified key");
                        }
                        j2 = j5;
                        int i10 = ya4Var.f;
                        q83 q83Var = ya4Var.d.o;
                        String str3 = "Invalid content capture ID";
                        if (za4Var3 == null) {
                            Object[] objArr = q83Var.b;
                            long[] jArr6 = q83Var.a;
                            int i11 = i6;
                            int length2 = jArr6.length - 2;
                            iArr2 = iArr3;
                            jArr2 = jArr5;
                            if (length2 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j6 = jArr6[i12];
                                    j = j4;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            if ((j6 & 255) < 128) {
                                                j3 = j6;
                                                gb4 gb4Var = (gb4) objArr[(i12 << 3) + i14];
                                                gb4 gb4Var2 = db4.A;
                                                if (x92.j(gb4Var, gb4Var2)) {
                                                    Object g = q83Var.g(gb4Var2);
                                                    if (g == null) {
                                                        g = null;
                                                    }
                                                    List list = (List) g;
                                                    String valueOf = String.valueOf(list != null ? (rg) v70.w0(list) : null);
                                                    td0 td0Var = this.q;
                                                    if (td0Var != null) {
                                                        str2 = str3;
                                                        i4 = i8;
                                                        q72 q72Var = (q72) td0Var;
                                                        AutofillId w = q72Var.w(i10);
                                                        if (w == null) {
                                                            throw ru3.d(str2);
                                                        }
                                                        q72Var.A(w, valueOf);
                                                        j6 = j3 >> i11;
                                                        i14++;
                                                        i8 = i4;
                                                        str3 = str2;
                                                    }
                                                }
                                            } else {
                                                j3 = j6;
                                            }
                                            str2 = str3;
                                            i4 = i8;
                                            j6 = j3 >> i11;
                                            i14++;
                                            i8 = i4;
                                            str3 = str2;
                                        }
                                        str = str3;
                                        i = i8;
                                        if (i13 != i11) {
                                            break;
                                        }
                                    } else {
                                        str = str3;
                                        i = i8;
                                    }
                                    if (i12 == length2) {
                                        break;
                                    }
                                    i12++;
                                    j4 = j;
                                    i8 = i;
                                    str3 = str;
                                    i11 = 8;
                                }
                            } else {
                                j = j4;
                                i = i8;
                            }
                        } else {
                            iArr2 = iArr3;
                            jArr2 = jArr5;
                            j = j4;
                            i = i8;
                            Object[] objArr2 = q83Var.b;
                            long[] jArr7 = q83Var.a;
                            int length3 = jArr7.length - 2;
                            if (length3 >= 0) {
                                int i15 = 0;
                                while (true) {
                                    long j7 = jArr7[i15];
                                    Object[] objArr3 = objArr2;
                                    long[] jArr8 = jArr7;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                                        int i17 = 0;
                                        while (i17 < i16) {
                                            if ((j7 & 255) < 128) {
                                                gb4 gb4Var3 = (gb4) objArr3[(i15 << 3) + i17];
                                                i3 = i17;
                                                gb4 gb4Var4 = db4.A;
                                                if (x92.j(gb4Var3, gb4Var4)) {
                                                    Object g2 = za4Var3.a.o.g(gb4Var4);
                                                    if (g2 == null) {
                                                        g2 = null;
                                                    }
                                                    List list2 = (List) g2;
                                                    rg rgVar = list2 != null ? (rg) v70.w0(list2) : null;
                                                    Object g3 = q83Var.g(gb4Var4);
                                                    if (g3 == null) {
                                                        g3 = null;
                                                    }
                                                    List list3 = (List) g3;
                                                    rg rgVar2 = list3 != null ? (rg) v70.w0(list3) : null;
                                                    if (!x92.j(rgVar, rgVar2)) {
                                                        String valueOf2 = String.valueOf(rgVar2);
                                                        td0 td0Var2 = this.q;
                                                        if (td0Var2 != null) {
                                                            jArr4 = jArr8;
                                                            za4Var2 = za4Var3;
                                                            q72 q72Var2 = (q72) td0Var2;
                                                            AutofillId w2 = q72Var2.w(i10);
                                                            if (w2 == null) {
                                                                throw ru3.d("Invalid content capture ID");
                                                            }
                                                            q72Var2.A(w2, valueOf2);
                                                            j7 >>= 8;
                                                            i17 = i3 + 1;
                                                            za4Var3 = za4Var2;
                                                            jArr8 = jArr4;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i3 = i17;
                                            }
                                            jArr4 = jArr8;
                                            za4Var2 = za4Var3;
                                            j7 >>= 8;
                                            i17 = i3 + 1;
                                            za4Var3 = za4Var2;
                                            jArr8 = jArr4;
                                        }
                                        jArr3 = jArr8;
                                        za4Var = za4Var3;
                                        if (i16 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr8;
                                        za4Var = za4Var3;
                                    }
                                    if (i15 == length3) {
                                        break;
                                    }
                                    i15++;
                                    objArr2 = objArr3;
                                    za4Var3 = za4Var;
                                    jArr7 = jArr3;
                                }
                            }
                        }
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr5;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i8;
                        i2 = i6;
                    }
                    j4 = j >> i2;
                    i8 = i + 1;
                    r82Var2 = r82Var;
                    i6 = i2;
                    c2 = c;
                    j5 = j2;
                    iArr3 = iArr2;
                    jArr5 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr5;
                if (i7 != i6) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr5;
            }
            if (i5 == length) {
                return;
            }
            i5++;
            r82Var2 = r82Var;
            iArr3 = iArr;
            jArr5 = jArr;
        }
    }

    public final r82 c() {
        if (this.t) {
            this.t = false;
            this.v = kp0.B(this.o.getSemanticsOwner(), new w5((byte) 1));
            this.w = System.currentTimeMillis();
        }
        return this.v;
    }

    public final boolean d() {
        return this.q != null;
    }

    @Override // defpackage.eq0
    public final void e(br2 br2Var) {
        j(this.o.getSemanticsOwner().a());
        g();
        this.q = null;
    }

    @Override // defpackage.eq0
    public final void f(br2 br2Var) {
        this.q = (td0) this.p.a();
        i(-1, this.o.getSemanticsOwner().a());
        g();
    }

    public final void g() {
        td0 td0Var = this.q;
        if (td0Var == null) {
            return;
        }
        ArrayList arrayList = this.r;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rd0 rd0Var = (rd0) arrayList.get(i);
            int ordinal = rd0Var.c().ordinal();
            if (ordinal == 0) {
                qs1 b = rd0Var.b();
                if (b != null) {
                    ((q72) td0Var).y(b.v());
                }
            } else {
                if (ordinal != 1) {
                    kp.r();
                    return;
                }
                q72 q72Var = (q72) td0Var;
                AutofillId w = q72Var.w(rd0Var.a());
                if (w != null) {
                    q72Var.z(w);
                }
            }
        }
        ((q72) td0Var).g();
        arrayList.clear();
    }

    public final void h(ya4 ya4Var, za4 za4Var) {
        List i;
        int i2;
        List i3;
        kk3 kk3Var = new kk3((Object) za4Var, (Object) this, (byte) 3);
        ya4Var.getClass();
        i = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
        int size = i.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = i.get(i5);
            if (c().a(((ya4) obj).f)) {
                kk3Var.f(Integer.valueOf(i4), obj);
                i4++;
            }
        }
        i3 = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
        int size2 = i3.size();
        for (i2 = 0; i2 < size2; i2++) {
            ya4 ya4Var2 = (ya4) i3.get(i2);
            r82 c = c();
            int i6 = ya4Var2.f;
            if (c.a(i6)) {
                s73 s73Var = this.x;
                if (s73Var.a(i6)) {
                    Object b = s73Var.b(i6);
                    if (b == null) {
                        throw ru3.d("node not present in pruned tree before this change");
                    }
                    h(ya4Var2, (za4) b);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008b, code lost:
    
        if (r1 == null) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(int r11, defpackage.ya4 r12) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k7.i(int, ya4):void");
    }

    public final void j(ya4 ya4Var) {
        List i;
        if (d()) {
            this.r.add(new rd0(ya4Var.f, this.w, sd0.p, null));
            i = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
            int size = i.size();
            for (int i2 = 0; i2 < size; i2++) {
                j((ya4) i.get(i2));
            }
        }
    }

    public final void m() {
        s73 s73Var = this.x;
        s73Var.c();
        r82 c = c();
        int[] iArr = c.b;
        Object[] objArr = c.c;
        long[] jArr = c.a;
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
                            s73Var.i(iArr[i4], new za4(((ab4) objArr[i4]).a, c()));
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
        this.y = new za4(this.o.getSemanticsOwner().a(), c());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.o.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.A);
        this.q = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
