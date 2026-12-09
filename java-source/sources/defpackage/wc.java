package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wc extends TextPaint {
    public aa a;
    public yt4 b;
    public byte c;
    public mf4 d;
    public b80 e;
    public w00 f;
    public ov0 g;
    public rh4 h;
    public ux5 i;

    public final aa a() {
        aa aaVar = this.a;
        if (aaVar != null) {
            return aaVar;
        }
        aa aaVar2 = new aa(this);
        this.a = aaVar2;
        return aaVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (i == this.c) {
            return;
        }
        a().d(i);
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if ((r1 == null ? false : defpackage.rh4.a(r1.a, r5)) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(final defpackage.w00 r4, final long r5, float r7) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto Ld
            r3.g = r0
            r3.f = r0
            r3.h = r0
            r3.setShader(r0)
            return
        Ld:
            boolean r1 = r4 instanceof defpackage.ck4
            if (r1 == 0) goto L1d
            ck4 r4 = (defpackage.ck4) r4
            long r4 = r4.a
            long r4 = defpackage.rh6.b(r7, r4)
            r3.d(r4)
            return
        L1d:
            boolean r1 = r4 instanceof defpackage.kf4
            if (r1 == 0) goto L6d
            w00 r1 = r3.f
            boolean r1 = defpackage.x92.j(r1, r4)
            if (r1 == 0) goto L37
            rh4 r1 = r3.h
            if (r1 != 0) goto L2f
            r1 = 0
            goto L35
        L2f:
            long r1 = r1.a
            boolean r1 = defpackage.rh4.a(r1, r5)
        L35:
            if (r1 != 0) goto L54
        L37:
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 == 0) goto L54
            r3.f = r4
            rh4 r1 = new rh4
            r1.<init>(r5)
            r3.h = r1
            vc r1 = new vc
            r1.<init>()
            ov0 r4 = defpackage.mj4.b(r1)
            r3.g = r4
        L54:
            aa r4 = r3.a()
            ov0 r5 = r3.g
            if (r5 == 0) goto L63
            java.lang.Object r5 = r5.getValue()
            android.graphics.Shader r5 = (android.graphics.Shader) r5
            goto L64
        L63:
            r5 = r0
        L64:
            r4.i(r5)
            r3.e = r0
            defpackage.qm6.b(r3, r7)
            return
        L6d:
            defpackage.kp.r()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc.c(w00, long, float):void");
    }

    public final void d(long j) {
        b80 b80Var = this.e;
        if ((b80Var == null ? false : g45.a(b80Var.a, j)) || j == 16) {
            return;
        }
        this.e = new b80(j);
        setColor(x92.h0(j));
        this.g = null;
        this.f = null;
        this.h = null;
        setShader(null);
    }

    public final void e(ux5 ux5Var) {
        if (ux5Var == null || x92.j(this.i, ux5Var)) {
            return;
        }
        this.i = ux5Var;
        if (ux5Var.equals(b81.k)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(ux5Var instanceof to4)) {
            kp.r();
            return;
        }
        a().m(1);
        to4 to4Var = (to4) ux5Var;
        a().l(to4Var.k);
        aa a = a();
        a.a.setStrokeMiter(to4Var.l);
        a().k(to4Var.n);
        a().j(to4Var.m);
        a().h(null);
    }

    public final void f(mf4 mf4Var) {
        if (mf4Var == null || x92.j(this.d, mf4Var)) {
            return;
        }
        this.d = mf4Var;
        if (mf4Var.equals(mf4.d)) {
            clearShadowLayer();
            return;
        }
        mf4 mf4Var2 = this.d;
        float f = mf4Var2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (mf4Var2.b >> 32)), Float.intBitsToFloat((int) (this.d.b & 4294967295L)), x92.h0(this.d.a));
    }

    public final void g(yt4 yt4Var) {
        if (yt4Var == null || x92.j(this.b, yt4Var)) {
            return;
        }
        this.b = yt4Var;
        int i = yt4Var.a;
        setUnderlineText((i | 1) == i);
        int i2 = this.b.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
