package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fi4 {
    public final ci4 a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public s73 f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final c92 p;
    public final c92 q;
    public final c92 r;
    public s73 s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public r73 x;

    public fi4(ci4 ci4Var) {
        this.a = ci4Var;
        int[] iArr = ci4Var.o;
        this.b = iArr;
        Object[] objArr = ci4Var.q;
        this.c = objArr;
        this.d = ci4Var.w;
        this.e = ci4Var.x;
        this.f = ci4Var.y;
        int i = ci4Var.p;
        this.g = i;
        this.h = (iArr.length / 5) - i;
        int i2 = ci4Var.r;
        this.k = i2;
        this.l = objArr.length - i2;
        this.m = i;
        this.p = new c92();
        this.q = new c92();
        this.r = new c92();
        this.u = i;
        this.v = -1;
    }

    public static int h(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void y(fi4 fi4Var) {
        int i = fi4Var.v;
        int q = fi4Var.q(i);
        int[] iArr = fi4Var.b;
        int i2 = (q * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) != 0) {
            return;
        }
        int i4 = (i3 & (-134217729)) | 134217728;
        iArr[i2] = i4;
        if ((67108864 & i4) != 0) {
            return;
        }
        fi4Var.V(fi4Var.F(iArr, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        r2 = r8.b;
        r3 = r9 * 5;
        r4 = r0 * 5;
        r5 = r1 * 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        if (r9 >= r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        defpackage.aq.n0(r2, r2, r4 + r3, r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        defpackage.aq.n0(r2, r2, r5, r5 + r4, r3 + r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(int r9) {
        /*
            r8 = this;
            int r0 = r8.h
            int r1 = r8.g
            if (r1 == r9) goto Lab
            java.util.ArrayList r2 = r8.d
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L59
            int r2 = r8.h
            int r3 = r8.n()
            int r3 = r3 - r2
            java.util.ArrayList r2 = r8.d
            if (r1 >= r9) goto L39
            int r2 = defpackage.ei4.b(r2, r1, r3)
        L1d:
            java.util.ArrayList r4 = r8.d
            int r4 = r4.size()
            if (r2 >= r4) goto L59
            java.util.ArrayList r4 = r8.d
            java.lang.Object r4 = r4.get(r2)
            dh1 r4 = (defpackage.dh1) r4
            int r5 = r4.a
            if (r5 >= 0) goto L59
            int r5 = r5 + r3
            if (r5 >= r9) goto L59
            r4.a = r5
            int r2 = r2 + 1
            goto L1d
        L39:
            int r2 = defpackage.ei4.b(r2, r9, r3)
        L3d:
            java.util.ArrayList r4 = r8.d
            int r4 = r4.size()
            if (r2 >= r4) goto L59
            java.util.ArrayList r4 = r8.d
            java.lang.Object r4 = r4.get(r2)
            dh1 r4 = (defpackage.dh1) r4
            int r5 = r4.a
            if (r5 < 0) goto L59
            int r5 = r3 - r5
            int r5 = -r5
            r4.a = r5
            int r2 = r2 + 1
            goto L3d
        L59:
            if (r0 <= 0) goto L70
            int[] r2 = r8.b
            int r3 = r9 * 5
            int r4 = r0 * 5
            int r5 = r1 * 5
            if (r9 >= r1) goto L6a
            int r4 = r4 + r3
            defpackage.aq.n0(r2, r2, r4, r3, r5)
            goto L70
        L6a:
            int r6 = r5 + r4
            int r3 = r3 + r4
            defpackage.aq.n0(r2, r2, r5, r6, r3)
        L70:
            if (r9 >= r1) goto L74
            int r1 = r9 + r0
        L74:
            int r2 = r8.n()
            if (r1 >= r2) goto L7b
            goto L80
        L7b:
            java.lang.String r3 = "Check failed"
            defpackage.cc0.a(r3)
        L80:
            if (r1 >= r2) goto Lab
            int[] r3 = r8.b
            int r4 = r1 * 5
            int r4 = r4 + 2
            r3 = r3[r4]
            r5 = -2
            if (r3 <= r5) goto L8f
            r6 = r3
            goto L95
        L8f:
            int r6 = r8.o()
            int r6 = r6 + r3
            int r6 = r6 - r5
        L95:
            if (r6 >= r9) goto L98
            goto L9f
        L98:
            int r7 = r8.o()
            int r7 = r7 - r6
            int r7 = r7 - r5
            int r6 = -r7
        L9f:
            if (r6 == r3) goto La5
            int[] r3 = r8.b
            r3[r4] = r6
        La5:
            int r1 = r1 + 1
            if (r1 != r9) goto L80
            int r1 = r1 + r0
            goto L80
        Lab:
            r8.g = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi4.A(int):void");
    }

    public final void B(int i, int i2) {
        int i3 = this.l;
        int i4 = this.k;
        int i5 = this.m;
        if (i4 != i) {
            Object[] objArr = this.c;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int min = Math.min(i2 + 1, o());
        if (i5 != min) {
            int length = this.c.length - i3;
            if (min < i5) {
                int q = q(min);
                int q2 = q(i5);
                int i7 = this.g;
                while (q < q2) {
                    int i8 = (q * 5) + 4;
                    int i9 = this.b[i8];
                    if (i9 < 0) {
                        cc0.a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.b[i8] = -((length - i9) + 1);
                    q++;
                    if (q == i7) {
                        q += this.h;
                    }
                }
            } else {
                int q3 = q(i5);
                int q4 = q(min);
                while (q3 < q4) {
                    int i10 = (q3 * 5) + 4;
                    int i11 = this.b[i10];
                    if (i11 >= 0) {
                        cc0.a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.b[i10] = i11 + length + 1;
                    q3++;
                    if (q3 == this.g) {
                        q3 += this.h;
                    }
                }
            }
            this.m = min;
        }
        this.k = i;
    }

    public final List C(dh1 dh1Var, fi4 fi4Var) {
        if (fi4Var.n <= 0) {
            cc0.a("Check failed");
        }
        if (this.n != 0) {
            cc0.a("Check failed");
        }
        if (!dh1Var.a()) {
            cc0.a("Check failed");
        }
        int c = c(dh1Var) + 1;
        int i = this.t;
        if (i > c || c >= this.u) {
            cc0.a("Check failed");
        }
        int F = F(this.b, c);
        int t = t(c);
        int E = x(c) ? 1 : E(c);
        List P = kp0.P(this, c, fi4Var, false, false, true);
        V(F);
        boolean z = E > 0;
        while (F >= i) {
            int q = q(F);
            int[] iArr = this.b;
            int i2 = q * 5;
            int i3 = i2 + 3;
            iArr[i3] = iArr[i3] - t;
            if (z) {
                int i4 = iArr[i2 + 1];
                if ((1073741824 & i4) != 0) {
                    z = false;
                } else {
                    ei4.f(iArr, q, (i4 & 67108863) - E);
                }
            }
            F = F(this.b, F);
        }
        if (z) {
            if (this.o < E) {
                cc0.a("Check failed");
            }
            this.o -= E;
        }
        return P;
    }

    public final Object D(int i) {
        int q = q(i);
        int[] iArr = this.b;
        if ((iArr[(q * 5) + 1] & 1073741824) != 0) {
            return this.c[g(f(iArr, q))];
        }
        return null;
    }

    public final int E(int i) {
        return this.b[(q(i) * 5) + 1] & 67108863;
    }

    public final int F(int[] iArr, int i) {
        int i2 = iArr[(q(i) * 5) + 2];
        return i2 > -2 ? i2 : (o() + i2) - (-2);
    }

    public final Object G(Object obj) {
        if (this.n > 0) {
            w(1, this.v);
        }
        Object[] objArr = this.c;
        int i = this.i;
        this.i = i + 1;
        Object obj2 = objArr[g(i)];
        if (this.i > this.j) {
            cc0.a("Writing to an invalid slot");
        }
        this.c[g(this.i - 1)] = obj;
        return obj2;
    }

    public final void H() {
        int i;
        r73 r73Var = this.x;
        if (r73Var != null) {
            while (r73Var.b != 0) {
                int P = u42.P(r73Var);
                int q = q(P);
                int i2 = P + 1;
                int t = t(P) + P;
                while (true) {
                    if (i2 >= t) {
                        i = 0;
                        break;
                    } else {
                        if ((this.b[(q(i2) * 5) + 1] & 201326592) != 0) {
                            i = 1;
                            break;
                        }
                        i2 += t(i2);
                    }
                }
                int[] iArr = this.b;
                int i3 = (q * 5) + 1;
                int i4 = iArr[i3];
                if (((67108864 & i4) != 0 ? 1 : 0) != i) {
                    iArr[i3] = (i << 26) | ((-67108865) & i4);
                    int F = F(iArr, P);
                    if (F >= 0) {
                        u42.e(r73Var, F);
                    }
                }
            }
        }
    }

    public final boolean I() {
        if (this.n != 0) {
            cc0.a("Cannot remove group while inserting");
        }
        int i = this.t;
        int i2 = this.i;
        int f = f(this.b, q(i));
        int M = M();
        P(this.v);
        r73 r73Var = this.x;
        if (r73Var != null) {
            while (true) {
                int i3 = r73Var.b;
                if (i3 == 0) {
                    break;
                }
                if (i3 == 0) {
                    u26.f("IntList is empty.");
                    throw null;
                }
                if (r73Var.a[0] < i) {
                    break;
                }
                u42.P(r73Var);
            }
        }
        boolean J = J(i, this.t - i);
        K(f, this.i - f, i - 1);
        this.t = i;
        this.i = i2;
        this.o -= M;
        return J;
    }

    public final boolean J(int i, int i2) {
        if (i2 > 0) {
            ArrayList arrayList = this.d;
            A(i);
            if (!arrayList.isEmpty()) {
                HashMap hashMap = this.e;
                int i3 = i + i2;
                int b = ei4.b(this.d, i3, n() - this.h);
                if (b >= this.d.size()) {
                    b--;
                }
                int i4 = b + 1;
                int i5 = 0;
                while (b >= 0) {
                    dh1 dh1Var = (dh1) this.d.get(b);
                    int c = c(dh1Var);
                    if (c < i) {
                        break;
                    }
                    if (c < i3) {
                        dh1Var.a = Integer.MIN_VALUE;
                        if (hashMap != null) {
                        }
                        if (i5 == 0) {
                            i5 = b + 1;
                        }
                        i4 = b;
                    }
                    b--;
                }
                r0 = i4 < i5;
                if (r0) {
                    this.d.subList(i4, i5).clear();
                }
            }
            this.g = i;
            this.h += i2;
            int i6 = this.m;
            if (i6 > i) {
                this.m = Math.max(i, i6 - i2);
            }
            int i7 = this.u;
            if (i7 >= this.g) {
                this.u = i7 - i2;
            }
            int i8 = this.v;
            if (i8 >= 0 && (this.b[(q(i8) * 5) + 1] & 67108864) != 0) {
                V(i8);
            }
        }
        return r0;
    }

    public final void K(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.l;
            int i5 = i + i2;
            B(i5, i3);
            this.k = i;
            this.l = i4 + i2;
            Arrays.fill(this.c, i, i5, (Object) null);
            int i6 = this.j;
            if (i6 >= i) {
                this.j = i6 - i2;
            }
        }
    }

    public final Object L(int i, int i2, Object obj) {
        int O = O(this.b, q(i));
        int f = f(this.b, q(i + 1));
        int i3 = O + i2;
        if (i3 < O || i3 >= f) {
            cc0.a("Write to an invalid slot index " + i2 + " for group " + i);
        }
        int g = g(i3);
        Object[] objArr = this.c;
        Object obj2 = objArr[g];
        objArr[g] = obj;
        return obj2;
    }

    public final int M() {
        int q = q(this.t);
        int i = this.t;
        int[] iArr = this.b;
        int i2 = q * 5;
        int i3 = iArr[i2 + 3] + i;
        this.t = i3;
        this.i = f(iArr, q(i3));
        int i4 = this.b[i2 + 1];
        if ((1073741824 & i4) != 0) {
            return 1;
        }
        return i4 & 67108863;
    }

    public final void N() {
        int i = this.u;
        this.t = i;
        this.i = f(this.b, q(i));
    }

    public final int O(int[] iArr, int i) {
        if (i >= n()) {
            return this.c.length - this.l;
        }
        int d = ei4.d(iArr, i);
        return d < 0 ? (this.c.length - this.l) + d + 1 : d;
    }

    public final kh1 P(int i) {
        dh1 S;
        HashMap hashMap = this.e;
        if (hashMap == null || (S = S(i)) == null) {
            return null;
        }
        return (kh1) hashMap.get(S);
    }

    public final void Q() {
        if (this.n != 0) {
            cc0.a("Key must be supplied when inserting");
        }
        g70 g70Var = yb0.a;
        R(0, g70Var, g70Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(int i, Object obj, Object obj2, boolean z) {
        int i2;
        int i3 = this.v;
        Object[] objArr = this.n > 0;
        this.r.e(this.o);
        g70 g70Var = yb0.a;
        if (objArr == true) {
            int i4 = this.t;
            int f = f(this.b, q(i4));
            v(1);
            this.i = f;
            this.j = f;
            int q = q(i4);
            int i5 = obj != g70Var ? 1 : 0;
            int i6 = (z || obj2 == g70Var) ? 0 : 1;
            int h = h(f, this.k, this.l, this.c.length);
            if (h >= 0 && this.m < i4) {
                h = -(((this.c.length - this.l) - h) + 1);
            }
            int[] iArr = this.b;
            int i7 = this.v;
            int i8 = q * 5;
            iArr[i8] = i;
            iArr[i8 + 1] = ((z ? 1 : 0) << 30) | (i5 << 29) | (i6 << 28);
            iArr[i8 + 2] = i7;
            iArr[i8 + 3] = 0;
            iArr[i8 + 4] = h;
            int i9 = (z ? 1 : 0) + i5 + i6;
            if (i9 > 0) {
                w(i9, i4);
                Object[] objArr2 = this.c;
                int i10 = this.i;
                if (z) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                if (i5 != 0) {
                    objArr2[i10] = obj;
                    i10++;
                }
                if (i6 != 0) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                this.i = i10;
            }
            this.o = 0;
            i2 = i4 + 1;
            this.v = i4;
            this.t = i2;
            if (i3 >= 0) {
                P(i3);
            }
        } else {
            this.p.e(i3);
            this.q.e((n() - this.h) - this.u);
            int i11 = this.t;
            int q2 = q(i11);
            if (!x92.j(obj2, g70Var)) {
                if (z) {
                    W(this.t, obj2);
                } else {
                    U(obj2);
                }
            }
            this.i = O(this.b, q2);
            this.j = f(this.b, q(this.t + 1));
            int[] iArr2 = this.b;
            int i12 = q2 * 5;
            this.o = iArr2[i12 + 1] & 67108863;
            this.v = i11;
            this.t = i11 + 1;
            i2 = i11 + iArr2[i12 + 3];
        }
        this.u = i2;
    }

    public final dh1 S(int i) {
        ArrayList arrayList;
        int c;
        if (i < 0 || i >= o() || (c = ei4.c((arrayList = this.d), i, o())) < 0) {
            return null;
        }
        return (dh1) arrayList.get(c);
    }

    public final void T(Object obj) {
        if (this.n <= 0 || this.i == this.k) {
            G(obj);
            return;
        }
        s73 s73Var = this.s;
        if (s73Var == null) {
            s73Var = new s73();
        }
        this.s = s73Var;
        int i = this.v;
        Object b = s73Var.b(i);
        if (b == null) {
            b = new h83();
            s73Var.i(i, b);
        }
        ((h83) b).a(obj);
    }

    public final void U(Object obj) {
        int q = q(this.t);
        int i = (q * 5) + 1;
        if ((this.b[i] & 268435456) == 0) {
            cc0.a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        objArr[g(Integer.bitCount(iArr[i] >> 29) + f(iArr, q))] = obj;
    }

    public final void V(int i) {
        if (i >= 0) {
            r73 r73Var = this.x;
            if (r73Var == null) {
                r73Var = new r73();
                this.x = r73Var;
            }
            u42.e(r73Var, i);
        }
    }

    public final void W(int i, Object obj) {
        int q = q(i);
        int[] iArr = this.b;
        if (q >= iArr.length || (iArr[(q * 5) + 1] & 1073741824) == 0) {
            cc0.a("Updating the node of a group at " + i + " that was not created with as a node group");
        }
        this.c[g(f(this.b, q))] = obj;
    }

    public final void a(int i) {
        if (i < 0) {
            cc0.a("Cannot seek backwards");
        }
        if (this.n > 0) {
            cu3.b("Cannot call seek() while inserting");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.t + i;
        int i3 = this.v;
        if (i2 < i3 || i2 > this.u) {
            cc0.a("Cannot seek outside the current group (" + i3 + "-" + this.u + ")");
        }
        this.t = i2;
        int f = f(this.b, q(i2));
        this.i = f;
        this.j = f;
    }

    public final dh1 b(int i) {
        ArrayList arrayList = this.d;
        int c = ei4.c(arrayList, i, o());
        if (c >= 0) {
            return (dh1) arrayList.get(c);
        }
        if (i > this.g) {
            i = -(o() - i);
        }
        dh1 dh1Var = new dh1(i);
        arrayList.add(-(c + 1), dh1Var);
        return dh1Var;
    }

    public final int c(dh1 dh1Var) {
        int i = dh1Var.a;
        return i < 0 ? o() + i : i;
    }

    public final void d() {
        int i = this.n;
        this.n = i + 1;
        if (i == 0) {
            this.q.e((n() - this.h) - this.u);
        }
    }

    public final void e(boolean z) {
        this.w = true;
        if (z && this.p.a == 0) {
            A(o());
            B(this.c.length - this.l, this.g);
            int i = this.k;
            Arrays.fill(this.c, i, this.l + i, (Object) null);
            H();
        }
        int[] iArr = this.b;
        int i2 = this.g;
        Object[] objArr = this.c;
        int i3 = this.k;
        ArrayList arrayList = this.d;
        HashMap hashMap = this.e;
        s73 s73Var = this.f;
        ci4 ci4Var = this.a;
        if (!ci4Var.u) {
            cu3.a("Unexpected writer close()");
        }
        ci4Var.u = false;
        ci4Var.o = iArr;
        ci4Var.p = i2;
        ci4Var.q = objArr;
        ci4Var.r = i3;
        ci4Var.w = arrayList;
        ci4Var.x = hashMap;
        ci4Var.y = s73Var;
    }

    public final int f(int[] iArr, int i) {
        if (i >= n()) {
            return this.c.length - this.l;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.c.length - this.l) + i2 + 1 : i2;
    }

    public final int g(int i) {
        return (this.l * (i < this.k ? 0 : 1)) + i;
    }

    public final void i() {
        h83 h83Var;
        boolean z = this.n > 0;
        int i = this.t;
        int i2 = this.u;
        int i3 = this.v;
        int q = q(i3);
        int i4 = this.o;
        int i5 = i - i3;
        int i6 = q * 5;
        int i7 = i6 + 1;
        boolean z2 = (this.b[i7] & 1073741824) != 0;
        c92 c92Var = this.r;
        if (z) {
            s73 s73Var = this.s;
            if (s73Var != null && (h83Var = (h83) s73Var.b(i3)) != null) {
                Object[] objArr = h83Var.a;
                int i8 = h83Var.b;
                for (int i9 = 0; i9 < i8; i9++) {
                    G(objArr[i9]);
                }
            }
            int[] iArr = this.b;
            iArr[i6 + 3] = i5;
            ei4.f(iArr, q, i4);
            int d = c92Var.d();
            if (z2) {
                i4 = 1;
            }
            this.o = d + i4;
            int F = F(this.b, i3);
            this.v = F;
            int o = F < 0 ? o() : q(F + 1);
            int f = o >= 0 ? f(this.b, o) : 0;
            this.i = f;
            this.j = f;
            return;
        }
        if (i != i2) {
            cc0.a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.b;
        int i10 = i6 + 3;
        int i11 = iArr2[i10];
        int i12 = iArr2[i7] & 67108863;
        iArr2[i10] = i5;
        ei4.f(iArr2, q, i4);
        int d2 = this.p.d();
        this.u = (n() - this.h) - this.q.d();
        this.v = d2;
        int F2 = F(this.b, i3);
        int d3 = c92Var.d();
        this.o = d3;
        if (F2 == d2) {
            this.o = d3 + (z2 ? 0 : i4 - i12);
            return;
        }
        int i13 = i5 - i11;
        int i14 = z2 ? 0 : i4 - i12;
        if (i13 != 0 || i14 != 0) {
            while (F2 != 0 && F2 != d2 && (i14 != 0 || i13 != 0)) {
                int q2 = q(F2);
                if (i13 != 0) {
                    int[] iArr3 = this.b;
                    int i15 = (q2 * 5) + 3;
                    iArr3[i15] = iArr3[i15] + i13;
                }
                if (i14 != 0) {
                    int[] iArr4 = this.b;
                    ei4.f(iArr4, q2, (iArr4[(q2 * 5) + 1] & 67108863) + i14);
                }
                int[] iArr5 = this.b;
                if ((iArr5[(q2 * 5) + 1] & 1073741824) != 0) {
                    i14 = 0;
                }
                F2 = F(iArr5, F2);
            }
        }
        this.o += i14;
    }

    public final void j() {
        if (this.n <= 0) {
            cu3.b("Unbalanced begin/end insert");
        }
        int i = this.n - 1;
        this.n = i;
        if (i == 0) {
            if (this.r.a != this.p.a) {
                cc0.a("startGroup/endGroup mismatch while inserting");
            }
            this.u = (n() - this.h) - this.q.d();
        }
    }

    public final void k(int i) {
        boolean z = false;
        if (!(this.n <= 0)) {
            cc0.a("Cannot call ensureStarted() while inserting");
        }
        int i2 = this.v;
        if (i2 != i) {
            if (i >= i2 && i < this.u) {
                z = true;
            }
            if (!z) {
                cc0.a("Started group at " + i + " must be a subgroup of the group at " + i2);
            }
            int i3 = this.t;
            int i4 = this.i;
            int i5 = this.j;
            this.t = i;
            Q();
            this.t = i3;
            this.i = i4;
            this.j = i5;
        }
    }

    public final void l(int i, int i2, int i3) {
        if (i >= this.g) {
            i = -((o() - i) + 2);
        }
        while (i3 < i2) {
            this.b[(q(i3) * 5) + 2] = i;
            int i4 = this.b[(q(i3) * 5) + 3] + i3;
            l(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0140, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(int r21, defpackage.pg1 r22) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi4.m(int, pg1):void");
    }

    public final int n() {
        return this.b.length / 5;
    }

    public final int o() {
        return n() - this.h;
    }

    public final Object p(int i) {
        int q = q(i);
        int[] iArr = this.b;
        int i2 = (q * 5) + 1;
        if ((iArr[i2] & 268435456) == 0) {
            return yb0.a;
        }
        return this.c[Integer.bitCount(iArr[i2] >> 29) + f(iArr, q)];
    }

    public final int q(int i) {
        return (this.h * (i < this.g ? 0 : 1)) + i;
    }

    public final int r(int i) {
        return this.b[q(i) * 5];
    }

    public final Object s(int i) {
        int q = q(i);
        int[] iArr = this.b;
        int i2 = q * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.c[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    public final int t(int i) {
        return this.b[(q(i) * 5) + 3];
    }

    public final String toString() {
        int i = this.t;
        int i2 = this.u;
        int o = o();
        int i3 = this.g;
        int i4 = this.h + i3;
        StringBuilder s = ru3.s("SlotWriter(current = ", i, " end=", i2, " size = ");
        s.append(o);
        s.append(" gap=");
        s.append(i3);
        s.append("-");
        return nt4.b(i4, ")", s);
    }

    public final boolean u(int i, int i2) {
        int n;
        int t;
        if (i2 == this.v) {
            n = this.u;
        } else {
            c92 c92Var = this.p;
            if (i2 > c92Var.c(0)) {
                t = t(i2);
            } else {
                int[] iArr = (int[]) c92Var.b;
                int min = Math.min(iArr.length, c92Var.a);
                int i3 = 0;
                while (true) {
                    if (i3 >= min) {
                        i3 = -1;
                        break;
                    }
                    if (iArr[i3] == i2) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    t = t(i2);
                } else {
                    n = (n() - this.h) - ((int[]) this.q.b)[i3];
                }
            }
            n = t + i2;
        }
        return i > i2 && i < n;
    }

    public final void v(int i) {
        if (i > 0) {
            int i2 = this.t;
            A(i2);
            int i3 = this.g;
            int i4 = this.h;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[max * 5];
                int i6 = max - i5;
                aq.n0(iArr, iArr2, 0, 0, i3 * 5);
                aq.n0(iArr, iArr2, (i3 + i6) * 5, (i4 + i3) * 5, length * 5);
                this.b = iArr2;
                i4 = i6;
                iArr = iArr2;
            }
            int i7 = this.u;
            if (i7 >= i3) {
                this.u = i7 + i;
            }
            int i8 = i3 + i;
            this.g = i8;
            this.h = i4 - i;
            int h = h(i5 > 0 ? f(iArr, q(i2 + i)) : 0, this.m >= i3 ? this.k : 0, this.l, this.c.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.b[(i9 * 5) + 4] = h;
            }
            int i10 = this.m;
            if (i10 >= i3) {
                this.m = i10 + i;
            }
        }
    }

    public final void w(int i, int i2) {
        if (i > 0) {
            B(this.i, i2);
            int i3 = this.k;
            int i4 = this.l;
            if (i4 < i) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i5 = length - i4;
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[max];
                for (int i6 = 0; i6 < max; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = max - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                this.c = objArr2;
                i4 = i7;
            }
            int i9 = this.j;
            if (i9 >= i3) {
                this.j = i9 + i;
            }
            this.k = i3 + i;
            this.l = i4 - i;
        }
    }

    public final boolean x(int i) {
        return (this.b[(q(i) * 5) + 1] & 1073741824) != 0;
    }

    public final void z(ci4 ci4Var, int i) {
        if (this.n <= 0) {
            cc0.a("Check failed");
        }
        if (i == 0 && this.t == 0 && this.a.p == 0) {
            int[] iArr = ci4Var.o;
            int i2 = iArr[(i * 5) + 3];
            int i3 = ci4Var.p;
            if (i2 == i3) {
                int[] iArr2 = this.b;
                Object[] objArr = this.c;
                ArrayList arrayList = this.d;
                HashMap hashMap = this.e;
                s73 s73Var = this.f;
                Object[] objArr2 = ci4Var.q;
                int i4 = ci4Var.r;
                HashMap hashMap2 = ci4Var.x;
                s73 s73Var2 = ci4Var.y;
                this.b = iArr;
                this.c = objArr2;
                this.d = ci4Var.w;
                this.g = i3;
                this.h = (iArr.length / 5) - i3;
                this.k = i4;
                this.l = objArr2.length - i4;
                this.m = i3;
                this.e = hashMap2;
                this.f = s73Var2;
                ci4Var.o = iArr2;
                ci4Var.p = 0;
                ci4Var.q = objArr;
                ci4Var.r = 0;
                ci4Var.w = arrayList;
                ci4Var.x = hashMap;
                ci4Var.y = s73Var;
                return;
            }
        }
        fi4 i5 = ci4Var.i();
        try {
            kp0.P(i5, i, this, true, true, false);
            i5.e(true);
        } catch (Throwable th) {
            i5.e(false);
            throw th;
        }
    }
}
