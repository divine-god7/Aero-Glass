package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x52 {
    public Object[] a;
    public int b;
    public boolean c;

    public x52(int i) {
        er6.a(i, "initialCapacity");
        this.a = new Object[i];
        this.b = 0;
    }

    public static int c(int i, int i2) {
        if (i2 < 0) {
            kp.q("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            i3 = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        return i3;
    }

    public final void a(Object obj) {
        obj.getClass();
        Object[] objArr = this.a;
        int c = c(objArr.length, this.b + 1);
        if (c > objArr.length || this.c) {
            this.a = Arrays.copyOf(this.a, c);
            this.c = false;
        }
        Object[] objArr2 = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr2[i] = obj;
    }

    public final rz3 b() {
        rz3 rz3Var;
        Object[] objArr = this.a;
        int i = this.b;
        n93 n93Var = n93.o;
        if (i == 0) {
            rz3Var = y52.r(n93Var);
        } else {
            l82.b(i, objArr);
            Arrays.sort(objArr, 0, i, n93Var);
            int i2 = 1;
            for (int i3 = 1; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (n93Var.compare(obj, objArr[i2 - 1]) != 0) {
                    objArr[i2] = obj;
                    i2++;
                }
            }
            Arrays.fill(objArr, i2, i, (Object) null);
            if (i2 < objArr.length / 2) {
                objArr = Arrays.copyOf(objArr, i2);
            }
            rz3Var = new rz3(t52.l(i2, objArr), n93Var);
        }
        this.b = rz3Var.u.size();
        this.c = true;
        return rz3Var;
    }
}
