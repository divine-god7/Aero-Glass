package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lf4 extends CharacterStyle implements UpdateAppearance {
    public final kf4 o;
    public final float p;
    public final tm3 q = ux5.x(new rh4(9205357640488583168L));
    public final ov0 r = mj4.b(new vf3(this, (byte) 9));

    public lf4(kf4 kf4Var, float f) {
        this.o = kf4Var;
        this.p = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        qm6.b(textPaint, this.p);
        textPaint.setShader((Shader) this.r.getValue());
    }
}
