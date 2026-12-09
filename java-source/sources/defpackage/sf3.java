package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.siddastic.launcher.overlay.OverlayService;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sf3 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ sf3(jk5 jk5Var, sn snVar, zf1 zf1Var) {
        this.o = (byte) 12;
        this.p = jk5Var;
        this.r = snVar;
        this.q = zf1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zf1
    public final Object a() {
        String lowerCase;
        re0 re0Var;
        h77 h77Var;
        byte b = this.o;
        boolean z = true;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        t45 t45Var = t45.a;
        Object obj = this.r;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Map singletonMap = Collections.singletonMap("action", "set_default");
                singletonMap.getClass();
                ((y4) obj3).a(new c5("setup_home", singletonMap));
                ((zf1) obj2).a();
                ((zf1) obj).a();
                break;
            case 1:
                dh1 dh1Var = (dh1) obj3;
                fi4 fi4Var = (fi4) obj2;
                di3 di3Var = (di3) obj;
                if (dh1Var != null) {
                    fi4Var.a(fi4Var.c(dh1Var) - fi4Var.t);
                }
                List b2 = yr6.b(fi4Var, null, fi4Var.t, null);
                rb0 rb0Var = (rb0) v70.D0(b2);
                Integer num = rb0Var != null ? rb0Var.b : null;
                List c = di3Var.c(num);
                if (num != null && !c.isEmpty()) {
                    c = v70.F0(w70.Q(new rb0(((rb0) v70.v0(c)).a, null, num)), v70.r0(c, 1));
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                OverlayService overlayService = (OverlayService) obj3;
                aj3 aj3Var = OverlayService.R;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ss4 ss4Var = (ss4) obj3;
                rd4 rd4Var = (rd4) obj;
                if (ss4Var != ((j12) obj2).K) {
                    rd4Var.d(ss4Var);
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((pg1) obj3).f((kf2) obj2, (vy3) ((w83) obj).getValue());
                break;
            case 5:
                f70 f70Var = (f70) obj3;
                rd4 rd4Var2 = (rd4) obj;
                if (f70Var != ((j12) obj2).J) {
                    rd4Var2.q(f70Var);
                    break;
                }
                break;
            case 6:
                y4 y4Var = (y4) obj3;
                vg4 vg4Var = (vg4) obj2;
                kd5 kd5Var = (kd5) obj;
                String str = bh4.b;
                if (!(vg4Var instanceof tg4)) {
                    if (!(vg4Var instanceof ug4)) {
                        g24.c();
                        break;
                    } else {
                        lowerCase = ((ug4) vg4Var).a.name().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    }
                } else {
                    lowerCase = ((tg4) vg4Var).d == null ? "app" : "shortcut";
                }
                str.getClass();
                y4Var.a(new c5("widget_action", v23.Z(new dm3("kind", str), new dm3("action", lowerCase))));
                kd5Var.getClass();
                if (!(vg4Var instanceof tg4)) {
                    if (!(vg4Var instanceof ug4)) {
                        g24.c();
                        break;
                    } else {
                        qg0 qg0Var = kd5Var.b;
                        if (qg0Var != null) {
                            Context context = kd5Var.d;
                            int ordinal = ((ug4) vg4Var).a.ordinal();
                            if (ordinal == 0) {
                                re0Var = re0.z;
                            } else if (ordinal == 1) {
                                re0Var = re0.y;
                            } else if (ordinal == 2) {
                                re0Var = re0.q;
                            } else if (ordinal != 3) {
                                g24.c();
                                break;
                            } else {
                                re0Var = re0.s;
                            }
                            new Handler(Looper.getMainLooper()).post(new kq0(qg0Var, re0Var, context, qg0Var.Z(), (byte) 2));
                        }
                    }
                } else {
                    bg1 bg1Var = (bg1) kd5Var.c.getValue();
                    jk5 jk5Var = kd5Var.a;
                    tg4 tg4Var = (tg4) vg4Var;
                    uk ukVar = new uk(tg4Var.c, tg4Var.a, tg4Var.b);
                    String str2 = tg4Var.d;
                    k5 k5Var = jk5Var.g;
                    bg1Var.k(str2 != null ? k5Var.h(new sn(str2, ukVar, tg4Var.e), null, null) : k5Var.g(ukVar, null, null));
                }
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                kp0.M((ai0) obj2, null, new pj4(obj, obj3, (ne0) (objArr == true ? 1 : 0), (byte) 5), 3);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                s85 s85Var = (s85) obj3;
                b95 b95Var = (b95) obj2;
                c23 c23Var = (c23) obj;
                Float f = (Float) s85Var.p.remove(b95Var);
                if (f != null) {
                    float floatValue = f.floatValue();
                    q85 m = s85.m(c23Var, b95Var);
                    if (m == null) {
                        h77Var = new h77(b95Var, false, null);
                    } else {
                        int i = m.c;
                        try {
                            ((AudioManager) c23Var.p).setStreamVolume(mg6.a(b95Var), b33.y(b33.W(floatValue * i), m.b, i), 0);
                        } catch (SecurityException unused) {
                        } catch (RuntimeException unused2) {
                        }
                        z = false;
                        h77Var = new h77(b95Var, z, s85.m(c23Var, b95Var) != null ? Float.valueOf(r0.a / r0.c) : null);
                    }
                    s85Var.h(new qq3((Object) s85Var, (Object) h77Var, (byte) 16));
                    break;
                }
                break;
            case 9:
                jk5 jk5Var2 = (jk5) obj2;
                s13 s13Var = new s13();
                s13Var.put("permission", "notification_access");
                ((y4) obj3).a(new c5("permission_request", s13Var.b()));
                jk5Var2.F(true);
                pl6.c((Context) obj, jk5Var2.d.g());
                break;
            case 10:
                jk5 jk5Var3 = (jk5) obj3;
                nj njVar = new nj(((ao) ((p12) obj2)).b, (String) obj);
                jk5Var3.X();
                kn4 kn4Var = jk5Var3.l;
                kn4Var.getClass();
                kn4Var.k(null, njVar);
                break;
            case 11:
                jk5 jk5Var4 = (jk5) obj2;
                jk5Var4.X();
                ((bg1) obj3).k(jk5Var4.g.m(((ao) ((p12) obj)).b.a));
                break;
            case w17.c /* 12 */:
                jk5 jk5Var5 = (jk5) obj3;
                jk5Var5.X();
                kp0.M(x92.D(jk5Var5), null, new pj4((Object) jk5Var5, obj, (ne0) (objArr2 == true ? 1 : 0), (byte) 13), 3);
                ((zf1) obj2).a();
                break;
            case 13:
                jk5 jk5Var6 = (jk5) obj3;
                jk5Var6.X();
                kn4 kn4Var2 = jk5Var6.r;
                ug3 ug3Var = new ug3(((md1) ((p12) obj2)).a, (vy3) obj, true);
                kn4Var2.getClass();
                kn4Var2.k(null, ug3Var);
                break;
            case 14:
                y4 y4Var2 = (y4) obj3;
                Map singletonMap2 = Collections.singletonMap("action", "pages");
                singletonMap2.getClass();
                y4Var2.a(new c5("edit_menu", singletonMap2));
                ((w83) obj2).setValue(null);
                tj5.q(y4Var2, (w83) obj, i74.q);
                break;
            case ho4.e /* 15 */:
                ((pg1) obj3).f((p12) obj2, (vy3) ((w83) obj).getValue());
                break;
            default:
                ((dy4) obj3).b.f((p12) obj2, (vy3) ((w83) obj).getValue());
                break;
        }
        return t45Var;
    }

    public /* synthetic */ sf3(ai0 ai0Var, dx4 dx4Var, y4 y4Var) {
        this.o = (byte) 7;
        this.q = ai0Var;
        this.r = dx4Var;
        this.p = y4Var;
    }

    public /* synthetic */ sf3(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }
}
