package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rm4 {
    public float a;
    public float c;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float b = 1.55f;
    public float d = 1.0f;
    public final float[] l = new float[64];
    public final float[] m = new float[64];

    public final void a(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        int i2 = i * 4;
        float[] fArr = this.l;
        fArr[i2] = f;
        int i3 = i2 + 1;
        fArr[i3] = f2;
        int i4 = i2 + 2;
        fArr[i4] = Math.max(0.0f, f3);
        fArr[i2 + 3] = Math.max(0.0f, f4);
        float min = Math.min(f5, Math.min(f3, f4));
        float[] fArr2 = this.m;
        fArr2[i2] = min;
        fArr2[i3] = 0.0f;
        fArr2[i4] = b33.x(f6, 0.0f, 1.0f);
    }
}
