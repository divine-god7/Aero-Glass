package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xm0 {
    public long a;
    public int b;
    public int c;
    public Object d;

    public xm0(rb1 rb1Var, long j, int i, int i2) {
        this.d = rb1Var;
        this.a = j;
        this.b = i;
        this.c = i2;
    }

    public static /* synthetic */ String d(int i, int i2, byte b, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + b + String.valueOf(i).length());
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    public vy3 a() {
        int i = this.b;
        long j = this.a;
        float f = (int) (j >> 32);
        int i2 = this.c;
        float f2 = (int) (j & 4294967295L);
        Bitmap bitmap = (Bitmap) this.d;
        return new vy3(i / f, i2 / f2, (bitmap.getWidth() + i) / f, (bitmap.getHeight() + i2) / f2);
    }

    public ax6 b(ob1 ob1Var, boolean z, int i, int i2, int i3, int i4) {
        if (!ob1Var.b) {
            return null;
        }
        ((rb1) this.d).getClass();
        return null;
    }

    public ob1 c(boolean z, int i, long j, o82 o82Var, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5 = this.b;
        int i6 = this.c;
        long j2 = this.a;
        rb1 rb1Var = (rb1) this.d;
        int i7 = i3 + i4;
        if (o82Var == null) {
            return new ob1(true, true);
        }
        long j3 = o82Var.a;
        rb1Var.getClass();
        return (i2 < Integer.MAX_VALUE && ((int) (j & 4294967295L)) - ((int) (j3 & 4294967295L)) >= 0) ? (i != 0 && (i >= Integer.MAX_VALUE || ((int) (j >> 32)) - ((int) (j3 >> 32)) < 0)) ? z2 ? new ob1(true, true) : new ob1(true, c(z, 0, o82.a(od0.h(j2), (((int) (j & 4294967295L)) - i6) - i4), new o82(o82.a(((int) (j3 >> 32)) - i5, (int) (j3 & 4294967295L))), i2 + 1, i7, 0, true, false).b) : new ob1(false, false) : new ob1(true, true);
    }

    public xm0(wr5 wr5Var) {
        wr5Var.getClass();
    }

    public xm0(Bitmap bitmap, int i, int i2, long j) {
        this.d = bitmap;
        this.b = i;
        this.c = i2;
        this.a = j;
    }
}
