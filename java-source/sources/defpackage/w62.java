package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w62 implements b01 {
    public final p84 o;
    public r62 p;
    public u62 q;
    public t62 r;
    public s62 s;
    public u07 t;
    public k44 u;
    public c15 v;
    public final v90 w;
    public final v90 x;

    public w62(p84 p84Var) {
        this.o = p84Var;
        v90 v90Var = new v90((byte) 1);
        v90Var.c = new h83();
        this.w = v90Var;
        v90 v90Var2 = new v90((byte) 5);
        v90Var2.c = new x73();
        this.x = v90Var2;
    }

    public static void c(w62 w62Var, p62 p62Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        p84 p84Var = w62Var.o;
        t62 t62Var = w62Var.r;
        if (t62Var == null) {
            t62Var = new t62();
            t62Var.a = null;
            t62Var.b = Long.MAX_VALUE;
            t62Var.c = false;
            w62Var.r = t62Var;
        }
        t62Var.a = p62Var;
        t62Var.b = j;
        c15 c15Var = w62Var.v;
        li3 li3Var = p84Var.E;
        if (c15Var == null) {
            w62Var.v = new c15(li3Var);
        } else {
            c15Var.q = li3Var;
            c15Var.p = j2;
        }
        t62Var.c = false;
        w62Var.t = t62Var;
    }

    @Override // defpackage.bi1
    public final String K0() {
        u07 u07Var = this.t;
        return u07Var instanceof r62 ? ((r62) u07Var).c ? "waiting" : "idle" : ((u07Var instanceof t62) || (u07Var instanceof s62)) ? "waiting" : u07Var instanceof u62 ? "recognized" : "idle";
    }

    public final void a() {
        r62 r62Var = this.p;
        q62 q62Var = q62.q;
        if (r62Var == null) {
            r62Var = new r62();
            r62Var.a = q62Var;
            r62Var.b = false;
            r62Var.c = false;
            this.p = r62Var;
        }
        r62Var.a = q62Var;
        r62Var.b = false;
        r62Var.c = false;
        this.t = r62Var;
    }

    public final void b(p62 p62Var, long j, c15 c15Var) {
        s62 s62Var = this.s;
        if (s62Var == null) {
            s62Var = new s62();
            s62Var.a = null;
            s62Var.b = Long.MAX_VALUE;
            this.s = s62Var;
        }
        s62Var.a = p62Var;
        s62Var.b = j;
        c15Var.p = 0L;
        this.t = s62Var;
    }

    public final void d(a9 a9Var, rs3 rs3Var) {
        Object obj;
        Object obj2;
        char c;
        long j;
        float f;
        float intBitsToFloat;
        boolean z;
        rs3 rs3Var2;
        Object obj3;
        Object obj4;
        Object obj5;
        q62 q62Var;
        int i = a9Var.b;
        ArrayList arrayList = (ArrayList) a9Var.c;
        u07 u07Var = this.t;
        u07 u07Var2 = u07Var;
        if (u07Var == null) {
            r62 r62Var = this.p;
            r62 r62Var2 = r62Var;
            if (r62Var == null) {
                r62 r62Var3 = new r62();
                r62Var3.a = q62.q;
                r62Var3.b = false;
                r62Var3.c = false;
                this.p = r62Var3;
                r62Var2 = r62Var3;
            }
            this.t = r62Var2;
            u07Var2 = r62Var2;
        }
        boolean z2 = u07Var2 instanceof r62;
        rs3 rs3Var3 = rs3.o;
        rs3 rs3Var4 = rs3.p;
        p84 p84Var = this.o;
        if (z2) {
            r62 r62Var4 = (r62) u07Var2;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!v07.a((p62) arrayList.get(i2))) {
                    return;
                }
            }
            p62 p62Var = (p62) v70.v0(arrayList);
            int i3 = v62.a[r62Var4.a.ordinal()];
            q62 q62Var2 = q62.p;
            q62 q62Var3 = q62.o;
            if (i3 == 1) {
                x84 x84Var = p84Var.f0;
                if (!x84Var.a.b()) {
                    mj3 mj3Var = x84Var.b;
                    if (!(mj3Var != null ? mj3Var.d() : false)) {
                        q62Var = q62Var3;
                    }
                }
                q62Var = q62Var2;
            } else {
                q62Var = r62Var4.a;
            }
            r62Var4.a = q62Var;
            if (rs3Var == rs3Var3) {
                if (q62Var == q62Var2) {
                    p62Var.i = true;
                    r62Var4.b = true;
                }
                r62Var4.c = true;
            }
            if (rs3Var == rs3Var4) {
                if (q62Var == q62Var3) {
                    c(this, p62Var, p62Var.a, 0L, 12);
                    return;
                }
                if (r62Var4.b) {
                    h(p62Var, p62Var, new o62(i), 0L);
                    g(p62Var, new o62(i), 0L);
                    long j2 = p62Var.a;
                    u62 u62Var = this.q;
                    if (u62Var == null) {
                        u62Var = new u62();
                        u62Var.a = Long.MAX_VALUE;
                        this.q = u62Var;
                    }
                    u62Var.a = j2;
                    this.t = u62Var;
                    return;
                }
                return;
            }
            return;
        }
        boolean z3 = u07Var2 instanceof t62;
        rs3 rs3Var5 = rs3.q;
        if (z3) {
            t62 t62Var = (t62) u07Var2;
            if (rs3Var == rs3Var3) {
                return;
            }
            int size2 = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    rs3Var2 = rs3Var5;
                    obj3 = null;
                    break;
                }
                obj3 = arrayList.get(i4);
                rs3Var2 = rs3Var5;
                if (e44.z(((p62) obj3).a, t62Var.b)) {
                    break;
                }
                i4++;
                rs3Var5 = rs3Var2;
            }
            p62 p62Var2 = (p62) obj3;
            if (p62Var2 == null) {
                int size3 = arrayList.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size3) {
                        obj5 = null;
                        break;
                    }
                    obj5 = arrayList.get(i5);
                    if (((p62) obj5).d) {
                        break;
                    } else {
                        i5++;
                    }
                }
                p62Var2 = (p62) obj5;
                if (p62Var2 == null) {
                    a();
                    return;
                }
                t62Var.b = p62Var2.a;
            }
            p62 p62Var3 = p62Var2;
            if (rs3Var == rs3Var4) {
                if (p62Var3.i) {
                    p62 p62Var4 = t62Var.a;
                    if (p62Var4 == null) {
                        kp.q("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j3 = t62Var.b;
                    c15 c15Var = this.v;
                    if (c15Var == null) {
                        kp.q("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    b(p62Var4, j3, c15Var);
                } else if (v07.b(p62Var3)) {
                    int size4 = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size4) {
                            obj4 = null;
                            break;
                        }
                        obj4 = arrayList.get(i6);
                        if (((p62) obj4).d) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    p62 p62Var5 = (p62) obj4;
                    if (p62Var5 == null) {
                        a();
                    } else {
                        t62Var.b = p62Var5.a;
                    }
                } else {
                    x75 x75Var = (x75) x92.s(p84Var, qc0.t);
                    float f2 = rz0.a;
                    float e = x75Var.e();
                    c15 c15Var2 = this.v;
                    if (c15Var2 == null) {
                        kp.q("Touch slop detector not initialized.");
                        return;
                    }
                    long a = c15.a(c15Var2, v07.c(p62Var3, p84Var.E, new o62(i), true), e);
                    if ((9223372034707292159L & a) != 9205357640488583168L) {
                        p62Var3.i = true;
                        p62 p62Var6 = t62Var.a;
                        p62Var6.getClass();
                        h(p62Var6, p62Var3, new o62(i), a);
                        g(p62Var3, new o62(i), a);
                        long j4 = p62Var3.a;
                        u62 u62Var2 = this.q;
                        if (u62Var2 == null) {
                            u62Var2 = new u62();
                            u62Var2.a = Long.MAX_VALUE;
                            this.q = u62Var2;
                        }
                        u62Var2.a = j4;
                        this.t = u62Var2;
                    } else {
                        t62Var.c = true;
                    }
                }
            }
            if (rs3Var == rs3Var2 && t62Var.c) {
                if (!p62Var3.i) {
                    t62Var.c = false;
                    return;
                }
                p62 p62Var7 = t62Var.a;
                if (p62Var7 == null) {
                    kp.q("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j5 = t62Var.b;
                c15 c15Var3 = this.v;
                if (c15Var3 != null) {
                    b(p62Var7, j5, c15Var3);
                    return;
                } else {
                    kp.q("AwaitTouchSlop.touchSlopDetector was not initialized");
                    return;
                }
            }
            return;
        }
        if (u07Var2 instanceof s62) {
            s62 s62Var = (s62) u07Var2;
            if (rs3Var != rs3Var5) {
                return;
            }
            int size5 = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size5) {
                    z = true;
                    break;
                } else {
                    if (((p62) arrayList.get(i7)).i) {
                        z = false;
                        break;
                    }
                    i7++;
                }
            }
            int size6 = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size6) {
                    break;
                }
                if (!((p62) arrayList.get(i8)).d) {
                    i8++;
                } else if (!arrayList.isEmpty()) {
                    if (z) {
                        long d = v07.d((p62) v70.v0(arrayList), p84Var.E, new o62(i));
                        p62 p62Var8 = s62Var.a;
                        p62Var8.getClass();
                        long e2 = qc3.e(d, v07.d(p62Var8, p84Var.E, new o62(i)));
                        p62 p62Var9 = s62Var.a;
                        if (p62Var9 != null) {
                            c(this, p62Var9, s62Var.b, e2, 8);
                            return;
                        } else {
                            kp.q("AwaitGesturePickup.initialDown was not initialized.");
                            return;
                        }
                    }
                    return;
                }
            }
            a();
            return;
        }
        if (!(u07Var2 instanceof u62)) {
            g24.c();
            return;
        }
        u62 u62Var3 = (u62) u07Var2;
        if (rs3Var != rs3Var4) {
            return;
        }
        long j6 = u62Var3.a;
        int size7 = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size7) {
                obj = null;
                break;
            }
            obj = arrayList.get(i9);
            if (e44.z(((p62) obj).a, j6)) {
                break;
            } else {
                i9++;
            }
        }
        p62 p62Var10 = (p62) obj;
        if (p62Var10 == null) {
            return;
        }
        long j7 = p62Var10.c;
        boolean b = v07.b(p62Var10);
        ty0 ty0Var = ty0.a;
        if (!b) {
            if (p62Var10.i) {
                p84Var.l1(ty0Var);
                return;
            } else {
                if (qc3.d(v07.c(p62Var10, p84Var.E, new o62(i), true)) == 0.0f) {
                    return;
                }
                g(p62Var10, new o62(i), v07.c(p62Var10, p84Var.E, new o62(i), false));
                p62Var10.i = true;
                return;
            }
        }
        int size8 = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size8) {
                obj2 = null;
                break;
            }
            Object obj6 = arrayList.get(i10);
            if (((p62) obj6).d) {
                obj2 = obj6;
                break;
            }
            i10++;
        }
        p62 p62Var11 = (p62) obj2;
        if (p62Var11 != null) {
            u62Var3.a = p62Var11.a;
            return;
        }
        if (p62Var10.i || !v07.b(p62Var10)) {
            p84Var.l1(ty0Var);
        } else {
            k44 e3 = e();
            li3 li3Var = p84Var.E;
            v90 v90Var = this.w;
            h83 h83Var = (h83) v90Var.c;
            char c2 = ' ';
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 >> 32));
            long j8 = 4294967295L;
            float intBitsToFloat3 = Float.intBitsToFloat((int) (j7 & 4294967295L));
            if (v07.a(p62Var10)) {
                v90Var.b = 0;
                h83Var.d();
            }
            if (v07.b(p62Var10) || v07.a(p62Var10)) {
                c = ' ';
                j = 4294967295L;
                f = 0.0f;
            } else {
                if (h83Var.b == 3) {
                    int i11 = v90Var.b;
                    v90Var.b = i11 + 1;
                    h83Var.o(i11, p62Var10);
                } else {
                    h83Var.a(p62Var10);
                }
                if (v90Var.b == 3) {
                    v90Var.b = 0;
                }
                Object[] objArr = h83Var.a;
                int i12 = h83Var.b;
                int i13 = 0;
                float f3 = 0.0f;
                while (i13 < i12) {
                    char c3 = c2;
                    f3 = Float.intBitsToFloat((int) (((p62) objArr[i13]).c >> c3)) + f3;
                    i13++;
                    c2 = c3;
                }
                c = c2;
                f = 0.0f;
                int i14 = h83Var.b;
                intBitsToFloat2 = f3 / i14;
                Object[] objArr2 = h83Var.a;
                float f4 = 0.0f;
                int i15 = 0;
                while (i15 < i14) {
                    long j9 = j8;
                    f4 += Float.intBitsToFloat((int) (((p62) objArr2[i15]).c & j9));
                    i15++;
                    j8 = j9;
                }
                j = j8;
                intBitsToFloat3 = f4 / h83Var.b;
            }
            long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) << c) | (Float.floatToRawIntBits(intBitsToFloat3) & j);
            if (li3Var != null) {
                if (i == 1) {
                    intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> c));
                } else if (i == 2) {
                    intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits & j));
                }
                floatToRawIntBits = li3Var == li3.p ? (Float.floatToRawIntBits(intBitsToFloat) << c) | (Float.floatToRawIntBits(f) & j) : (Float.floatToRawIntBits(f) << c) | (Float.floatToRawIntBits(intBitsToFloat) & j);
            }
            ((c13) e3.o).a(p62Var10.b, floatToRawIntBits);
            float a2 = ((x75) x92.s(p84Var, qc0.t)).a();
            long c4 = e().c(dm6.a(a2, a2));
            e().q();
            p84Var.l1(new wy0(true, pu6.b(c4)));
        }
        a();
    }

    public final k44 e() {
        k44 k44Var = this.u;
        if (k44Var != null) {
            return k44Var;
        }
        kp.q("Velocity Tracker not initialized.");
        return null;
    }

    public final void f() {
        a();
        p84 p84Var = this.o;
        if (p84Var.K) {
            p84Var.l1(ty0.a);
        }
        this.u = null;
        v90 v90Var = this.x;
        v90Var.b = 0;
        ((x73) v90Var.c).b = 0;
    }

    public final void g(p62 p62Var, o62 o62Var, long j) {
        long j2;
        float intBitsToFloat;
        long j3 = p62Var.c;
        p84 p84Var = this.o;
        li3 li3Var = p84Var.E;
        li3Var.getClass();
        long j4 = 4294967295L;
        if (Math.abs(Float.intBitsToFloat((int) (li3Var == li3.o ? j & 4294967295L : j >> 32))) > 2.0f) {
            k44 e = e();
            li3 li3Var2 = p84Var.E;
            v90 v90Var = this.w;
            h83 h83Var = (h83) v90Var.c;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j3 >> 32));
            float intBitsToFloat3 = Float.intBitsToFloat((int) (j3 & 4294967295L));
            if (v07.a(p62Var)) {
                v90Var.b = 0;
                h83Var.d();
            }
            float f = 0.0f;
            if (v07.b(p62Var) || v07.a(p62Var)) {
                j2 = 4294967295L;
            } else {
                if (h83Var.b == 3) {
                    int i = v90Var.b;
                    v90Var.b = i + 1;
                    h83Var.o(i, p62Var);
                } else {
                    h83Var.a(p62Var);
                }
                if (v90Var.b == 3) {
                    v90Var.b = 0;
                }
                Object[] objArr = h83Var.a;
                int i2 = h83Var.b;
                int i3 = 0;
                float f2 = 0.0f;
                while (i3 < i2) {
                    f2 += Float.intBitsToFloat((int) (((p62) objArr[i3]).c >> 32));
                    i3++;
                    j4 = j4;
                }
                j2 = j4;
                int i4 = h83Var.b;
                intBitsToFloat2 = f2 / i4;
                Object[] objArr2 = h83Var.a;
                float f3 = 0.0f;
                for (int i5 = 0; i5 < i4; i5++) {
                    f3 += Float.intBitsToFloat((int) (((p62) objArr2[i5]).c & j2));
                }
                intBitsToFloat3 = f3 / h83Var.b;
            }
            long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat3) & j2) | (Float.floatToRawIntBits(intBitsToFloat2) << 32);
            if (li3Var2 != null) {
                int i6 = o62Var.a;
                if (i6 == 1) {
                    intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
                } else if (i6 == 2) {
                    intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits & j2));
                }
                floatToRawIntBits = li3Var2 == li3.p ? (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(0.0f) & j2) : (Float.floatToRawIntBits(intBitsToFloat) & j2) | (Float.floatToRawIntBits(0.0f) << 32);
            }
            ((c13) e.o).a(p62Var.b, floatToRawIntBits);
            v90 v90Var2 = this.x;
            x73 x73Var = (x73) v90Var2.c;
            int i7 = x73Var.b;
            if (i7 == 3) {
                int i8 = v90Var2.b;
                v90Var2.b = i8 + 1;
                if (i8 < 0 || i8 >= i7) {
                    kp.m("Index must be between 0 and size");
                    return;
                } else {
                    long[] jArr = x73Var.a;
                    long j5 = jArr[i8];
                    jArr[i8] = j;
                }
            } else {
                x73Var.a(j);
            }
            if (v90Var2.b == 3) {
                v90Var2.b = 0;
            }
            long[] jArr2 = x73Var.a;
            int i9 = x73Var.b;
            float f4 = 0.0f;
            for (int i10 = 0; i10 < i9; i10++) {
                f4 += Float.intBitsToFloat((int) (jArr2[i10] >> 32));
            }
            int i11 = x73Var.b;
            float f5 = f4 / i11;
            long[] jArr3 = x73Var.a;
            for (int i12 = 0; i12 < i11; i12++) {
                f = Float.intBitsToFloat((int) (jArr3[i12] & j2)) + f;
            }
            p84Var.l1(new uy0(true, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f / x73Var.b) & j2)));
        }
    }

    public final void h(p62 p62Var, p62 p62Var2, o62 o62Var, long j) {
        char c;
        long j2;
        float intBitsToFloat;
        if (this.u == null) {
            this.u = new k44((byte) 24);
        }
        k44 e = e();
        p84 p84Var = this.o;
        li3 li3Var = p84Var.E;
        v90 v90Var = this.w;
        h83 h83Var = (h83) v90Var.c;
        char c2 = ' ';
        float intBitsToFloat2 = Float.intBitsToFloat((int) (p62Var.c >> 32));
        long j3 = 4294967295L;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (p62Var.c & 4294967295L));
        if (v07.a(p62Var)) {
            v90Var.b = 0;
            h83Var.d();
        }
        if (v07.b(p62Var) || v07.a(p62Var)) {
            c = ' ';
            j2 = 4294967295L;
        } else {
            if (h83Var.b == 3) {
                int i = v90Var.b;
                v90Var.b = i + 1;
                h83Var.o(i, p62Var);
            } else {
                h83Var.a(p62Var);
            }
            if (v90Var.b == 3) {
                v90Var.b = 0;
            }
            Object[] objArr = h83Var.a;
            int i2 = h83Var.b;
            int i3 = 0;
            float f = 0.0f;
            while (i3 < i2) {
                char c3 = c2;
                f += Float.intBitsToFloat((int) (((p62) objArr[i3]).c >> c3));
                i3++;
                c2 = c3;
                j3 = j3;
            }
            c = c2;
            j2 = j3;
            int i4 = h83Var.b;
            intBitsToFloat2 = f / i4;
            Object[] objArr2 = h83Var.a;
            float f2 = 0.0f;
            for (int i5 = 0; i5 < i4; i5++) {
                f2 += Float.intBitsToFloat((int) (((p62) objArr2[i5]).c & j2));
            }
            intBitsToFloat3 = f2 / h83Var.b;
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) << c) | (Float.floatToRawIntBits(intBitsToFloat3) & j2);
        if (li3Var != null) {
            int i6 = o62Var.a;
            if (i6 == 1) {
                intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> c));
            } else if (i6 == 2) {
                intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits & j2));
            }
            floatToRawIntBits = li3Var == li3.p ? (Float.floatToRawIntBits(intBitsToFloat) << c) | (Float.floatToRawIntBits(0.0f) & j2) : (Float.floatToRawIntBits(0.0f) << c) | (Float.floatToRawIntBits(intBitsToFloat) & j2);
        }
        ((c13) e.o).a(p62Var.b, floatToRawIntBits);
        long e2 = qc3.e(v07.d(p62Var2, p84Var.E, o62Var), j);
        p84Var.F.getClass();
        if (!gt3.b(1, 2)) {
            p84Var.l1(new vy0(e2));
        }
        v90 v90Var2 = this.x;
        v90Var2.b = 0;
        ((x73) v90Var2.c).b = 0;
    }

    @Override // defpackage.b01
    public final li3 k() {
        return this.o.E;
    }
}
