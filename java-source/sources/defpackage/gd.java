package defpackage;

import android.view.Choreographer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gd extends rq4 implements pg1 {
    public final /* synthetic */ byte s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd() {
        super(2, null);
        this.s = (byte) 0;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((gd) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                ((gd) r((ne0) obj2, (a84) obj)).t(t45Var);
                return t45Var;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new gd(2, ne0Var, (byte) 0);
            default:
                return new gd(2, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                u42.R(obj);
                return Choreographer.getInstance();
            default:
                u42.R(obj);
                return t45.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }
}
