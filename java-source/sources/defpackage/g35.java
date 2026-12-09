package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g35 extends rq4 implements pg1 {
    public final /* synthetic */ h35 A;
    public final /* synthetic */ l15 B;
    public kc3[] s;
    public h35 t;
    public l15 u;
    public int v;
    public int w;
    public int x;
    public byte y;
    public final /* synthetic */ kc3[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g35(kc3[] kc3VarArr, h35 h35Var, l15 l15Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.z = kc3VarArr;
        this.A = h35Var;
        this.B = l15Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((g35) r((ne0) obj2, (j15) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new g35(this.z, this.A, this.B, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r7.c(r6, r12, r11) == r10) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0072 -> B:10:0x0073). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.y
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto Lb
            if (r0 != r2) goto L1b
        Lb:
            int r0 = r11.x
            int r4 = r11.w
            int r5 = r11.v
            l15 r6 = r11.u
            h35 r7 = r11.t
            kc3[] r8 = r11.s
            defpackage.u42.R(r12)
            goto L57
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r11)
            return r1
        L21:
            defpackage.u42.R(r12)
            kc3[] r12 = r11.z
            int r0 = r12.length
            r4 = 0
            h35 r5 = r11.A
            l15 r6 = r11.B
            r8 = r12
            r12 = r4
            r7 = r5
        L2f:
            if (r4 >= r0) goto L75
            r5 = r8[r4]
            int r9 = r12 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L72
            bi0 r10 = defpackage.bi0.o
            if (r5 == r3) goto L5d
            if (r5 != r2) goto L59
            r11.s = r8
            r11.t = r7
            r11.u = r6
            r11.v = r9
            r11.w = r4
            r11.x = r0
            r11.y = r2
            java.lang.Object r12 = r7.d(r6, r12, r11)
            if (r12 != r10) goto L56
            goto L71
        L56:
            r5 = r9
        L57:
            r12 = r5
            goto L73
        L59:
            defpackage.kp.r()
            return r1
        L5d:
            r11.s = r8
            r11.t = r7
            r11.u = r6
            r11.v = r9
            r11.w = r4
            r11.x = r0
            r11.y = r3
            java.lang.Object r12 = r7.c(r6, r12, r11)
            if (r12 != r10) goto L56
        L71:
            return r10
        L72:
            r12 = r9
        L73:
            int r4 = r4 + r3
            goto L2f
        L75:
            t45 r11 = defpackage.t45.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g35.t(java.lang.Object):java.lang.Object");
    }
}
