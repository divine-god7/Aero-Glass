package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e87 extends fp6 {
    public Object[] a;
    public int b;

    @Override // defpackage.fp6
    public final int b() {
        return this.b;
    }

    @Override // defpackage.fp6
    public final fo5 c(int i) {
        if (i < this.b) {
            return (fo5) this.a[i + i];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.fp6
    public final Object d(int i) {
        if (i < this.b) {
            return this.a[i + i + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.fp6
    public final Object e(fo5 fo5Var) {
        int g = g(fo5Var);
        if (g == -1) {
            return null;
        }
        return fo5Var.b.cast(this.a[g + g + 1]);
    }

    public final void f(fo5 fo5Var, Object obj) {
        int g;
        if (!fo5Var.c && (g = g(fo5Var)) != -1) {
            this.a[g + g + 1] = obj;
            return;
        }
        int i = this.b + 1;
        Object[] objArr = this.a;
        int length = objArr.length;
        if (i + i > length) {
            objArr = Arrays.copyOf(objArr, length + length);
            this.a = objArr;
        }
        int i2 = this.b;
        int i3 = i2 + i2;
        objArr[i3] = fo5Var;
        objArr[i3 + 1] = obj;
        this.b = i2 + 1;
    }

    public final int g(fo5 fo5Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.a[i + i].equals(fo5Var)) {
                return i;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i = 0; i < this.b; i++) {
            sb.append(" '");
            sb.append(c(i));
            sb.append("': ");
            sb.append(d(i));
        }
        sb.append(" }");
        return sb.toString();
    }
}
