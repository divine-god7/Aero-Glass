package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jo implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ re p;

    public /* synthetic */ jo(re reVar, byte b) {
        this.o = b;
        this.p = reVar;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        re reVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(b33.x(((Number) reVar.d()).floatValue(), 0.0f, 1.0f));
                break;
            case 1:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float D = h01Var.D(y50.e);
                float D2 = (D / 2.0f) + h01Var.D(y50.f);
                float f = 2.0f * D2;
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) - f;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - f;
                long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
                h01.u(h01Var, b80.b(0.22f, b80.d), 0.0f, 360.0f, false, (Float.floatToRawIntBits(D2) << 32) | (Float.floatToRawIntBits(D2) & 4294967295L), floatToRawIntBits, new to4(D, 0.0f, 0, 0, 30), 832);
                h01.u(h01Var, y50.a, -90.0f, ((Number) reVar.d()).floatValue() * 360.0f, false, (Float.floatToRawIntBits(D2) & 4294967295L) | (Float.floatToRawIntBits(D2) << 32), floatToRawIntBits, new to4(D, 0.0f, 1, 0, 26), 832);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                dq1.g(h01Var2, ((Number) reVar.d()).floatValue(), false);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((tu0) obj).getClass();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.p(((Number) reVar.d()).floatValue());
                t24Var2.q(((Number) reVar.d()).floatValue());
                break;
            case 5:
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                t24Var3.c(b33.x((-((Number) reVar.d()).floatValue()) / (t24Var3.H.b() * bz2.T), 0.0f, 1.0f));
                break;
            case 6:
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                h01.Q(h01Var3, b80.b(((Number) reVar.d()).floatValue() * 0.6f, b80.b), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                t24 t24Var4 = (t24) obj;
                t24Var4.getClass();
                t24Var4.c(((Number) reVar.d()).floatValue());
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                t24 t24Var5 = (t24) obj;
                t24Var5.getClass();
                t24Var5.c(1.0f - ((Number) reVar.d()).floatValue());
                break;
            case 9:
                t24 t24Var6 = (t24) obj;
                t24Var6.getClass();
                t24Var6.c(((Number) reVar.d()).floatValue());
                break;
            case 10:
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                h01.Q(h01Var4, b80.b(b33.x(((Number) reVar.d()).floatValue(), 0.0f, 1.0f) * 0.12f, b80.b), 0L, 0L, 0.0f, null, 0, 126);
                break;
            default:
                t24 t24Var7 = (t24) obj;
                t24Var7.getClass();
                t24Var7.p(((Number) reVar.d()).floatValue());
                t24Var7.q(((Number) reVar.d()).floatValue());
                break;
        }
        return t45Var;
    }
}
