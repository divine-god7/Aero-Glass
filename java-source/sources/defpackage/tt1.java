package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class tt1 {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public RectF B;
    public final xt1 a;
    public Outline f;
    public float j;
    public n63 k;
    public ha l;
    public ha m;
    public boolean n;
    public d40 o;
    public aa p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public int v;
    public int w;
    public int x;
    public int y;
    public long z;
    public tu0 b = ux5.c;
    public pk2 c = pk2.o;
    public bg1 d = sf.t;
    public final fo e = new fo(this, 1);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final h60 r = new h60();

    static {
        x92.j(Build.FINGERPRINT, "robolectric");
    }

    public tt1(xt1 xt1Var) {
        this.a = xt1Var;
        xt1Var.v = false;
        xt1Var.a();
        this.t = 0L;
        this.u = 0L;
        this.z = 9205357640488583168L;
    }

    public final void a() {
        xt1 xt1Var = this.a;
        RenderNode renderNode = xt1Var.c;
        if (this.g) {
            boolean z = this.A;
            if (z || xt1Var.o > 0.0f) {
                ha haVar = this.l;
                if (haVar != null) {
                    RectF rectF = this.B;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.B = rectF;
                    }
                    boolean z2 = haVar instanceof ha;
                    if (!z2) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    Path path = haVar.a;
                    path.computeBounds(rectF, false);
                    Outline outline = this.f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f = outline;
                    }
                    if (Build.VERSION.SDK_INT >= 30) {
                        if (!z2) {
                            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                        }
                        outline.setPath(path);
                    } else {
                        if (!z2) {
                            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                        }
                        outline.setConvexPath(path);
                    }
                    outline.offset(this.v, this.w);
                    this.n = !outline.canClip();
                    this.l = haVar;
                    outline.setAlpha(xt1Var.h);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    renderNode.setOutline(outline);
                    xt1Var.g = true;
                    xt1Var.a();
                    if (this.n && this.A) {
                        xt1Var.v = false;
                        xt1Var.a();
                        renderNode.discardDisplayList();
                    } else {
                        xt1Var.v = this.A;
                        xt1Var.a();
                    }
                } else {
                    xt1Var.v = z;
                    xt1Var.a();
                    Outline outline2 = this.f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f = outline2;
                    }
                    Outline outline3 = outline2;
                    long j0 = x92.j0(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != 9205357640488583168L) {
                        j0 = j2;
                    }
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    int i3 = (int) (j0 >> 32);
                    int i4 = (int) (j0 & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), this.j);
                    outline3.setAlpha(xt1Var.h);
                    Math.round(Float.intBitsToFloat(i3));
                    Math.round(Float.intBitsToFloat(i4));
                    renderNode.setOutline(outline3);
                    xt1Var.g = true;
                    xt1Var.a();
                }
            } else {
                xt1Var.v = false;
                xt1Var.a();
                renderNode.setOutline(null);
                xt1Var.g = false;
                xt1Var.a();
            }
        }
        this.g = false;
    }

    public final void b() {
        if (this.s && this.q == 0) {
            h60 h60Var = this.r;
            tt1 tt1Var = (tt1) h60Var.b;
            if (tt1Var != null) {
                tt1Var.q--;
                tt1Var.b();
                h60Var.b = null;
            }
            r83 r83Var = (r83) h60Var.d;
            if (r83Var != null) {
                Object[] objArr = r83Var.b;
                long[] jArr = r83Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    r11.q--;
                                    ((tt1) objArr[(i << 3) + i3]).b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                r83Var.b();
            }
            this.a.c.discardDisplayList();
        }
    }

    public final void c(h01 h01Var) {
        h60 h60Var = this.r;
        h60Var.c = (tt1) h60Var.b;
        r83 r83Var = (r83) h60Var.d;
        if (r83Var != null && r83Var.h()) {
            r83 r83Var2 = (r83) h60Var.e;
            if (r83Var2 == null) {
                r83 r83Var3 = v64.a;
                r83Var2 = new r83();
                h60Var.e = r83Var2;
            }
            r83Var2.j(r83Var);
            r83Var.b();
        }
        h60Var.a = true;
        this.d.k(h01Var);
        h60Var.a = false;
        tt1 tt1Var = (tt1) h60Var.c;
        if (tt1Var != null) {
            tt1Var.q--;
            tt1Var.b();
        }
        r83 r83Var4 = (r83) h60Var.e;
        if (r83Var4 == null || !r83Var4.h()) {
            return;
        }
        Object[] objArr = r83Var4.b;
        long[] jArr = r83Var4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            r9.q--;
                            ((tt1) objArr[(i << 3) + i3]).b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        r83Var4.b();
    }

    public final n63 d() {
        n63 oi3Var;
        n63 n63Var = this.k;
        ha haVar = this.l;
        if (n63Var != null) {
            return n63Var;
        }
        if (haVar != null) {
            ni3 ni3Var = new ni3(haVar);
            this.k = ni3Var;
            return ni3Var;
        }
        long j0 = x92.j0(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            j0 = j2;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j0 >> 32)) + intBitsToFloat;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j0 & 4294967295L)) + intBitsToFloat2;
        if (this.j > 0.0f) {
            oi3Var = new pi3(b33.l(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4, (Float.floatToRawIntBits(r0) << 32) | (4294967295L & Float.floatToRawIntBits(r0))));
        } else {
            oi3Var = new oi3(new vy3(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4));
        }
        this.k = oi3Var;
        return oi3Var;
    }

    public final void e(tu0 tu0Var, pk2 pk2Var, long j, bg1 bg1Var) {
        if (!b92.a(this.u, j)) {
            this.u = j;
            h(this.t, j);
            if (this.i == 9205357640488583168L) {
                this.g = true;
                a();
            }
        }
        this.b = tu0Var;
        this.c = pk2Var;
        this.d = bg1Var;
        f();
    }

    public final void f() {
        tu0 tu0Var = this.b;
        pk2 pk2Var = this.c;
        xt1 xt1Var = this.a;
        d40 d40Var = xt1Var.b;
        RenderNode renderNode = xt1Var.c;
        RecordingCanvas beginRecording = renderNode.beginRecording();
        float f = xt1Var.w;
        float f2 = xt1Var.x;
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        try {
            e40 e40Var = xt1Var.a;
            o5 o5Var = e40Var.a;
            Canvas canvas = o5Var.a;
            o5Var.a = beginRecording;
            sk skVar = d40Var.p;
            skVar.B(tu0Var);
            skVar.C(pk2Var);
            skVar.p = this;
            skVar.D(xt1Var.d);
            skVar.A(o5Var);
            float f3 = xt1Var.w;
            fo foVar = this.e;
            if (f3 <= 0.0f && xt1Var.x <= 0.0f) {
                foVar.k(d40Var);
                e40Var.a.a = canvas;
                renderNode.endRecording();
            }
            int i = (int) (floatToRawIntBits >> 32);
            int i2 = (int) (floatToRawIntBits & 4294967295L);
            o5Var.h(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
            foVar.k(d40Var);
            o5Var.h(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            e40Var.a.a = canvas;
            renderNode.endRecording();
        } catch (Throwable th) {
            renderNode.endRecording();
            throw th;
        }
    }

    public final void g(long j) {
        if (qc3.c(this.z, j)) {
            return;
        }
        this.z = j;
        xt1 xt1Var = this.a;
        xt1Var.j = j;
        xt1Var.d();
    }

    public final void h(long j, long j2) {
        xt1 xt1Var = this.a;
        RenderNode renderNode = xt1Var.c;
        xt1Var.C = (int) (j >> 32);
        xt1Var.D = (int) (j & 4294967295L);
        boolean a = rh4.a(xt1Var.d, x92.j0(j2));
        xt1Var.d = x92.j0(j2);
        xt1Var.e();
        if (a || !qc3.c(xt1Var.j, 9205357640488583168L)) {
            return;
        }
        renderNode.setPivotX((((int) (j2 >> 32)) / 2.0f) + xt1Var.w);
        renderNode.setPivotY((((int) (j2 & 4294967295L)) / 2.0f) + xt1Var.x);
    }

    public final void i(s04 s04Var) {
        xt1 xt1Var = this.a;
        if (x92.j(xt1Var.E, s04Var)) {
            return;
        }
        xt1Var.E = s04Var;
        if (Build.VERSION.SDK_INT >= 31) {
            t16.a(xt1Var.c, s04Var);
        }
    }

    public final void j(long j, long j2, float f) {
        float f2 = this.v;
        float f3 = this.w;
        long f4 = qc3.f(j, (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
        if (qc3.c(this.h, f4) && rh4.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = f4;
        this.i = j2;
        this.j = f;
        a();
    }
}
