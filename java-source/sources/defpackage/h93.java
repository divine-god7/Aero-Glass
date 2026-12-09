package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h93 extends rq4 implements pg1 {
    public final /* synthetic */ s4 A;
    public final /* synthetic */ oq0 B;
    public k93 s;
    public Object t;
    public oq0 u;
    public i93 v;
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ b93 y;
    public final /* synthetic */ i93 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h93(b93 b93Var, i93 i93Var, s4 s4Var, oq0 oq0Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.y = b93Var;
        this.z = i93Var;
        this.A = s4Var;
        this.B = oq0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((h93) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        h93 h93Var = new h93(this.y, this.z, this.A, this.B, ne0Var);
        h93Var.x = obj;
        return h93Var;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // defpackage.ax
    public final java.lang.Object t(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.w
            r1 = 2
            r2 = 1
            r3 = 0
            bi0 r4 = defpackage.bi0.o
            if (r0 == 0) goto L3c
            if (r0 == r2) goto L25
            if (r0 != r1) goto L1f
            java.lang.Object r0 = r8.t
            i93 r0 = (defpackage.i93) r0
            k93 r1 = r8.s
            java.lang.Object r8 = r8.x
            e93 r8 = (defpackage.e93) r8
            defpackage.u42.R(r9)     // Catch: java.lang.Throwable -> L1c
            goto L90
        L1c:
            r9 = move-exception
            goto Lab
        L1f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            return r3
        L25:
            i93 r0 = r8.v
            oq0 r2 = r8.u
            java.lang.Object r5 = r8.t
            pg1 r5 = (defpackage.pg1) r5
            k93 r6 = r8.s
            java.lang.Object r7 = r8.x
            e93 r7 = (defpackage.e93) r7
            defpackage.u42.R(r9)
            r9 = r6
            r6 = r5
            r5 = r9
            r9 = r0
            r0 = r7
            goto L78
        L3c:
            defpackage.u42.R(r9)
            java.lang.Object r9 = r8.x
            ai0 r9 = (defpackage.ai0) r9
            e93 r0 = new e93
            rh0 r9 = r9.j()
            c53 r5 = defpackage.c53.x
            ph0 r9 = r9.q(r5)
            r9.getClass()
            yb2 r9 = (defpackage.yb2) r9
            b93 r5 = r8.y
            r0.<init>(r5, r9)
            i93 r9 = r8.z
            r9.a(r0)
            m93 r5 = r9.b
            r8.x = r0
            r8.s = r5
            s4 r6 = r8.A
            r8.t = r6
            oq0 r7 = r8.B
            r8.u = r7
            r8.v = r9
            r8.w = r2
            java.lang.Object r2 = r5.b(r8)
            if (r2 != r4) goto L77
            goto L8a
        L77:
            r2 = r7
        L78:
            r8.x = r0     // Catch: java.lang.Throwable -> La5
            r8.s = r5     // Catch: java.lang.Throwable -> La5
            r8.t = r9     // Catch: java.lang.Throwable -> La5
            r8.u = r3     // Catch: java.lang.Throwable -> La5
            r8.v = r3     // Catch: java.lang.Throwable -> La5
            r8.w = r1     // Catch: java.lang.Throwable -> La5
            java.lang.Object r8 = r6.f(r2, r8)     // Catch: java.lang.Throwable -> La5
            if (r8 != r4) goto L8b
        L8a:
            return r4
        L8b:
            r1 = r9
            r9 = r8
            r8 = r0
            r0 = r1
            r1 = r5
        L90:
            java.util.concurrent.atomic.AtomicReference r0 = r0.a     // Catch: java.lang.Throwable -> La3
        L92:
            boolean r2 = r0.compareAndSet(r8, r3)     // Catch: java.lang.Throwable -> La3
            if (r2 == 0) goto L99
            goto L9f
        L99:
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> La3
            if (r2 == r8) goto L92
        L9f:
            r1.e(r3)
            return r9
        La3:
            r8 = move-exception
            goto Lbb
        La5:
            r8 = move-exception
            r1 = r9
            r9 = r8
            r8 = r0
            r0 = r1
            r1 = r5
        Lab:
            java.util.concurrent.atomic.AtomicReference r0 = r0.a     // Catch: java.lang.Throwable -> La3
        Lad:
            boolean r2 = r0.compareAndSet(r8, r3)     // Catch: java.lang.Throwable -> La3
            if (r2 != 0) goto Lba
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> La3
            if (r2 != r8) goto Lba
            goto Lad
        Lba:
            throw r9     // Catch: java.lang.Throwable -> La3
        Lbb:
            r1.e(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h93.t(java.lang.Object):java.lang.Object");
    }
}
