package defpackage;

import android.graphics.Rect;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qf5 {
    public final oz a;
    public final float b;

    public qf5(Rect rect, float f) {
        this.a = new oz(rect);
        this.b = f;
    }

    public final Rect a() {
        oz ozVar = this.a;
        ozVar.getClass();
        return new Rect(ozVar.a, ozVar.b, ozVar.c, ozVar.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!qf5.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        qf5 qf5Var = (qf5) obj;
        return x92.j(this.a, qf5Var.a) && this.b == qf5Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }

    public qf5(oz ozVar, float f) {
        this.a = ozVar;
        this.b = f;
    }
}
