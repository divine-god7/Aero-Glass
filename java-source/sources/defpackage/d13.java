package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d13 {
    public final int a;
    public final int b;
    public final float[] c;

    public d13(int i, int i2, float[] fArr) {
        this.a = i;
        this.b = i2;
        this.c = fArr;
        if (i <= 0 || i2 <= 0 || fArr.length != i * i2) {
            kp.q("values must hold width × height cells");
            throw null;
        }
    }

    public final float a(vy3 vy3Var) {
        float x = b33.x(vy3Var.a, 0.0f, 1.0f);
        float f = this.a;
        float f2 = x * f;
        float x2 = b33.x(vy3Var.c, 0.0f, 1.0f) * f;
        float x3 = b33.x(vy3Var.b, 0.0f, 1.0f);
        float f3 = this.b;
        float f4 = x3 * f3;
        float x4 = b33.x(vy3Var.d, 0.0f, 1.0f) * f3;
        if (x2 <= f2 || x4 <= f4) {
            return b((int) f2, (int) f4);
        }
        float floor = (float) Math.floor(f4);
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (floor < x4) {
            float f7 = floor + 1.0f;
            float min = Math.min(f7, x4) - Math.max(floor, f4);
            float floor2 = (float) Math.floor(f2);
            while (floor2 < x2) {
                float f8 = floor2 + 1.0f;
                float min2 = (Math.min(f8, x2) - Math.max(floor2, f2)) * min;
                f6 += b((int) floor2, (int) floor) * min2;
                f5 += min2;
                floor2 = f8;
            }
            floor = f7;
        }
        return f5 > 0.0f ? f6 / f5 : b((int) f2, (int) f4);
    }

    public final float b(int i, int i2) {
        int y = b33.y(i2, 0, this.b - 1);
        int i3 = this.a;
        return this.c[b33.y(i, 0, i3 - 1) + (y * i3)];
    }
}
