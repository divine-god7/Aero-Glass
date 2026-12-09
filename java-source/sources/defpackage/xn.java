package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xn extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((xn) r((ne0) obj2, (ia1) obj)).t(t45Var);
                return bi0.o;
            case 1:
                return ((xn) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((xn) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = 2;
        switch (this.s) {
            case u42.s /* 0 */:
                xn xnVar = new xn(b, ne0Var);
                xnVar.u = obj;
                return xnVar;
            case 1:
                return new xn((y02) this.u, ne0Var, (byte) 1);
            default:
                return new xn((la5) this.u, ne0Var, b);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00bc -> B:39:0x00a6). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    public final java.lang.Object t(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.s
            t45 r1 = defpackage.t45.a
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            bi0 r3 = defpackage.bi0.o
            r4 = 2
            r5 = 0
            r6 = 1
            switch(r0) {
                case 0: goto L8d;
                case 1: goto L49;
                default: goto Le;
            }
        Le:
            java.lang.Object r0 = r9.u
            la5 r0 = (defpackage.la5) r0
            byte r7 = r9.t
            if (r7 == 0) goto L27
            if (r7 == r6) goto L23
            if (r7 != r4) goto L1e
            defpackage.u42.R(r10)
            goto L48
        L1e:
            defpackage.kp.w(r2)
            r1 = r5
            goto L48
        L23:
            defpackage.u42.R(r10)
            goto L33
        L27:
            defpackage.u42.R(r10)
            r9.t = r6
            java.lang.Object r10 = r0.j(r9)
            if (r10 != r3) goto L33
            goto L47
        L33:
            f44 r10 = r0.c
            java.lang.Object r10 = r10.q
            l30 r10 = (defpackage.l30) r10
            uo0 r2 = new uo0
            r5 = 5
            r2.<init>(r0, r5)
            r9.t = r4
            java.lang.Object r9 = r10.b(r2, r9)
            if (r9 != r3) goto L48
        L47:
            r1 = r3
        L48:
            return r1
        L49:
            java.lang.Object r0 = r9.u
            y02 r0 = (defpackage.y02) r0
            byte r7 = r9.t
            if (r7 == 0) goto L62
            if (r7 == r6) goto L5e
            if (r7 != r4) goto L59
            defpackage.u42.R(r10)
            goto L8c
        L59:
            defpackage.kp.w(r2)
            r1 = r5
            goto L8c
        L5e:
            defpackage.u42.R(r10)
            goto L75
        L62:
            defpackage.u42.R(r10)
            ay3 r10 = r0.p
            ya1 r2 = new ya1
            r2.<init>(r10, r6)
            r9.t = r6
            java.lang.Object r10 = defpackage.e44.A(r2, r9)
            if (r10 != r3) goto L75
            goto L8b
        L75:
            jz1 r10 = (defpackage.jz1) r10
            java.util.HashSet r10 = r10.f()
            th0 r2 = r0.f
            v10 r6 = new v10
            r7 = 3
            r6.<init>(r0, r10, r5, r7)
            r9.t = r4
            java.lang.Object r9 = defpackage.kp0.Z(r2, r6, r9)
            if (r9 != r3) goto L8c
        L8b:
            r1 = r3
        L8c:
            return r1
        L8d:
            java.lang.Object r0 = r9.u
            ia1 r0 = (defpackage.ia1) r0
            byte r7 = r9.t
            if (r7 == 0) goto La3
            if (r7 == r6) goto L9f
            if (r7 != r4) goto L9a
            goto La3
        L9a:
            defpackage.kp.w(r2)
            r3 = r5
            goto Lbe
        L9f:
            defpackage.u42.R(r10)
            goto Lb1
        La3:
            defpackage.u42.R(r10)
        La6:
            r9.u = r0
            r9.t = r6
            java.lang.Object r10 = r0.m(r1, r9)
            if (r10 != r3) goto Lb1
            goto Lbe
        Lb1:
            r9.u = r0
            r9.t = r4
            r7 = 900000(0xdbba0, double:4.44659E-318)
            java.lang.Object r10 = defpackage.w70.y(r7, r9)
            if (r10 != r3) goto La6
        Lbe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn(int i, ne0 ne0Var) {
        super(i, ne0Var);
        this.s = (byte) 0;
    }
}
