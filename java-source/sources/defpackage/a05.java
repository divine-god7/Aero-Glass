package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class a05 implements aa3 {
    public final pm3 o;
    public final tl3 p;
    public final tm1 q;
    public final n95 r;
    public final n95 s;

    public a05(pm3 pm3Var, jq0 jq0Var, tm1 tm1Var, n95 n95Var, n95 n95Var2) {
        pm3Var.getClass();
        jq0Var.getClass();
        this.o = pm3Var;
        this.p = jq0Var;
        this.q = tm1Var;
        this.r = n95Var;
        this.s = n95Var2;
    }

    @Override // defpackage.aa3
    public final long F0(int i, long j) {
        if (!((Boolean) this.s.a()).booleanValue() || this.o.h() <= 0.0f || i != 1) {
            return 0L;
        }
        return (Float.floatToRawIntBits(d(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (4294967295L & Float.floatToRawIntBits(0.0f));
    }

    @Override // defpackage.aa3
    public final long X(int i, long j, long j2) {
        if (!((Boolean) this.s.a()).booleanValue() || i != 1 || this.p.d.b.h() != 0) {
            return 0L;
        }
        if (((Number) this.r.a()).floatValue() * Float.intBitsToFloat((int) (j2 >> 32)) <= 0.0f) {
            return 0L;
        }
        return (Float.floatToRawIntBits(d(Float.intBitsToFloat(r2))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
    }

    public final void a(float f) {
        pm3 pm3Var = this.o;
        pm3Var.i(b33.x(((((Number) this.r.a()).floatValue() * f) / ((Number) this.q.a()).floatValue()) + pm3Var.h(), 0.0f, 1.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        if (((defpackage.r47.d(0.0f, r0) / ((java.lang.Number) r1.a()).floatValue()) + r6.o.h()) > 0.5f) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(float r7, defpackage.pe0 r8) {
        /*
            r6 = this;
            n95 r0 = r6.r
            java.lang.Object r0 = r0.a()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 * r7
            r7 = 1148846080(0x447a0000, float:1000.0)
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            tm1 r1 = r6.q
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r7 <= 0) goto L18
            goto L3d
        L18:
            r7 = -998637568(0xffffffffc47a0000, float:-1000.0)
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            r3 = 0
            if (r7 >= 0) goto L21
        L1f:
            r2 = r3
            goto L3d
        L21:
            pm3 r7 = r6.o
            float r7 = r7.h()
            float r4 = defpackage.r47.d(r3, r0)
            java.lang.Object r5 = r1.a()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r4 = r4 / r5
            float r4 = r4 + r7
            r7 = 1056964608(0x3f000000, float:0.5)
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 <= 0) goto L1f
        L3d:
            java.lang.Object r7 = r1.a()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            float r0 = r0 / r7
            java.lang.Object r6 = r6.c(r2, r0, r8)
            bi0 r7 = defpackage.bi0.o
            if (r6 != r7) goto L51
            return r6
        L51:
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a05.b(float, pe0):java.lang.Object");
    }

    public final Object c(float f, float f2, pe0 pe0Var) {
        Object a;
        pm3 pm3Var = this.o;
        return (pm3Var.h() != f && (a = ig6.a(pm3Var.h(), f, f2, li5.m, new yz4(this, (byte) 0), pe0Var)) == bi0.o) ? a : t45.a;
    }

    public final float d(float f) {
        pm3 pm3Var = this.o;
        float h = pm3Var.h();
        a(f);
        return ((Number) this.r.a()).floatValue() * ((Number) this.q.a()).floatValue() * (pm3Var.h() - h);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.aa3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n0(long r5, defpackage.ne0 r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof defpackage.zz4
            if (r0 == 0) goto L13
            r0 = r7
            zz4 r0 = (defpackage.zz4) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L1a
        L13:
            zz4 r0 = new zz4
            pe0 r7 = (defpackage.pe0) r7
            r0.<init>(r4, r7)
        L1a:
            java.lang.Object r7 = r0.s
            int r1 = r0.u
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            long r5 = r0.r
            defpackage.u42.R(r7)
            goto L5e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L30:
            defpackage.u42.R(r7)
            n95 r7 = r4.s
            java.lang.Object r7 = r7.a()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L63
            pm3 r7 = r4.o
            float r7 = r7.h()
            r1 = 0
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 > 0) goto L4d
            goto L63
        L4d:
            float r7 = defpackage.z65.d(r5)
            r0.r = r5
            r0.u = r2
            java.lang.Object r4 = r4.b(r7, r0)
            bi0 r7 = defpackage.bi0.o
            if (r4 != r7) goto L5e
            return r7
        L5e:
            z65 r4 = defpackage.z65.a(r5)
            return r4
        L63:
            r4 = 0
            z65 r4 = defpackage.z65.a(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a05.n0(long, ne0):java.lang.Object");
    }
}
