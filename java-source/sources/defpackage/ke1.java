package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ke1 {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile qk4 b = new qk4(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.b(115, new le1(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.b(130, new le1(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.b(150, new le1(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.b(180, new le1(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.b(200, new le1(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.o[0] / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        j72.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static je1 a(float f) {
        float f2;
        je1 je1Var;
        float[] fArr = a;
        if (f < 1.03f) {
            return null;
        }
        qk4 qk4Var = b;
        int i = (int) (f * 100.0f);
        qk4Var.getClass();
        je1 je1Var2 = (je1) or4.j(qk4Var, i);
        if (je1Var2 != null) {
            return je1Var2;
        }
        qk4 qk4Var2 = b;
        int m = w70.m(qk4Var2.o, qk4Var2.q, i);
        if (m >= 0) {
            return (je1) b.c(m);
        }
        int i2 = -(m + 1);
        int i3 = i2 - 1;
        if (i2 >= b.q) {
            le1 le1Var = new le1(new float[]{1.0f}, new float[]{f});
            b(f, le1Var);
            return le1Var;
        }
        if (i3 < 0) {
            je1Var = new le1(fArr, fArr);
            f2 = 1.0f;
        } else {
            f2 = b.o[i3] / 100.0f;
            je1Var = (je1) b.c(i3);
        }
        float a2 = z47.a(0.0f, 1.0f, f2, b.o[i2] / 100.0f, f);
        je1 je1Var3 = (je1) b.c(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f3 = fArr[i4];
            fArr2[i4] = z47.b(je1Var.b(f3), je1Var3.b(f3), a2);
        }
        le1 le1Var2 = new le1(fArr, fArr2);
        b(f, le1Var2);
        return le1Var2;
    }

    public static void b(float f, le1 le1Var) {
        synchronized (c) {
            qk4 clone = b.clone();
            clone.b((int) (f * 100.0f), le1Var);
            b = clone;
        }
    }
}
