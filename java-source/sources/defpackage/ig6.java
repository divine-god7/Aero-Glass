package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ig6 {
    public static final StackTraceElement[] a = new StackTraceElement[0];

    public static final Object a(float f, float f2, float f3, fg fgVar, pg1 pg1Var, pe0 pe0Var) {
        n35 n35Var = w70.f;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        bg1 bg1Var = n35Var.a;
        lg lgVar = (lg) bg1Var.k(f6);
        if (lgVar == null) {
            lgVar = ((lg) bg1Var.k(f4)).c();
        }
        lg lgVar2 = lgVar;
        Object b = b(new gg(n35Var, f4, lgVar2, 56), new hs4(fgVar, n35Var, f4, f5, lgVar2), Long.MIN_VALUE, new lz0(pg1Var, (byte) 2), pe0Var);
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        if (b != bi0Var) {
            b = t45Var;
        }
        return b == bi0Var ? b : t45Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x010a A[Catch: CancellationException -> 0x003e, TryCatch #2 {CancellationException -> 0x003e, blocks: (B:13:0x0039, B:16:0x00f3, B:18:0x010a, B:20:0x0127, B:27:0x012c), top: B:12:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.gg r25, defpackage.ag r26, long r27, final defpackage.bg1 r29, defpackage.pe0 r30) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig6.b(gg, ag, long, bg1, pe0):java.lang.Object");
    }

    public static /* synthetic */ Object c(float f, float f2, fg fgVar, pg1 pg1Var, rq4 rq4Var, int i) {
        if ((i & 8) != 0) {
            fgVar = or4.c0(0.0f, 0.0f, null, 7);
        }
        return a(f, f2, 0.0f, fgVar, pg1Var, rq4Var);
    }

    public static final Object d(gg ggVar, mp0 mp0Var, boolean z, bg1 bg1Var, pe0 pe0Var) {
        Object b = b(ggVar, new lp0(mp0Var, ggVar.o, ggVar.p.getValue(), ggVar.q), z ? ggVar.r : Long.MIN_VALUE, bg1Var, pe0Var);
        return b == bi0.o ? b : t45.a;
    }

    public static final Object e(gg ggVar, Float f, fg fgVar, boolean z, bg1 bg1Var, pe0 pe0Var) {
        Object b = b(ggVar, new hs4(fgVar, ggVar.o, ggVar.p.getValue(), f, ggVar.q), z ? ggVar.r : Long.MIN_VALUE, bg1Var, pe0Var);
        return b == bi0.o ? b : t45.a;
    }

    public static /* synthetic */ Object f(gg ggVar, Float f, fg fgVar, boolean z, bg1 bg1Var, pe0 pe0Var, int i) {
        if ((i & 2) != 0) {
            fgVar = or4.c0(0.0f, 0.0f, null, 7);
        }
        fg fgVar2 = fgVar;
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            bg1Var = new c84((byte) 18);
        }
        return e(ggVar, f, fgVar2, z2, bg1Var, pe0Var);
    }

    public static final void g(eg egVar, long j, float f, ag agVar, gg ggVar, bg1 bg1Var) {
        long c = f == 0.0f ? agVar.c() : (long) ((j - egVar.c) / f);
        egVar.g = j;
        egVar.e.setValue(agVar.b(c));
        egVar.f = agVar.f(c);
        if (agVar.g(c)) {
            egVar.h = egVar.g;
            egVar.i.setValue(Boolean.FALSE);
        }
        i(egVar, ggVar);
        bg1Var.k(egVar);
    }

    public static final float h(rh0 rh0Var) {
        v53 v53Var = (v53) rh0Var.q(za6.r);
        float y = v53Var != null ? v53Var.y() : 1.0f;
        if (y >= 0.0f) {
            return y;
        }
        eu3.b("negative scale factor");
        return y;
    }

    public static final void i(eg egVar, gg ggVar) {
        ggVar.p.setValue(egVar.e.getValue());
        lg lgVar = ggVar.q;
        lg lgVar2 = egVar.f;
        int b = lgVar.b();
        for (int i = 0; i < b; i++) {
            lgVar.e(lgVar2.a(i), i);
        }
        ggVar.s = egVar.h;
        ggVar.r = egVar.g;
        ggVar.t = ((Boolean) egVar.i.getValue()).booleanValue();
    }
}
