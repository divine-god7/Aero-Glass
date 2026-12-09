package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gl implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;

    public /* synthetic */ gl(float f, byte b) {
        this.o = b;
        this.p = f;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        float f = this.p;
        switch (b) {
            case u42.s /* 0 */:
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                il2Var.a();
                float D = il2Var.D(0.0f);
                float D2 = il2Var.D(70.0f);
                float f2 = D + 1.0f;
                if (D2 < f2) {
                    D2 = f2;
                }
                float x = b33.x(f, 0.0f, 1.0f);
                float[] fArr = new float[5];
                for (int i = 0; i < 5; i++) {
                    fArr[i] = ((1.0f - x) * qm.b[i]) + x;
                }
                float[] fArr2 = qm.a;
                ArrayList arrayList = new ArrayList(5);
                int i2 = 0;
                int i3 = 0;
                while (i2 < 5) {
                    arrayList.add(new dm3(Float.valueOf(fArr2[i2]), new b80(b80.b(fArr[i3], b80.b))));
                    i2++;
                    i3++;
                }
                dm3[] dm3VarArr = (dm3[]) arrayList.toArray(new dm3[0]);
                h01.G(il2Var, o63.v((dm3[]) Arrays.copyOf(dm3VarArr, dm3VarArr.length), D, D2, 8), 0L, 0L, 0.0f, null, 6, 62);
                return t45Var;
            case 1:
                float floatValue = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue, f, (3100.0f + f) - 2800.0f))) * nz5.g(nz5.i(floatValue, 900.0f, 1200.0f)));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 74.0f;
                long j = b80.d;
                mt0.p(h01Var, 68.0f, 23.0f, 110.0f, 9.0f, intBitsToFloat, j);
                mt0.p(h01Var, 68.0f, 41.0f, (f - 68.0f) - 28.0f, 9.0f, intBitsToFloat, b80.b(0.6f, j));
                mt0.p(h01Var, (f - 14.0f) - 30.0f, 23.0f, 30.0f, 9.0f, intBitsToFloat, b80.b(0.4f, j));
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                float intBitsToFloat2 = (1.0f - f) * Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L));
                float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var2.d() >> 32));
                float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)) - intBitsToFloat2;
                h01.Q(h01Var2, b80.d, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), 0.0f, null, 0, 120);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.p(f);
                t24Var.q(f);
                t24Var.F(ok4.a(0.0f, 0.0f));
                return t45Var;
            case 5:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.c(b33.x(f / 0.65f, 0.0f, 1.0f));
                return t45Var;
            case 6:
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                h01.Q(h01Var3, b80.b(f, b80.b), 0L, 0L, 0.0f, null, 0, 126);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.i(hb4Var, new iw3(f, new j70(0.0f, 1.0f), 0));
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                t24Var3.c(0.55f);
                t24Var3.l(f * (-28.0f));
                t24Var3.g(t24Var3.H.b() * 12.0f);
                return t45Var;
            case 9:
                t24 t24Var4 = (t24) obj;
                t24Var4.getClass();
                t24Var4.p(f);
                t24Var4.q(f);
                t24Var4.F(ok4.a(0.0f, 0.0f));
                return t45Var;
            case 10:
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                float D3 = h01Var4.D(3.0f);
                float f3 = 2.0f * D3;
                float intBitsToFloat5 = Float.intBitsToFloat((int) (h01Var4.d() >> 32)) + f3;
                float intBitsToFloat6 = Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L)) + f3;
                long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat5) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat6));
                h01Var4.getLayoutDirection().getClass();
                nh0 l = ux5.l(h01Var4.D((f * 0.225f) + 3.0f), 0.6f, floatToRawIntBits);
                n63 K = ux5.K(l.a, l.b, floatToRawIntBits);
                float f4 = -D3;
                ((m04) h01Var4.L().o).s(f4, f4);
                try {
                    e44.y(h01Var4, K, b80.b(0.3f, b80.d));
                    return t45Var;
                } finally {
                    float f5 = -f4;
                    ((m04) h01Var4.L().o).s(f5, f5);
                }
            case 11:
                il2 il2Var2 = (il2) obj;
                il2Var2.getClass();
                il2Var2.a();
                h01.G(il2Var2, o63.u(w70.R(new b80(b80.k), new b80(b80.b)), il2Var2.D(f) / 2.0f, il2Var2.D(16.0f) + il2Var2.D(f), 8), 0L, 0L, 0.0f, null, 6, 62);
                return t45Var;
            case w17.c /* 12 */:
                t24 t24Var5 = (t24) obj;
                t24Var5.getClass();
                t24Var5.p(f);
                t24Var5.q(f);
                t24Var5.F(ok4.a(0.0f, 0.0f));
                return t45Var;
            case 13:
                t24 t24Var6 = (t24) obj;
                t24Var6.getClass();
                t24Var6.p(f);
                t24Var6.q(f);
                return t45Var;
            default:
                h01 h01Var5 = (h01) obj;
                h01Var5.getClass();
                float D4 = h01Var5.D(fl5.i);
                float D5 = h01Var5.D(f);
                float intBitsToFloat7 = (Float.intBitsToFloat((int) (h01Var5.d() >> 32)) - D4) - D5;
                float intBitsToFloat8 = (Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L)) - D4) - D5;
                jn1.b(h01Var5, (Float.floatToRawIntBits(intBitsToFloat7) << 32) | (Float.floatToRawIntBits(intBitsToFloat8) & 4294967295L), h01Var5.D(fl5.k) + D5, h01Var5.D(fl5.j));
                return t45Var;
        }
    }
}
