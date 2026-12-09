package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class do4 extends gr0 implements g01 {
    public final g8 E;
    public final f21 F;
    public RenderNode G;

    public do4(xq4 xq4Var, g8 g8Var, f21 f21Var) {
        this.E = g8Var;
        this.F = f21Var;
        e1(xq4Var);
    }

    public static boolean h1(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int save = canvas.save();
        canvas.rotate(f);
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        boolean z;
        boolean z2;
        float f;
        float f2;
        float f3;
        d40 d40Var = il2Var.o;
        long d = d40Var.d();
        g8 g8Var = this.E;
        g8Var.l(d);
        Canvas b = p5.b(d40Var.p.i());
        g8Var.d.getValue();
        if (rh4.c(d40Var.d())) {
            il2Var.a();
            return;
        }
        boolean isHardwareAccelerated = b.isHardwareAccelerated();
        f21 f21Var = this.F;
        if (!isHardwareAccelerated) {
            EdgeEffect edgeEffect = f21Var.d;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = f21Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = f21Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = f21Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = f21Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = f21Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = f21Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = f21Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            il2Var.a();
            return;
        }
        float D = il2Var.D(30.0f);
        boolean z3 = f21.f(f21Var.d) || f21.g(f21Var.h) || f21.f(f21Var.e) || f21.g(f21Var.i);
        boolean z4 = f21.f(f21Var.f) || f21.g(f21Var.j) || f21.f(f21Var.g) || f21.g(f21Var.k);
        if (z3 && z4) {
            i1().setPosition(0, 0, b.getWidth(), b.getHeight());
        } else if (z3) {
            i1().setPosition(0, 0, (b33.W(D) * 2) + b.getWidth(), b.getHeight());
        } else {
            if (!z4) {
                il2Var.a();
                return;
            }
            i1().setPosition(0, 0, b.getWidth(), (b33.W(D) * 2) + b.getHeight());
        }
        RecordingCanvas beginRecording = i1().beginRecording();
        boolean g = f21.g(f21Var.j);
        li3 li3Var = li3.p;
        if (g) {
            EdgeEffect edgeEffect9 = f21Var.j;
            if (edgeEffect9 == null) {
                edgeEffect9 = f21Var.a(li3Var);
                f21Var.j = edgeEffect9;
            }
            h1(90.0f, edgeEffect9, beginRecording);
            edgeEffect9.finish();
        }
        if (f21.f(f21Var.f)) {
            EdgeEffect c = f21Var.c();
            z2 = h1(270.0f, c, beginRecording);
            if (f21.g(f21Var.f)) {
                z = z4;
                float intBitsToFloat = Float.intBitsToFloat((int) (g8Var.f() & 4294967295L));
                EdgeEffect edgeEffect10 = f21Var.j;
                if (edgeEffect10 == null) {
                    edgeEffect10 = f21Var.a(li3Var);
                    f21Var.j = edgeEffect10;
                }
                wu6.e(edgeEffect10, wu6.c(c), 1.0f - intBitsToFloat);
            } else {
                z = z4;
            }
        } else {
            z = z4;
            z2 = false;
        }
        boolean g2 = f21.g(f21Var.h);
        li3 li3Var2 = li3.o;
        if (g2) {
            EdgeEffect edgeEffect11 = f21Var.h;
            if (edgeEffect11 == null) {
                edgeEffect11 = f21Var.a(li3Var2);
                f21Var.h = edgeEffect11;
            }
            h1(180.0f, edgeEffect11, beginRecording);
            edgeEffect11.finish();
        }
        if (f21.f(f21Var.d)) {
            EdgeEffect e = f21Var.e();
            z2 = h1(0.0f, e, beginRecording) || z2;
            if (f21.g(f21Var.d)) {
                float intBitsToFloat2 = Float.intBitsToFloat((int) (g8Var.f() >> 32));
                EdgeEffect edgeEffect12 = f21Var.h;
                if (edgeEffect12 == null) {
                    edgeEffect12 = f21Var.a(li3Var2);
                    f21Var.h = edgeEffect12;
                }
                wu6.e(edgeEffect12, wu6.c(e), intBitsToFloat2);
            }
        }
        if (f21.g(f21Var.k)) {
            EdgeEffect edgeEffect13 = f21Var.k;
            if (edgeEffect13 == null) {
                edgeEffect13 = f21Var.a(li3Var);
                f21Var.k = edgeEffect13;
            }
            h1(270.0f, edgeEffect13, beginRecording);
            edgeEffect13.finish();
        }
        if (f21.f(f21Var.g)) {
            EdgeEffect d2 = f21Var.d();
            z2 = h1(90.0f, d2, beginRecording) || z2;
            if (f21.g(f21Var.g)) {
                float intBitsToFloat3 = Float.intBitsToFloat((int) (g8Var.f() & 4294967295L));
                EdgeEffect edgeEffect14 = f21Var.k;
                if (edgeEffect14 == null) {
                    edgeEffect14 = f21Var.a(li3Var);
                    f21Var.k = edgeEffect14;
                }
                wu6.e(edgeEffect14, wu6.c(d2), intBitsToFloat3);
            }
        }
        if (f21.g(f21Var.i)) {
            EdgeEffect edgeEffect15 = f21Var.i;
            if (edgeEffect15 == null) {
                edgeEffect15 = f21Var.a(li3Var2);
                f21Var.i = edgeEffect15;
            }
            f = 0.0f;
            h1(0.0f, edgeEffect15, beginRecording);
            edgeEffect15.finish();
        } else {
            f = 0.0f;
        }
        if (f21.f(f21Var.e)) {
            EdgeEffect b2 = f21Var.b();
            boolean z5 = h1(180.0f, b2, beginRecording) || z2;
            if (f21.g(f21Var.e)) {
                float intBitsToFloat4 = Float.intBitsToFloat((int) (g8Var.f() >> 32));
                EdgeEffect edgeEffect16 = f21Var.i;
                if (edgeEffect16 == null) {
                    edgeEffect16 = f21Var.a(li3Var2);
                    f21Var.i = edgeEffect16;
                }
                wu6.e(edgeEffect16, wu6.c(b2), 1.0f - intBitsToFloat4);
            }
            z2 = z5;
        }
        if (z2) {
            g8Var.g();
        }
        float f4 = z ? f : D;
        if (z3) {
            D = f;
        }
        pk2 layoutDirection = il2Var.getLayoutDirection();
        o5 o5Var = new o5();
        o5Var.a = beginRecording;
        long d3 = d40Var.d();
        tu0 k = d40Var.p.k();
        pk2 p = d40Var.p.p();
        b40 i = d40Var.p.i();
        long t = d40Var.p.t();
        sk skVar = d40Var.p;
        tt1 tt1Var = (tt1) skVar.p;
        skVar.B(il2Var);
        skVar.C(layoutDirection);
        skVar.A(o5Var);
        skVar.D(d3);
        skVar.p = null;
        o5Var.o();
        try {
            ((m04) d40Var.p.o).s(f4, D);
            try {
                il2Var.a();
                o5Var.l();
                sk skVar2 = d40Var.p;
                skVar2.B(k);
                skVar2.C(p);
                skVar2.A(i);
                skVar2.D(t);
                skVar2.p = tt1Var;
                i1().endRecording();
                int save = b.save();
                b.translate(f2, f3);
                b.drawRenderNode(i1());
                b.restoreToCount(save);
            } finally {
                ((m04) d40Var.p.o).s(-f4, -D);
            }
        } catch (Throwable th) {
            o5Var.l();
            sk skVar3 = d40Var.p;
            skVar3.B(k);
            skVar3.C(p);
            skVar3.A(i);
            skVar3.D(t);
            skVar3.p = tt1Var;
            throw th;
        }
    }

    public final RenderNode i1() {
        RenderNode renderNode = this.G;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.G = renderNode2;
        return renderNode2;
    }
}
