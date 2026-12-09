package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dp0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public byte t;
    public final /* synthetic */ boolean u;
    public Object v;
    public Object w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp0(boolean z, sy1 sy1Var, gk2 gk2Var, y4 y4Var, w83 w83Var, k13 k13Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.v = sy1Var;
        this.w = gk2Var;
        this.x = y4Var;
        this.y = w83Var;
        this.z = k13Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((dp0) r((ne0) obj2, (z71) obj)).t(t45Var);
            case 1:
                return ((dp0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((dp0) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.y;
        Object obj3 = this.z;
        switch (b) {
            case u42.s /* 0 */:
                dp0 dp0Var = new dp0((cz3) this.w, (ep0) obj3, this.y, this.u, ne0Var);
                dp0Var.x = obj;
                return dp0Var;
            case 1:
                return new dp0(this.u, (sy1) this.v, (gk2) this.w, (y4) this.x, (w83) obj2, (k13) obj3, ne0Var);
            default:
                return new dp0((qs1) this.x, this.u, (w83) obj2, (Executor) obj3, ne0Var);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:68|(1:(1:(6:72|73|74|75|76|77)(2:80|81))(1:82))(4:86|(2:88|(2:90|(1:92)))|76|77)|83|(1:85)|73|74|75|76|77) */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #3 {all -> 0x00a9, blocks: (B:24:0x0099, B:26:0x00a1, B:19:0x008d), top: B:18:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d3  */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp0.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp0(cz3 cz3Var, ep0 ep0Var, Object obj, boolean z, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = cz3Var;
        this.z = ep0Var;
        this.y = obj;
        this.u = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp0(qs1 qs1Var, boolean z, w83 w83Var, Executor executor, ne0 ne0Var) {
        super(2, ne0Var);
        this.x = qs1Var;
        this.u = z;
        this.y = w83Var;
        this.z = executor;
    }
}
