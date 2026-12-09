package defpackage;

import com.siddastic.launcher.HomeActivity;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wc1 extends ah1 implements pg1 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc1(c44 c44Var) {
        super(2, c44Var, e44.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        this.v = (byte) 4;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        boolean a;
        byte b = this.v;
        t45 t45Var = t45.a;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                uc1 uc1Var = (uc1) obj;
                uc1 uc1Var2 = (uc1) obj2;
                xc1 xc1Var = (xc1) obj3;
                if (xc1Var.B && (a = uc1Var2.a()) != uc1Var.a()) {
                    zn2 zn2Var = null;
                    if (!a) {
                        zn2 zn2Var2 = xc1Var.F;
                        if (zn2Var2 != null) {
                            zn2Var2.b();
                        }
                        xc1Var.F = null;
                        break;
                    } else {
                        ez3 ez3Var = new ez3();
                        d7.E(xc1Var, new v5(ez3Var, xc1Var, (byte) 26));
                        zn2 zn2Var3 = (zn2) ez3Var.o;
                        if (zn2Var3 != null) {
                            zn2Var3.a();
                            zn2Var = zn2Var3;
                        }
                        xc1Var.F = zn2Var;
                        break;
                    }
                }
                break;
            case 1:
                z61 z61Var = (z61) obj;
                String str = (String) obj2;
                z61Var.getClass();
                str.getClass();
                HomeActivity homeActivity = (HomeActivity) obj3;
                int i = HomeActivity.J0;
                homeActivity.getClass();
                kp0.M(n63.w(homeActivity), null, new hh0((Object) z61Var, (Object) homeActivity, (Object) str, (ne0) null, (byte) 1), 3);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object j = ((gk2) obj3).j((Set) obj, (ne0) obj2);
                if (j == bi0.o) {
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                long j2 = ((b92) obj).a;
                la5 la5Var = ((zf3) obj3).c;
                la5Var.getClass();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                break;
            case 5:
                vq1 vq1Var = (vq1) obj;
                vq1Var.getClass();
                jk5 jk5Var = (jk5) obj3;
                jk5Var.getClass();
                kp0.M(x92.D(jk5Var), null, new oj4(jk5Var, vq1Var, (String) obj2, null, (byte) 12), 3);
                break;
            case 6:
                p12 p12Var = (p12) obj;
                p12Var.getClass();
                jk5 jk5Var2 = (jk5) obj3;
                jk5Var2.getClass();
                kp0.M(x92.D(jk5Var2), null, new oj4(jk5Var2, p12Var, (p12) obj2, null, (byte) 13), 3);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                p12 p12Var2 = (p12) obj;
                vy3 vy3Var = (vy3) obj2;
                p12Var2.getClass();
                vy3Var.getClass();
                jk5 jk5Var3 = (jk5) obj3;
                jk5Var3.getClass();
                kp0.M(x92.D(jk5Var3), null, new en0(p12Var2, jk5Var3, vy3Var, null, (byte) 11), 3);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                p12 p12Var3 = (p12) obj;
                jk4 jk4Var = (jk4) obj2;
                p12Var3.getClass();
                jk4Var.getClass();
                jk5 jk5Var4 = (jk5) obj3;
                jk5Var4.getClass();
                kp0.M(x92.D(jk5Var4), null, new oj4(jk5Var4, p12Var3, jk4Var, null, (byte) 15), 3);
                break;
            default:
                nm4 nm4Var = (nm4) obj;
                p12 p12Var4 = (p12) obj2;
                nm4Var.getClass();
                p12Var4.getClass();
                jk5 jk5Var5 = (jk5) obj3;
                jk5Var5.getClass();
                kp0.M(x92.D(jk5Var5), null, new oj4(jk5Var5, nm4Var, p12Var4, null, (byte) 17), 3);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.v = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc1(jk5 jk5Var) {
        super(2, jk5Var, jk5.class, "configure", "configure(Lcom/siddastic/launcher/feature/home/GlassWidgetTile;Ljava/lang/String;)V", 0);
        this.v = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc1(Object obj) {
        super(2, obj, jk5.class, "showMenu", "showMenu(Lcom/siddastic/launcher/feature/home/HomeTile;Landroidx/compose/ui/geometry/Rect;)V", 0);
        this.v = (byte) 7;
    }
}
