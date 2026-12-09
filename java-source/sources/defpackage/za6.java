package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class za6 implements qh0, lj4, pa0, a2, mp, pp, be0, or3 {
    public static final /* synthetic */ za6 p = new za6(1);
    public static final za6 q = new za6(2);
    public static final /* synthetic */ za6 r = new za6(3);
    public static final za6 s = new za6(4);
    public static final za6 t = new za6(5);
    public static final za6 u = new za6(6);
    public static final /* synthetic */ za6 v = new za6(7);
    public static final /* synthetic */ za6 w = new za6(8);
    public static final /* synthetic */ za6 x = new za6(9);
    public final /* synthetic */ byte o;

    public /* synthetic */ za6(byte b) {
        this.o = b;
    }

    public static d20 c(d20 d20Var) {
        d20.u.getClass();
        ArrayList d = d();
        int indexOf = d.indexOf(d20Var);
        return (d20) (indexOf < 0 ? v70.v0(d) : d.get((indexOf + 1) % d.size()));
    }

    public static ArrayList d() {
        x41 x41Var = d20.M;
        ArrayList arrayList = new ArrayList();
        x41Var.getClass();
        i0 i0Var = new i0(x41Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            if (((d20) next).s) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static long f(float f) {
        int i = b80.m;
        g34 g34Var = s80.e;
        if (0.0f > f || f > 360.0f) {
            g72.a("HSV (" + f + ", 1.0, 0.89) must be in range (0..360, 0..1, 0..1)");
        }
        return x92.a(g(f, 5), g(f, 3), g(f, 1), 1.0f, g34Var);
    }

    public static float g(float f, int i) {
        float f2 = ((f / 60.0f) + i) % 6.0f;
        return 0.89f - (Math.max(0.0f, Math.min(f2, Math.min(4.0f - f2, 1.0f))) * 0.89f);
    }

    @Override // defpackage.lj4
    public boolean a(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // defpackage.mp, defpackage.pp
    public float b() {
        return 0.0f;
    }

    @Override // defpackage.be0
    public long e(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        int i = t64.a;
        return floatToRawIntBits;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0083 -> B:13:0x0066). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0086 -> B:13:0x0066). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(java.util.List r6, defpackage.io0 r7, defpackage.pe0 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.yn0
            if (r0 == 0) goto L13
            r0 = r8
            yn0 r0 = (defpackage.yn0) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            yn0 r0 = new yn0
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r5 = r0.t
            int r8 = r0.v
            r1 = 0
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r8 == 0) goto L41
            if (r8 == r3) goto L39
            if (r8 != r2) goto L33
            java.util.Iterator r6 = r0.s
            java.io.Serializable r7 = r0.r
            ez3 r7 = (defpackage.ez3) r7
            defpackage.u42.R(r5)     // Catch: java.lang.Throwable -> L31
            goto L66
        L31:
            r5 = move-exception
            goto L7f
        L33:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r1
        L39:
            java.io.Serializable r6 = r0.r
            java.util.List r6 = (java.util.List) r6
            defpackage.u42.R(r5)
            goto L5a
        L41:
            defpackage.u42.R(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            ao0 r8 = new ao0
            r8.<init>(r6, r5, r1)
            r0.r = r5
            r0.v = r3
            java.lang.Object r6 = r7.a(r8, r0)
            if (r6 != r4) goto L59
            goto L7e
        L59:
            r6 = r5
        L5a:
            ez3 r5 = new ez3
            r5.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r7 = r5
        L66:
            boolean r5 = r6.hasNext()
            if (r5 == 0) goto L8c
            java.lang.Object r5 = r6.next()
            bg1 r5 = (defpackage.bg1) r5
            r0.r = r7     // Catch: java.lang.Throwable -> L31
            r0.s = r6     // Catch: java.lang.Throwable -> L31
            r0.v = r2     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r5.k(r0)     // Catch: java.lang.Throwable -> L31
            if (r5 != r4) goto L66
        L7e:
            return r4
        L7f:
            java.lang.Object r8 = r7.o
            if (r8 != 0) goto L86
            r7.o = r5
            goto L66
        L86:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            defpackage.aw6.a(r8, r5)
            goto L66
        L8c:
            java.lang.Object r5 = r7.o
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 != 0) goto L95
            t45 r5 = defpackage.t45.a
            return r5
        L95:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za6.h(java.util.List, io0, pe0):java.lang.Object");
    }

    @Override // defpackage.mp
    public void i(tu0 tu0Var, int i, int[] iArr, pk2 pk2Var, int[] iArr2) {
        if (pk2Var == pk2.o) {
            x92.L(i, iArr, iArr2, false);
        } else {
            x92.L(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.pp
    public void k(tu0 tu0Var, int i, int[] iArr, int[] iArr2) {
        x92.L(i, iArr, iArr2, false);
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        switch (this.o) {
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new c53((byte) 0);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new m04(shVar.c(jx3.a(l04.class)));
            default:
                return new o63(shVar.c(jx3.a(n63.class)));
        }
    }

    public String toString() {
        switch (this.o) {
            case 5:
                return "ReferentialEqualityPolicy";
            case 11:
                return "Arrangement#Center";
            case 20:
                int hashCode = hashCode();
                or4.i(16);
                String num = Integer.toString(hashCode, 16);
                num.getClass();
                return ru3.p("CreationExtras.Key@", num, "<", fz3.a(i85.class).c(), ">");
            case 21:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
