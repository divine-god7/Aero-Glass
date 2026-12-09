package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class w40 implements bh1 {
    public final rh0 o;
    public final int p;
    public final b10 q;

    public w40(rh0 rh0Var, int i, b10 b10Var) {
        this.o = rh0Var;
        this.p = i;
        this.q = b10Var;
    }

    @Override // defpackage.bh1
    public final ha1 a(rh0 rh0Var, int i, b10 b10Var) {
        rh0 rh0Var2 = this.o;
        rh0 l = rh0Var.l(rh0Var2);
        b10 b10Var2 = b10.o;
        b10 b10Var3 = this.q;
        int i2 = this.p;
        if (b10Var == b10Var2) {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            b10Var = b10Var3;
        }
        return (x92.j(l, rh0Var2) && i == i2 && b10Var == b10Var3) ? this : e(l, i, b10Var);
    }

    @Override // defpackage.ha1
    public Object b(ia1 ia1Var, ne0 ne0Var) {
        Object o = n63.o(new s4((Object) ia1Var, (Object) this, (ne0) null, (byte) 1), ne0Var);
        return o == bi0.o ? o : t45.a;
    }

    public abstract Object d(zv3 zv3Var, ne0 ne0Var);

    public abstract w40 e(rh0 rh0Var, int i, b10 b10Var);

    public ha1 f() {
        return null;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        p31 p31Var = p31.o;
        rh0 rh0Var = this.o;
        if (rh0Var != p31Var) {
            arrayList.add("context=" + rh0Var);
        }
        int i = this.p;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        b10 b10Var = b10.o;
        b10 b10Var2 = this.q;
        if (b10Var2 != b10Var) {
            arrayList.add("onBufferOverflow=" + b10Var2);
        }
        return getClass().getSimpleName() + '[' + v70.A0(arrayList, ", ", null, null, null, 62) + ']';
    }
}
