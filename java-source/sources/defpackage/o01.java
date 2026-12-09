package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o01 {
    public final pm3 a = new pm3(0.0f);
    public final tm3 b = ux5.x(Boolean.FALSE);
    public final pm3 c = new pm3(0.0f);
    public float d = 1.0f;
    public final qm3 e = new qm3(0);
    public final m04 f = new m04((Object) this, (byte) 10);

    public final void a(float f) {
        qm3 qm3Var = this.e;
        qm3Var.i(qm3Var.h() + 1);
        this.b.setValue(Boolean.TRUE);
        pm3 pm3Var = this.a;
        this.c.i(pm3Var.h());
        float h = pm3Var.h();
        float f2 = this.d;
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        pm3Var.i(b33.x(h - (f / f2), 0.0f, 1.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if ((r0 - (r3 / r4)) > 0.5f) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(float r7, defpackage.pe0 r8) {
        /*
            r6 = this;
            tm3 r0 = r6.b
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            r0 = -998637568(0xffffffffc47a0000, float:-1000.0)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 >= 0) goto L10
            goto L31
        L10:
            r0 = 1148846080(0x447a0000, float:1000.0)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r2 = 0
            if (r0 <= 0) goto L18
            goto L32
        L18:
            pm3 r0 = r6.a
            float r0 = r0.h()
            float r3 = defpackage.r47.d(r2, r7)
            float r4 = r6.d
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 >= 0) goto L29
            r4 = r1
        L29:
            float r3 = r3 / r4
            float r0 = r0 - r3
            r3 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L32
        L31:
            r2 = r1
        L32:
            float r7 = -r7
            float r0 = r6.d
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 >= 0) goto L3a
            goto L3b
        L3a:
            r1 = r0
        L3b:
            float r7 = r7 / r1
            java.lang.Object r6 = r6.c(r2, r7, r8)
            bi0 r7 = defpackage.bi0.o
            if (r6 != r7) goto L45
            return r6
        L45:
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o01.b(float, pe0):java.lang.Object");
    }

    public final Object c(float f, float f2, pe0 pe0Var) {
        qm3 qm3Var = this.e;
        byte b = 1;
        qm3Var.i(qm3Var.h() + 1);
        int h = qm3Var.h();
        this.b.setValue(Boolean.FALSE);
        this.c.i(f);
        pm3 pm3Var = this.a;
        if (pm3Var.h() != f) {
            Object a = ig6.a(pm3Var.h(), f, f2, f > pm3Var.h() ? to.c() : to.d(), new uz(this, h, b), pe0Var);
            if (a == bi0.o) {
                return a;
            }
        }
        return t45.a;
    }

    public final void d() {
        qm3 qm3Var = this.e;
        qm3Var.i(qm3Var.h() + 1);
        this.b.setValue(Boolean.FALSE);
        this.c.i(0.0f);
        this.a.i(0.0f);
    }
}
