package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pw5 implements Iterator {
    public final /* synthetic */ byte o;
    public int p = 0;
    public final /* synthetic */ ww5 q;

    public /* synthetic */ pw5(ww5 ww5Var, byte b) {
        this.o = b;
        this.q = ww5Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        ww5 ww5Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                if (this.p < ww5Var.o.length()) {
                    break;
                }
                break;
            default:
                if (this.p < ww5Var.o.length()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        byte b = this.o;
        ww5 ww5Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                String str = ww5Var.o;
                int i = this.p;
                if (i >= str.length()) {
                    kp.u();
                    break;
                } else {
                    this.p = i + 1;
                    break;
                }
            default:
                String str2 = ww5Var.o;
                int i2 = this.p;
                if (i2 >= str2.length()) {
                    kp.u();
                    break;
                } else {
                    this.p = i2 + 1;
                    break;
                }
        }
        return null;
    }
}
