package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ip5 implements Iterator {
    public int o;
    public int p;
    public int q;
    public final /* synthetic */ zv5 r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ zv5 t;

    public ip5(zv5 zv5Var, byte b) {
        this.s = b;
        this.t = zv5Var;
        this.r = zv5Var;
        this.o = zv5Var.s;
        this.p = zv5Var.isEmpty() ? -1 : 0;
        this.q = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.p >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        zv5 zv5Var = this.r;
        if (zv5Var.s != this.o) {
            kp.d();
            return null;
        }
        if (!hasNext()) {
            kp.u();
            return null;
        }
        int i = this.p;
        this.q = i;
        byte b = this.s;
        zv5 zv5Var2 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                Object[] objArr = zv5Var2.q;
                objArr.getClass();
                obj = objArr[i];
                break;
            case 1:
                obj = new mu5(zv5Var2, i);
                break;
            default:
                Object[] objArr2 = zv5Var2.r;
                objArr2.getClass();
                obj = objArr2[i];
                break;
        }
        int i2 = this.p + 1;
        if (i2 >= zv5Var.t) {
            i2 = -1;
        }
        this.p = i2;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zv5 zv5Var = this.r;
        int i = zv5Var.s;
        int i2 = this.o;
        if (i != i2) {
            kp.d();
            return;
        }
        int i3 = this.q;
        if (!(i3 >= 0)) {
            kp.w("no calls to next() since the last call to remove()");
            return;
        }
        this.o = i2 + 32;
        Object[] objArr = zv5Var.q;
        objArr.getClass();
        zv5Var.remove(objArr[i3]);
        this.p--;
        this.q = -1;
    }
}
