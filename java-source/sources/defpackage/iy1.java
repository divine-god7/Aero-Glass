package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iy1 extends rq4 implements bg1 {
    public byte s;
    public final /* synthetic */ po3 t;
    public final /* synthetic */ y4 u;
    public final /* synthetic */ kb5 v;
    public final /* synthetic */ la5 w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ Context y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy1(po3 po3Var, y4 y4Var, kb5 kb5Var, la5 la5Var, boolean z, Context context, ne0 ne0Var) {
        super(1, ne0Var);
        this.t = po3Var;
        this.u = y4Var;
        this.v = kb5Var;
        this.w = la5Var;
        this.x = z;
        this.y = context;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        boolean z = this.x;
        Context context = this.y;
        return new iy1(this.t, this.u, this.v, this.w, z, context, (ne0) obj).t(t45.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r13 == r10) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00bf, code lost:
    
        if (r13 == r10) goto L21;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.s
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L1a
            if (r0 == r3) goto L16
            if (r0 != r2) goto L10
            defpackage.u42.R(r13)
            goto Lc2
        L10:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r12)
            return r1
        L16:
            defpackage.u42.R(r13)
            goto L77
        L1a:
            defpackage.u42.R(r13)
            po3 r13 = r12.t
            boolean r0 = r13 instanceof defpackage.no3
            la5 r5 = r12.w
            java.lang.String r4 = "target"
            java.lang.String r6 = "source"
            java.lang.String r7 = "wallpaper_set"
            y4 r8 = r12.u
            r9 = r8
            kb5 r8 = r12.v
            bi0 r10 = defpackage.bi0.o
            if (r0 == 0) goto L7a
            no3 r13 = (defpackage.no3) r13
            d20 r13 = r13.a
            java.lang.String r0 = r13.name()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            r0.getClass()
            fa5 r1 = defpackage.qy1.G(r8)
            s13 r2 = new s13
            r2.<init>()
            java.lang.String r11 = "bundled"
            r2.put(r6, r11)
            java.lang.String r6 = "wallpaper"
            r2.put(r6, r0)
            java.lang.String r0 = r1.o
            r2.put(r4, r0)
            s13 r0 = r2.b()
            c5 r1 = new c5
            r1.<init>(r7, r0)
            r9.a(r1)
            r12.s = r3
            hx2 r0 = new hx2
            boolean r1 = r12.x
            r0.<init>(r5, r13, r8, r1)
            java.lang.Object r13 = r5.g(r0, r12)
            if (r13 != r10) goto L77
            goto Lc1
        L77:
            pa5 r13 = (defpackage.pa5) r13
            return r13
        L7a:
            boolean r0 = r13 instanceof defpackage.oo3
            if (r0 == 0) goto Lc5
            fa5 r0 = defpackage.qy1.G(r8)
            s13 r1 = new s13
            r1.<init>()
            java.lang.String r3 = "photo"
            r1.put(r6, r3)
            java.lang.String r0 = r0.o
            r1.put(r4, r0)
            s13 r0 = r1.b()
            c5 r1 = new c5
            r1.<init>(r7, r0)
            r9.a(r1)
            android.content.Context r0 = r12.y
            android.content.ContentResolver r0 = r0.getContentResolver()
            r0.getClass()
            oo3 r13 = (defpackage.oo3) r13
            android.net.Uri r1 = r13.a
            qa0 r6 = new qa0
            r3 = 7
            r6.<init>(r0, r1, r3)
            o95 r7 = r13.b
            r12.s = r2
            ha5 r4 = new ha5
            boolean r9 = r12.x
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r13 = r5.g(r4, r12)
            if (r13 != r10) goto Lc2
        Lc1:
            return r10
        Lc2:
            pa5 r13 = (defpackage.pa5) r13
            return r13
        Lc5:
            defpackage.g24.c()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy1.t(java.lang.Object):java.lang.Object");
    }
}
