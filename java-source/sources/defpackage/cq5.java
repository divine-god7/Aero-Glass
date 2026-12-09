package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cq5 implements Iterator {
    public final /* synthetic */ byte o = 1;
    public int p = -1;
    public final /* synthetic */ Object q;

    public /* synthetic */ cq5(lt5 lt5Var) {
        this.q = lt5Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                if (this.p < ((yq5) obj).r()) {
                    break;
                }
                break;
            default:
                if (this.p + 1 < ((lt5) obj).p) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        byte b = this.o;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                yq5 yq5Var = (yq5) obj;
                int i = this.p;
                int r = yq5Var.r();
                int i2 = this.p;
                if (i >= r) {
                    kp.g(ge.h(i2, "Out of bounds index: ", new StringBuilder(String.valueOf(i2).length() + 21)));
                    break;
                } else {
                    this.p = i2 + 1;
                    break;
                }
            default:
                lt5 lt5Var = (lt5) obj;
                if (!hasNext()) {
                    kp.u();
                    break;
                } else {
                    int i3 = this.p + 1;
                    this.p = i3;
                    ge.q(lt5Var.o[i3]);
                    break;
                }
        }
        return null;
    }

    public cq5(yq5 yq5Var) {
        this.q = yq5Var;
    }
}
