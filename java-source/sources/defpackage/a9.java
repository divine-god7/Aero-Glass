package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a9 implements l63 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public a9(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = new Object[8];
                this.b = 0;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a3  */
    /* JADX WARN: Type inference failed for: r7v9, types: [dm3] */
    @Override // defpackage.l63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.j33 c(defpackage.k33 r25, java.util.List r26, long r27) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a9.c(k33, java.util.List, long):j33");
    }

    public pz3 f() {
        return g(true);
    }

    public pz3 g(boolean z) {
        u52 u52Var;
        u52 u52Var2;
        if (z && (u52Var2 = (u52) this.d) != null) {
            throw u52Var2.a();
        }
        pz3 b = pz3.b(this.b, (Object[]) this.c, this);
        if (!z || (u52Var = (u52) this.d) == null) {
            return b;
        }
        throw u52Var.a();
    }

    public List h() {
        return (ArrayList) this.c;
    }

    public String i() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof yb4) {
                yb4 yb4Var = (yb4) obj;
                boolean j = x92.j(yb4Var.c(), uo4.c);
                int[] iArr = (int[]) this.d;
                if (!j) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(yb4Var.e(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != y57.u) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public int j() {
        return this.b;
    }

    public void k(Object obj, Object obj2) {
        int i = (this.b + 1) * 2;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            objArr = Arrays.copyOf(objArr, x52.c(objArr.length, i));
            this.c = objArr;
        }
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
        int i2 = this.b;
        int i3 = i2 * 2;
        objArr[i3] = obj;
        objArr[i3 + 1] = obj2;
        this.b = i2 + 1;
    }

    public void l(pz3 pz3Var) {
        Set entrySet = pz3Var.entrySet();
        int size = (entrySet.size() + this.b) * 2;
        Object[] objArr = (Object[]) this.c;
        if (size > objArr.length) {
            this.c = Arrays.copyOf(objArr, x52.c(objArr.length, size));
        }
        z45 it = ((mz3) entrySet).iterator();
        while (true) {
            n52 n52Var = (n52) it;
            if (!n52Var.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) n52Var.next();
            k(entry.getKey(), entry.getValue());
        }
    }

    public void m(String str, j61 j61Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            if (i2 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int highestOneBit = Integer.highestOneBit(i2 - 1);
                i3 = highestOneBit + highestOneBit;
            }
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            objArr = Arrays.copyOf(objArr, i3);
            this.c = objArr;
        }
        int i4 = this.b;
        int i5 = i4 + i4;
        objArr[i5] = str;
        objArr[i5 + 1] = j61Var;
        this.b = i4 + 1;
    }

    public String toString() {
        switch (this.a) {
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return i();
            default:
                return super.toString();
        }
    }

    public a9(bv2 bv2Var, int i, bz3 bz3Var) {
        this.a = (byte) 4;
        this.c = bv2Var;
        this.b = i;
        this.d = bz3Var;
    }

    public a9(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.a = (byte) 0;
        this.c = arrayList;
        this.b = i;
        this.d = motionEvent;
        if (arrayList.isEmpty()) {
            kp.q("changes cannot be empty");
            throw null;
        }
    }

    public a9(x75 x75Var) {
        this.a = (byte) 1;
        this.c = x75Var;
    }

    public a9(int i) {
        this.a = (byte) 2;
        this.c = new Object[i * 2];
        this.b = 0;
    }
}
