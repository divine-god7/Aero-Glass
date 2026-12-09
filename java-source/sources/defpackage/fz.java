package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fz {
    public final pm3 a = new pm3(0.0f);
    public boolean b;
    public float c;
    public boolean d;
    public int e;
    public boolean f;

    public final float a(float f, float f2) {
        c(f2);
        if (this.c == 0.0f || f == 0.0f || Math.signum(f) == Math.signum(this.c)) {
            return 0.0f;
        }
        float f3 = this.c + f;
        pm3 pm3Var = this.a;
        if (f3 != 0.0f && Math.signum(f3) == Math.signum(this.c)) {
            this.c = f3;
            pm3Var.i(mz.a(f3, f2));
            return f;
        }
        float f4 = -this.c;
        this.c = 0.0f;
        pm3Var.i(0.0f);
        return f4;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(float r12, defpackage.pe0 r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.ez
            if (r0 == 0) goto L14
            r0 = r13
            ez r0 = (defpackage.ez) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.u = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            ez r0 = new ez
            r0.<init>(r11, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.s
            int r0 = r6.u
            r8 = 0
            t45 r9 = defpackage.t45.a
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 != r1) goto L30
            int r12 = r6.r
            defpackage.u42.R(r13)     // Catch: java.lang.Throwable -> L2c
            goto L93
        L2c:
            r0 = move-exception
            r13 = r0
            goto La2
        L30:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r11)
            r11 = 0
            return r11
        L37:
            defpackage.u42.R(r13)
            pm3 r13 = r11.a
            float r0 = r13.h()
            boolean r0 = java.lang.Float.isNaN(r0)
            r2 = 0
            if (r0 == 0) goto L4d
            r13.i(r2)
            r11.c = r2
            return r9
        L4d:
            boolean r0 = java.lang.Float.isNaN(r12)
            if (r0 == 0) goto L54
            r12 = r2
        L54:
            float r0 = r13.h()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L61
            int r0 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r0 != 0) goto L61
            goto L99
        L61:
            int r0 = r11.e
            int r10 = r0 + 1
            r11.e = r10
            r11.d = r1
            r11.f = r1
            float r13 = r13.h()     // Catch: java.lang.Throwable -> L9a
            r0 = 28
            gg r12 = defpackage.o35.a(r13, r12, r0)     // Catch: java.lang.Throwable -> L9a
            r13 = r2
            java.lang.Float r2 = new java.lang.Float     // Catch: java.lang.Throwable -> L9e
            r2.<init>(r13)     // Catch: java.lang.Throwable -> L9e
            lm4 r3 = defpackage.mz.a     // Catch: java.lang.Throwable -> L9a
            dz r5 = new dz     // Catch: java.lang.Throwable -> L9a
            r5.<init>(r11, r10, r8)     // Catch: java.lang.Throwable -> L9a
            r6.r = r10     // Catch: java.lang.Throwable -> L9a
            r6.u = r1     // Catch: java.lang.Throwable -> L9a
            r4 = 0
            r7 = 4
            r1 = r12
            java.lang.Object r12 = defpackage.ig6.f(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L9a
            bi0 r13 = defpackage.bi0.o
            if (r12 != r13) goto L92
            return r13
        L92:
            r12 = r10
        L93:
            int r13 = r11.e
            if (r13 != r12) goto L99
            r11.f = r8
        L99:
            return r9
        L9a:
            r0 = move-exception
            r13 = r0
        L9c:
            r12 = r10
            goto La2
        L9e:
            r0 = move-exception
            r12 = r0
            r13 = r12
            goto L9c
        La2:
            int r0 = r11.e
            if (r0 != r12) goto La8
            r11.f = r8
        La8:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz.b(float, pe0):java.lang.Object");
    }

    public final void c(float f) {
        if (this.d) {
            float h = this.a.h();
            lm4 lm4Var = mz.a;
            float f2 = 0.0f;
            if (f > 0.0f && h != 0.0f) {
                float abs = Math.abs(h) / f;
                if (abs > 0.99f) {
                    abs = 0.99f;
                }
                f2 = ((1.0f / (1.0f - abs)) - 1.0f) * (f / 0.55f) * Math.signum(h);
            }
            this.c = f2;
            this.d = false;
        }
    }
}
