package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bl implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ re p;

    public /* synthetic */ bl(re reVar, byte b) {
        this.o = b;
        this.p = reVar;
    }

    @Override // defpackage.zf1
    public final Object a() {
        float floatValue;
        byte b = this.o;
        re reVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                floatValue = ((Number) reVar.d()).floatValue();
                break;
            case 1:
                return Boolean.valueOf(((Number) reVar.d()).floatValue() < 0.0f);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return Boolean.valueOf(((Number) reVar.d()).floatValue() > 0.0f);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                floatValue = ((Number) reVar.d()).floatValue();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return Boolean.valueOf(((Number) reVar.d()).floatValue() < 0.0f);
            case 5:
                return Boolean.valueOf(((Number) reVar.d()).floatValue() < 0.0f);
            case 6:
                return Boolean.valueOf(((Number) reVar.d()).floatValue() > 0.0f);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                floatValue = ((Number) reVar.d()).floatValue();
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                floatValue = ((Number) reVar.d()).floatValue();
                break;
            case 9:
                floatValue = ((Number) reVar.d()).floatValue();
                break;
            case 10:
                floatValue = ((Number) reVar.d()).floatValue();
                break;
            default:
                floatValue = ((Number) reVar.d()).floatValue();
                break;
        }
        return Float.valueOf(floatValue);
    }
}
