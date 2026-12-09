package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c94 extends rq4 implements sg1 {
    public boolean s;
    public /* synthetic */ String t;
    public /* synthetic */ g94 u;
    public /* synthetic */ tf1 v;
    public /* synthetic */ l51 w;
    public final /* synthetic */ d94 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c94(d94 d94Var, ne0 ne0Var) {
        super(5, ne0Var);
        this.x = d94Var;
    }

    @Override // defpackage.sg1
    public final Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        c94 c94Var = new c94(this.x, (ne0) obj5);
        c94Var.t = (String) obj;
        c94Var.u = (g94) obj2;
        c94Var.v = (tf1) obj3;
        c94Var.w = (l51) obj4;
        return c94Var.t(t45.a);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v2 f94, still in use, count: 2, list:
          (r3v2 f94) from 0x030e: MOVE (r31v0 f94) = (r3v2 f94) (LINE:783)
          (r3v2 f94) from 0x02ba: MOVE (r31v3 f94) = (r3v2 f94) (LINE:699)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.List] */
    @Override // defpackage.ax
    public final java.lang.Object t(java.lang.Object r41) {
        /*
            Method dump skipped, instructions count: 1352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c94.t(java.lang.Object):java.lang.Object");
    }
}
