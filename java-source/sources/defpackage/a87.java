package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a87 implements z77, eo5 {
    public static final String i = new String();
    public final Level a;
    public final long b;
    public e87 c;
    public co5 d;
    public ko5 e;
    public pp5 f;
    public Object[] g;
    public final /* synthetic */ k44 h;

    public a87(k44 k44Var, Level level) {
        this.h = k44Var;
        mp5.a.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        lp6.b(level, "level");
        this.a = level;
        this.b = nanos;
    }

    @Override // defpackage.eo5
    public final eo5 a(Throwable th) {
        fo5 fo5Var = d87.a;
        lp6.b(fo5Var, "metadata key");
        if (th != null) {
            e(fo5Var, th);
        }
        return this;
    }

    @Override // defpackage.eo5
    public final eo5 b() {
        bo5 bo5Var = new bo5();
        bo5Var.b = 0;
        if (this.d == null) {
            this.d = bo5Var;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0223  */
    @Override // defpackage.eo5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r19, java.lang.Object[] r20) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a87.c(java.lang.String, java.lang.Object[]):void");
    }

    public final fp6 d() {
        e87 e87Var = this.c;
        return e87Var != null ? e87Var : yo5.a;
    }

    public final void e(fo5 fo5Var, Object obj) {
        e87 e87Var = this.c;
        if (e87Var == null) {
            e87Var = new e87();
            e87Var.a = new Object[8];
            e87Var.b = 0;
            this.c = e87Var;
        }
        e87Var.f(fo5Var, obj);
    }
}
