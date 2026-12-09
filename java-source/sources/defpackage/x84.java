package defpackage;

import android.view.ViewTreeObserver;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x84 {
    public q84 a;
    public mj3 b;
    public u91 c;
    public li3 d;
    public boolean e;
    public da3 f;
    public final p84 g;
    public final m84 h;
    public boolean i;
    public byte j = 1;
    public a84 k = k84.a;
    public final v84 l = new v84(this);
    public final e6 m = new e6(this, 23);

    public x84(q84 q84Var, mj3 mj3Var, u91 u91Var, li3 li3Var, boolean z, da3 da3Var, p84 p84Var, m84 m84Var) {
        this.a = q84Var;
        this.b = mj3Var;
        this.c = u91Var;
        this.d = li3Var;
        this.e = z;
        this.f = da3Var;
        this.g = p84Var;
        this.h = m84Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r11, defpackage.pe0 r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.s84
            if (r0 == 0) goto L13
            r0 = r13
            s84 r0 = (defpackage.s84) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            s84 r0 = new s84
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2d
            dz3 r11 = r0.r
            defpackage.u42.R(r13)     // Catch: java.lang.Throwable -> L29
            r5 = r10
            goto L58
        L29:
            r0 = move-exception
            r11 = r0
            r5 = r10
            goto L67
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r10)
            r10 = 0
            return r10
        L34:
            defpackage.u42.R(r13)
            dz3 r6 = new dz3
            r6.<init>()
            r6.o = r11
            r10.i = r3
            b93 r13 = defpackage.b93.o     // Catch: java.lang.Throwable -> L64
            u84 r4 = new u84     // Catch: java.lang.Throwable -> L64
            r9 = 0
            r5 = r10
            r7 = r11
            r4.<init>(r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L61
            r0.r = r6     // Catch: java.lang.Throwable -> L61
            r0.u = r3     // Catch: java.lang.Throwable -> L61
            java.lang.Object r10 = r5.g(r13, r4, r0)     // Catch: java.lang.Throwable -> L61
            bi0 r11 = defpackage.bi0.o
            if (r10 != r11) goto L57
            return r11
        L57:
            r11 = r6
        L58:
            r5.i = r2
            long r10 = r11.o
            z65 r10 = defpackage.z65.a(r10)
            return r10
        L61:
            r0 = move-exception
        L62:
            r11 = r0
            goto L67
        L64:
            r0 = move-exception
            r5 = r10
            goto L62
        L67:
            r5.i = r2
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x84.a(long, pe0):java.lang.Object");
    }

    public final boolean b() {
        mj3 mj3Var;
        return this.a.c() || this.a.a() || ((mj3Var = this.b) != null && mj3Var.d());
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
    
        if ((r5 instanceof defpackage.sp0) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r3, boolean r5, defpackage.rq4 r6) {
        /*
            r2 = this;
            if (r5 == 0) goto Lb
            u91 r5 = r2.c
            i84 r0 = defpackage.k84.a
            boolean r5 = r5 instanceof defpackage.sp0
            if (r5 == 0) goto Lb
            goto L3e
        Lb:
            li3 r5 = r2.d
            li3 r0 = defpackage.li3.p
            r1 = 0
            if (r5 != r0) goto L18
            r5 = 1
        L13:
            long r3 = defpackage.z65.b(r3, r1, r1, r5)
            goto L1a
        L18:
            r5 = 2
            goto L13
        L1a:
            w84 r5 = new w84
            r0 = 0
            r5.<init>(r2, r0)
            mj3 r0 = r2.b
            bi0 r1 = defpackage.bi0.o
            if (r0 == 0) goto L33
            boolean r2 = r2.b()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r0.b(r3, r5, r6)
            if (r2 != r1) goto L3e
            return r2
        L33:
            z65 r2 = defpackage.z65.a(r3)
            java.lang.Object r2 = r5.f(r2, r6)
            if (r2 != r1) goto L3e
            return r2
        L3e:
            t45 r2 = defpackage.t45.a
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x84.c(long, boolean, rq4):java.lang.Object");
    }

    public final long d(a84 a84Var, long j, int i) {
        ha3 ha3Var = this.f.a;
        ha3 f1 = ha3Var != null ? ha3Var.f1() : null;
        long F0 = f1 != null ? f1.F0(i, j) : 0L;
        long e = qc3.e(j, F0);
        long f = f(i(a84Var.a(h(f(this.d == li3.p ? qc3.a(e, 0.0f, 1) : qc3.a(e, 0.0f, 2))))));
        p84 p84Var = this.g;
        if (p84Var.B) {
            ViewTreeObserver viewTreeObserver = ((n6) x92.Y(p84Var)).getViewTreeObserver();
            try {
                Method method = n6.b1;
                if (method == null) {
                    method = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    method.setAccessible(true);
                    n6.b1 = method;
                }
                method.invoke(viewTreeObserver, null);
            } catch (Exception unused) {
            }
        }
        long e2 = qc3.e(e, f);
        ha3 ha3Var2 = this.f.a;
        ha3 f12 = ha3Var2 != null ? ha3Var2.f1() : null;
        return qc3.f(qc3.f(F0, f), f12 != null ? f12.X(i, f, e2) : 0L);
    }

    public final float e(float f) {
        return this.e ? f * (-1.0f) : f;
    }

    public final long f(long j) {
        return this.e ? qc3.g(-1.0f, j) : j;
    }

    public final Object g(b93 b93Var, pg1 pg1Var, pe0 pe0Var) {
        Object d = this.a.d(b93Var, new p(this, pg1Var, null, (byte) 27), pe0Var);
        return d == bi0.o ? d : t45.a;
    }

    public final float h(long j) {
        return Float.intBitsToFloat((int) (this.d == li3.p ? j >> 32 : j & 4294967295L));
    }

    public final long i(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        if (this.d == li3.p) {
            return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        }
        return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final float j(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        double atan2 = (float) Math.atan2(Math.abs(Float.intBitsToFloat(i)), Math.abs(Float.intBitsToFloat(i2)));
        li3 li3Var = this.d;
        if (atan2 >= 0.7853981633974483d) {
            if (li3Var == li3.o) {
                return Float.intBitsToFloat(i);
            }
            return 0.0f;
        }
        if (li3Var == li3.p) {
            return Float.intBitsToFloat(i2);
        }
        return 0.0f;
    }
}
