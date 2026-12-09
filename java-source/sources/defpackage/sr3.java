package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sr3 implements zf1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ sr3(ps3 ps3Var) {
        this.o = (byte) 2;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                lq0 lq0Var = vw0.a;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ArrayList arrayList = new ArrayList(0);
                ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
                if (arrayList2 == null || (r5 = (yb4[]) arrayList2.toArray(new yb4[0])) == null) {
                    break;
                }
                break;
            case 5:
                io4 io4Var = io4.a;
                break;
            case 11:
                Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16447993);
                break;
        }
        return ux5.x(Boolean.FALSE);
    }

    public /* synthetic */ sr3(byte b) {
        this.o = b;
    }
}
