package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p34 extends View {
    public static final int[] t = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] u = new int[0];
    public c55 o;
    public Boolean p;
    public Long q;
    public pc r;
    public la s;

    private final void setRippleState(boolean z) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.r;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.q;
        long longValue = currentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || longValue >= 5) {
            int[] iArr = z ? t : u;
            c55 c55Var = this.o;
            if (c55Var != null) {
                c55Var.setState(iArr);
            }
        } else {
            pc pcVar = new pc(this, (byte) 6);
            this.r = pcVar;
            postDelayed(pcVar, 50L);
        }
        this.q = Long.valueOf(currentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(p34 p34Var) {
        c55 c55Var = p34Var.o;
        if (c55Var != null) {
            c55Var.setState(u);
        }
        p34Var.r = null;
    }

    public final void b(dv3 dv3Var, boolean z, long j, int i, long j2, la laVar) {
        long j3 = dv3Var.a;
        if (this.o == null || !Boolean.valueOf(z).equals(this.p)) {
            c55 c55Var = new c55(z);
            setBackground(c55Var);
            this.o = c55Var;
            this.p = Boolean.valueOf(z);
        }
        c55 c55Var2 = this.o;
        c55Var2.getClass();
        this.s = laVar;
        e(i, j, j2);
        if (z) {
            c55Var2.setHotspot(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (4294967295L & j3)));
        } else {
            c55Var2.setHotspot(c55Var2.getBounds().centerX(), c55Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.s = null;
        pc pcVar = this.r;
        if (pcVar != null) {
            removeCallbacks(pcVar);
            pc pcVar2 = this.r;
            pcVar2.getClass();
            pcVar2.run();
        } else {
            c55 c55Var = this.o;
            if (c55Var != null) {
                c55Var.setState(u);
            }
        }
        c55 c55Var2 = this.o;
        if (c55Var2 == null) {
            return;
        }
        c55Var2.setVisible(false, false);
        unscheduleDrawable(c55Var2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(int i, long j, long j2) {
        c55 c55Var = this.o;
        if (c55Var == null) {
            return;
        }
        if (c55Var.getRadius() != i) {
            c55Var.setRadius(i);
        }
        long b = b80.b(0.1f, j2);
        b80 b80Var = c55Var.p;
        if (!(b80Var == null ? false : g45.a(b80Var.a, b))) {
            c55Var.p = new b80(b);
            c55Var.setColor(ColorStateList.valueOf(x92.h0(b)));
        }
        Rect rect = new Rect(0, 0, b33.W(Float.intBitsToFloat((int) (j >> 32))), b33.W(Float.intBitsToFloat((int) (j & 4294967295L))));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        c55Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        la laVar = this.s;
        if (laVar != null) {
            laVar.a();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
