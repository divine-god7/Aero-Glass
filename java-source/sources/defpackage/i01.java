package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i01 extends CharacterStyle implements UpdateAppearance {
    public final ux5 o;

    public i01(ux5 ux5Var) {
        this.o = ux5Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            b81 b81Var = b81.k;
            ux5 ux5Var = this.o;
            if (x92.j(ux5Var, b81Var)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(ux5Var instanceof to4)) {
                g24.c();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            to4 to4Var = (to4) ux5Var;
            textPaint.setStrokeWidth(to4Var.k);
            textPaint.setStrokeMiter(to4Var.l);
            int i = to4Var.n;
            textPaint.setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 1 ? Paint.Join.ROUND : i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER);
            int i2 = to4Var.m;
            textPaint.setStrokeCap(i2 == 0 ? Paint.Cap.BUTT : i2 == 1 ? Paint.Cap.ROUND : i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
            textPaint.setPathEffect(null);
        }
    }
}
