package defpackage;

import android.graphics.RenderEffect;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qy extends s04 {
    public final float b;
    public final float c;
    public final int d;

    public qy(float f, float f2, int i) {
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // defpackage.s04
    public final RenderEffect a() {
        RenderEffect createBlurEffect;
        RenderEffect createOffsetEffect;
        float f = this.b;
        float f2 = this.c;
        if (f == 0.0f && f2 == 0.0f) {
            createOffsetEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
            return createOffsetEffect;
        }
        createBlurEffect = RenderEffect.createBlurEffect(f, f2, n63.Q(this.d));
        return createBlurEffect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qy)) {
            return false;
        }
        qy qyVar = (qy) obj;
        return this.b == qyVar.b && this.c == qyVar.c && this.d == qyVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ge.c(this.c, Float.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return ru3.q(ru3.r("BlurEffect(renderEffect=null, radiusX=", this.b, ", radiusY=", this.c, ", edgeTreatment="), lo4.f(this.d), ")");
    }
}
