package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class er3 extends ReplacementSpan {
    public Paint.FontMetricsInt o;
    public boolean p;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.o;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        x92.g0("fontMetrics");
        throw null;
    }

    public final int b() {
        if (this.p) {
            return 0;
        }
        i72.b("PlaceholderSpan is not laid out yet.");
        return 0;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.p = true;
        paint.getTextSize();
        this.o = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            i72.a("Invalid fontMetrics: line height can not be negative.");
        }
        throw null;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
