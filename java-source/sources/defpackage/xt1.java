package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xt1 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public s04 E;
    public int F;
    public final e40 a;
    public final d40 b;
    public final RenderNode c;
    public long d;
    public Paint e;
    public Matrix f;
    public boolean g;
    public float h;
    public byte i;
    public long j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public long p;
    public long q;
    public float r;
    public float s;
    public float t;
    public float u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public int z;

    public xt1() {
        e40 e40Var = new e40();
        d40 d40Var = new d40();
        this.a = e40Var;
        this.b = d40Var;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.c = renderNode;
        this.d = 0L;
        renderNode.setClipToBounds(false);
        b(renderNode, 0);
        this.h = 1.0f;
        this.i = (byte) 3;
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        long j = b80.b;
        this.p = j;
        this.q = j;
        this.u = 8.0f;
        this.F = 0;
    }

    public final void a() {
        boolean z = this.v;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        boolean z4 = this.A;
        RenderNode renderNode = this.c;
        if (z3 != z4) {
            this.A = z3;
            renderNode.setClipToBounds(z3);
        }
        if (z2 != this.B) {
            this.B = z2;
            renderNode.setClipToOutline(z2);
        }
    }

    public final void b(RenderNode renderNode, int i) {
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, this.e);
            renderNode.setHasOverlappingRendering(true);
            return;
        }
        Paint paint = this.e;
        if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void c() {
        int i = this.F;
        RenderNode renderNode = this.c;
        if (i != 1 && this.i == 3 && this.E == null) {
            b(renderNode, i);
        } else {
            b(renderNode, 1);
        }
    }

    public final void d() {
        long j = this.j;
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.c;
        if (j2 == 9205357640488583168L) {
            renderNode.setPivotX((Float.intBitsToFloat((int) (this.d >> 32)) / 2.0f) + this.w);
            renderNode.setPivotY((Float.intBitsToFloat((int) (this.d & 4294967295L)) / 2.0f) + this.x);
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)) + this.w);
            renderNode.setPivotY(Float.intBitsToFloat((int) (this.j & 4294967295L)) + this.x);
        }
    }

    public final void e() {
        int i = this.C;
        this.c.setPosition(i - this.w, this.D - this.x, i + ((int) Float.intBitsToFloat((int) (this.d >> 32))) + this.y, this.D + ((int) Float.intBitsToFloat((int) (this.d & 4294967295L))) + this.z);
    }
}
