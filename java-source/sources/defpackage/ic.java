package defpackage;

import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ic implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ ic(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [f53] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [f53] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [z83] */
    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj = this.q;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((WallpaperManager) ((f44) obj2).p).removeOnColorsChangedListener((hc) obj);
                return t45Var;
            case 1:
                ((v40) obj2).c(obj);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((gb0) obj2).c = (zf1) obj;
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                uw uwVar = (uw) obj2;
                il2 il2Var = (il2) obj;
                uwVar.K = uwVar.F.a(il2Var.o.d(), il2Var.getLayoutDirection(), il2Var);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((l20) obj2).E.k((m20) obj);
                return t45Var;
            case 5:
                ((UiModeManager) obj2).removeContrastChangeListener((qo1) obj);
                return t45Var;
            case 6:
                xf2 xf2Var = (xf2) obj;
                int i = HomeActivity.J0;
                xf2 xf2Var2 = (xf2) ((HomeActivity) obj2).y().c.o.getValue();
                if (xf2Var2 != null) {
                    xf2Var = xf2Var2;
                }
                return Boolean.valueOf(xf2Var.Q != fb2.q);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ez3 ez3Var = (ez3) obj;
                wa3 wa3Var = ((gl2) obj2).T;
                if ((wa3Var.f.r & 8) != 0) {
                    for (f53 f53Var = wa3Var.e; f53Var != null; f53Var = f53Var.s) {
                        if ((f53Var.q & 8) != 0) {
                            gr0 gr0Var = f53Var;
                            ?? r7 = 0;
                            while (gr0Var != 0) {
                                if (gr0Var instanceof wa4) {
                                    wa4 wa4Var = (wa4) gr0Var;
                                    if (wa4Var.y0()) {
                                        ta4 ta4Var = new ta4();
                                        ez3Var.o = ta4Var;
                                        ta4Var.r = true;
                                    }
                                    if (wa4Var.A0()) {
                                        ((ta4) ez3Var.o).q = true;
                                    }
                                    wa4Var.w0((hb4) ez3Var.o);
                                } else if ((gr0Var.q & 8) != 0 && (gr0Var instanceof gr0)) {
                                    f53 f53Var2 = gr0Var.D;
                                    int i2 = 0;
                                    gr0Var = gr0Var;
                                    r7 = r7;
                                    while (f53Var2 != null) {
                                        if ((f53Var2.q & 8) != 0) {
                                            i2++;
                                            r7 = r7;
                                            if (i2 == 1) {
                                                gr0Var = f53Var2;
                                            } else {
                                                if (r7 == 0) {
                                                    r7 = new z83(new f53[16]);
                                                }
                                                if (gr0Var != 0) {
                                                    r7.b(gr0Var);
                                                    gr0Var = 0;
                                                }
                                                r7.b(f53Var2);
                                            }
                                        }
                                        f53Var2 = f53Var2.t;
                                        gr0Var = gr0Var;
                                        r7 = r7;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                gr0Var = x92.O(r7);
                            }
                        }
                    }
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                tl3 tl3Var = (tl3) obj;
                el3 el3Var = (el3) ((ov0) obj2).getValue();
                return new fl3(tl3Var, el3Var, new v73((w82) tl3Var.d.f.getValue(), el3Var));
            case 9:
                return new fp2((w54) obj2, t31.o, (u54) obj);
            case 10:
                gy3 gy3Var = (gy3) obj;
                if (((mq) ((sk) obj2).o).get() == 0) {
                    gy3Var.a();
                }
                return t45Var;
            case 11:
                r83 r83Var = (r83) obj2;
                kc0 kc0Var = (kc0) obj;
                Object[] objArr = r83Var.b;
                long[] jArr = r83Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j) < 128) {
                                    kc0Var.A(objArr[(i3 << 3) + i5]);
                                }
                                j >>= 8;
                            }
                            if (i4 != 8) {
                            }
                        }
                        if (i3 != length) {
                            i3++;
                        }
                    }
                }
                return t45Var;
            case w17.c /* 12 */:
                ((ContentResolver) obj2).unregisterContentObserver((yy3) obj);
                return t45Var;
            case 13:
                ((az3) obj2).o = ((Boolean) ((zf1) obj).a()).booleanValue();
                return t45Var;
            case 14:
                SharedPreferences sharedPreferences = ((Context) obj2).getSharedPreferences((String) obj, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            default:
                w83 w83Var = (w83) obj;
                ok2 ok2Var = ((ok2[]) obj2)[0];
                if (ok2Var != null) {
                    ok2 ok2Var2 = ok2Var.e0() ? ok2Var : null;
                    if (ok2Var2 != null) {
                        return w70.p(ok2Var2, true);
                    }
                }
                return (vy3) w83Var.getValue();
        }
    }
}
