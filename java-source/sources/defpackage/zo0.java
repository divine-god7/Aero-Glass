package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zo0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public /* synthetic */ boolean u;
    public final /* synthetic */ ep0 v;
    public final /* synthetic */ int w;
    public Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo0(ep0 ep0Var, int i, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = ep0Var;
        this.w = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((zo0) r(ne0Var, bool)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        int i = this.w;
        ep0 ep0Var = this.v;
        switch (b) {
            case u42.s /* 0 */:
                zo0 zo0Var = new zo0(ep0Var, i, ne0Var, (byte) 0);
                zo0Var.u = ((Boolean) obj).booleanValue();
                return zo0Var;
            default:
                zo0 zo0Var2 = new zo0(ep0Var, i, ne0Var, (byte) 1);
                zo0Var2.u = ((Boolean) obj).booleanValue();
                return zo0Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo0.t(java.lang.Object):java.lang.Object");
    }
}
