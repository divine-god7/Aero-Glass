package defpackage;

import java.util.Random;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x42 {
    public final float[] a;
    public final rx3 b;
    public final rx3 c;

    public x42() {
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        Random random = new Random(27L);
        float[] fArr = new float[240];
        for (int i = 0; i < 240; i++) {
            fArr[i] = random.nextFloat();
        }
        this.a = fArr;
        long j = b80.d;
        dm3 dm3Var = new dm3(valueOf2, new b80(j));
        dm3 dm3Var2 = new dm3(Float.valueOf(0.35f), new b80(b80.b(0.45f, j)));
        long j2 = b80.k;
        this.b = o63.t(new dm3[]{dm3Var, dm3Var2, new dm3(valueOf, new b80(j2))}, 0L, 1.0f, 8);
        this.c = o63.t(new dm3[]{new dm3(valueOf2, new b80(j2)), new dm3(Float.valueOf(0.7f), new b80(j2)), new dm3(valueOf, new b80(b80.b))}, 0L, 1.0f, 8);
    }
}
