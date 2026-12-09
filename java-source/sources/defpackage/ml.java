package defpackage;

import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ml implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;

    public /* synthetic */ ml(bg1 bg1Var, byte b) {
        this.o = b;
        this.p = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        boolean z = true;
        t45 t45Var = t45.a;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Integer num = (Integer) obj;
                num.intValue();
                bg1Var.k(num);
                return t45Var;
            case 1:
                il2 il2Var = (il2) obj;
                bg1Var.k(il2Var);
                il2Var.a();
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Float f = (Float) obj;
                f.getClass();
                float f2 = (-((Number) bg1Var.k(f)).floatValue()) * 168.0f;
                return new qc3((Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Float f3 = (Float) obj;
                f3.getClass();
                float floatValue = (1.0f - ((Number) bg1Var.k(f3)).floatValue()) * 168.0f;
                return new qc3((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(floatValue) & 4294967295L));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Float f4 = (Float) obj;
                f4.getClass();
                float floatValue2 = (1.0f - ((Number) bg1Var.k(f4)).floatValue()) * 300.0f;
                return new qc3((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(floatValue2) & 4294967295L));
            case 5:
                ((Float) obj).getClass();
                return new qc3((Float.floatToRawIntBits(((-((Number) bg1Var.k(r11)).floatValue()) * 402.0f) * 0.3f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
            case 6:
                ((Float) obj).getClass();
                return new qc3((Float.floatToRawIntBits((1.0f - ((Number) bg1Var.k(r11)).floatValue()) * 402.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                Float f5 = (Float) obj;
                f5.getClass();
                float f6 = (-((Number) bg1Var.k(f5)).floatValue()) * 874.0f * 0.6f;
                return new qc3((Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                l25 l25Var = (l25) obj;
                if (l25Var instanceof gi1) {
                    return Boolean.valueOf(((Boolean) bg1Var.k(((gi1) l25Var).C)).booleanValue());
                }
                kp.w("Node is not a GestureNode instance");
                return null;
            case 9:
                Intent intent = (Intent) obj;
                intent.getClass();
                int intExtra = intent.getIntExtra("level", -1);
                int intExtra2 = intent.getIntExtra("scale", 100);
                if (intExtra2 < 1) {
                    intExtra2 = 1;
                }
                int intExtra3 = intent.getIntExtra("status", 1);
                if (intExtra3 != 2 && intExtra3 != 5) {
                    z = false;
                }
                bg1Var.k(new ay(b33.y((intExtra * 100) / intExtra2, 0, 100), z));
                return t45Var;
            case 10:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    bg1Var.k(uri);
                }
                return t45Var;
            case 11:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    bg1Var.k(uri2);
                }
                return t45Var;
            case w17.c /* 12 */:
                Long l = (Long) obj;
                l.getClass();
                return bg1Var.k(l);
            default:
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                bg1Var.k(w70.B(ok2Var).N(ok2Var, true));
                return t45Var;
        }
    }
}
