package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class l3 implements zf1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ l3(byte b) {
        this.o = b;
    }

    @Override // defpackage.zf1
    public final Object a() {
        Choreographer choreographer;
        switch (this.o) {
            case u42.s /* 0 */:
                return Integer.valueOf(sx3.o.e().nextInt(2147418112) + 65536);
            case 1:
                return UUID.randomUUID().toString();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                e7.a("LocalConfiguration");
                throw null;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                e7.a("LocalContext");
                throw null;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                e7.a("LocalImageVectorCache");
                throw null;
            case 5:
                e7.a("LocalResourceIdCache");
                throw null;
            case 6:
                e7.a("LocalView");
                throw null;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    lq0 lq0Var = vw0.a;
                    choreographer = (Choreographer) u42.N(i13.a, new gd());
                }
                jd jdVar = new jd(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return w70.Z(jdVar, jdVar.z);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return null;
            case 9:
                return p80.a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1);
            case 10:
                return Boolean.TRUE;
            case 11:
                return t45.a;
            case w17.c /* 12 */:
                return new gl2(2);
            case 13:
            case 14:
                return null;
            case ho4.e /* 15 */:
                qc0.b("LocalViewConfiguration");
                throw null;
            case 16:
                qc0.b("LocalWindowInfo");
                throw null;
            case 17:
                return new pc0();
            case 18:
                return null;
            case 19:
                return Boolean.FALSE;
            case 20:
                qc0.b("LocalAutofillTree");
                throw null;
            case 21:
                qc0.b("LocalAutofillManager");
                throw null;
            case 22:
                qc0.b("LocalClipboardManager");
                throw null;
            case 23:
                qc0.b("LocalClipboard");
                throw null;
            case 24:
                qc0.b("LocalFontFamilyResolver");
                throw null;
            case 25:
                qc0.b("LocalGraphicsContext");
                throw null;
            case 26:
                qc0.b("LocalDensity");
                throw null;
            case 27:
                qc0.b("LocalFocusManager");
                throw null;
            case 28:
                qc0.b("LocalFontLoader");
                throw null;
            default:
                qc0.b("LocalHapticFeedback");
                throw null;
        }
    }
}
