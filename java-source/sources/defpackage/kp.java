package defpackage;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class kp implements op, ay0, c21, ch4 {
    public final /* synthetic */ byte o;

    public /* synthetic */ kp(byte b) {
        this.o = b;
    }

    public static /* synthetic */ void d() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void g(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void k() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void l(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void m(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void o() {
        throw new qd2();
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void q(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void r() {
        throw new u90((byte) 2);
    }

    public static /* synthetic */ void s(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void t(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void u() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void v(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void w(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void x() {
        throw new ClassCastException();
    }

    @Override // defpackage.ch4
    public boolean a() {
        return false;
    }

    @Override // defpackage.ay0
    public double c(double d) {
        switch (this.o) {
            case su3.LONG_FIELD_NUMBER /* 4 */:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 5:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 6:
                float[] fArr = s80.a;
                return s80.b(s80.c, d);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                float[] fArr2 = s80.a;
                return s80.a(s80.c, d);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                float[] fArr3 = s80.a;
                return s80.d(s80.d, d);
            case 9:
                float[] fArr4 = s80.a;
                return s80.c(s80.d, d);
            default:
                return d;
        }
    }

    @Override // defpackage.op
    public int f(int i, pk2 pk2Var) {
        return Math.round((1.0f + (pk2Var == pk2.o ? -1.0f : 1.0f)) * (i / 2.0f));
    }

    @Override // defpackage.c21
    public float b(float f) {
        return f;
    }
}
