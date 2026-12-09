package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qo5 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public final Object f;
    public Object g;

    public qo5(pp5 pp5Var, Object[] objArr, StringBuilder sb) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = -1;
        lp6.b(pp5Var, "context");
        this.e = pp5Var;
        this.d = 0;
        this.f = objArr;
        this.g = sb;
    }

    public static void f(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(xo5.a(obj));
        sb.append(']');
    }

    public void a() {
        if (this.c == 0) {
            return;
        }
        HashMap hashMap = ((r77) this.g).d;
        int[] iArr = (int[]) this.e;
        r77 r77Var = (r77) hashMap.get(Integer.valueOf(iArr[this.b]));
        while (true) {
            int i = (r77Var.b - r77Var.a) + 1;
            int i2 = this.c;
            if (i > i2) {
                return;
            }
            int i3 = this.b + i;
            this.b = i3;
            this.g = r77Var;
            int i4 = i2 - i;
            this.c = i4;
            if (i4 > 0) {
                r77Var = (r77) r77Var.d.get(Integer.valueOf(iArr[i3]));
            }
        }
    }

    public void b() {
        r77 r77Var = ((r77) this.g).c;
        if (r77Var != null) {
            this.g = r77Var;
        } else {
            this.g = (r77) this.f;
            int i = this.c;
            if (i > 0) {
                this.c = i - 1;
            }
            if (this.d > 0) {
                this.b++;
            }
        }
        a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if ((r8 instanceof java.math.BigDecimal) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003f, code lost:
    
        if ((r8 instanceof java.math.BigInteger) == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(java.lang.Object r8, defpackage.uo5 r9, defpackage.vo5 r10) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo5.c(java.lang.Object, uo5, vo5):void");
    }

    public void d(r77 r77Var, StringBuilder sb) {
        for (r77 r77Var2 : r77Var.d.values()) {
            sb.append("  ");
            sb.append(r77Var);
            sb.append(" -> ");
            sb.append(r77Var2);
            sb.append(" [label=\"");
            int[] iArr = (int[]) this.e;
            sb.append(Arrays.toString(Arrays.copyOfRange(iArr, r77Var2.a, Math.min(iArr.length, r77Var2.b + 1))));
            sb.append("\"]\n");
            d(r77Var2, sb);
        }
    }

    public boolean e(int i, int i2, int i3, int i4) {
        if (i < 0 || i3 < 0) {
            return false;
        }
        int[] iArr = (int[]) this.e;
        int length = iArr.length;
        int min = Math.min(length, i2);
        if (min - i != Math.min(length, i4) - i3) {
            return false;
        }
        for (int i5 = i; i5 <= min; i5++) {
            if (iArr[i5] != iArr[(i3 + i5) - i]) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("digraph {\n");
                d((r77) this.f, sb);
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public qo5(int[] iArr) {
        this.a = (byte) 1;
        this.e = iArr;
        r77 r77Var = new r77(-1, -1);
        this.f = r77Var;
        this.g = r77Var;
    }
}
