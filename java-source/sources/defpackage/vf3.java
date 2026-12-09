package defpackage;

import android.app.RemoteAction;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import com.siddastic.launcher.core.data.record.ScreenRecordService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vf3 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ vf3(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.zf1
    public final Object a() {
        a25 c;
        byte b = this.o;
        d41 d41Var = null;
        int i = 0;
        i = 0;
        t45 t45Var = t45.a;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ye4 ye4Var = (ye4) obj;
                if (ye4Var != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = yf3.z.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((yf3) next).compareTo(ye4Var.a) <= 0) {
                            arrayList.add(next);
                        }
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        i += 1 << ((yf3) obj2).ordinal();
                    }
                }
                return new qm3(i);
            case 1:
                int size2 = ((ArrayList) obj).size();
                return Integer.valueOf(size2 >= 1 ? size2 : 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((pg1) obj).f("cancel", null);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return Boolean.valueOf(xt3.k((xt3) obj));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((b65) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                return randomUUID.toString();
            case 5:
                int i3 = ScreenRecordService.t;
                ((ScreenRecordService) obj).a().a(sy3.r);
                return t45Var;
            case 6:
                return obj;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((od) obj).a("https://telegra.ph/Liquid-OS-27-Privacy-Policy-10-24");
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                Bitmap h = u42.h((z8) ((ff4) obj).c.a.get(ff4.e));
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                return new BitmapShader(h, tileMode, tileMode);
            case 9:
                lf4 lf4Var = (lf4) obj;
                tm3 tm3Var = lf4Var.q;
                if (((rh4) tm3Var.getValue()).a == 9205357640488583168L || rh4.c(((rh4) tm3Var.getValue()).a)) {
                    return null;
                }
                return lf4Var.o.b(((rh4) tm3Var.getValue()).a);
            case 10:
                yf yfVar = (yf) obj;
                if (yfVar != null && (c = yfVar.c()) != null) {
                    d41Var = (d41) c.d.getValue();
                }
                return Boolean.valueOf(d41Var == d41.q);
            case 11:
                return Boolean.valueOf(o35.y(((d94) obj).e.o, "android.permission.READ_CONTACTS") == 0);
            case w17.c /* 12 */:
                bt4 bt4Var = (bt4) obj;
                bt4Var.R = null;
                b33.M(bt4Var);
                x92.E(bt4Var);
                o35.P(bt4Var);
                return Boolean.TRUE;
            case 13:
                mh6.b(((RemoteAction) obj).getActionIntent());
                return t45Var;
            case 14:
                xt4 xt4Var = (xt4) obj;
                return xt4Var.B ? oh6.c(xt4Var) : gt4.b;
            case ho4.e /* 15 */:
                return new t82(((x82) obj).a());
            case 16:
                return Boolean.valueOf((((qc3) ((xz4) obj).d.d()).a & 9223372034707292159L) != 9205357640488583168L);
            case 17:
                ((u05) obj).a0.k(Boolean.valueOf(!r11.Z));
                return t45Var;
            default:
                return Float.valueOf(((pm3) obj).h());
        }
    }
}
