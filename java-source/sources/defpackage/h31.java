package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h31 implements g31 {
    public final int o;
    public int p = -1;
    public int q = -1;

    public h31(int i) {
        this.o = i;
    }

    @Override // defpackage.g31
    public final boolean c(CharSequence charSequence, int i, int i2, v35 v35Var) {
        int i3 = this.o;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.p = i;
        this.q = i2;
        return false;
    }

    @Override // defpackage.g31
    public final Object a() {
        return this;
    }
}
