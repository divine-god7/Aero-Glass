package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ej6 {
    public static final void a(String str, ih1 ih1Var, int i) {
        ih1Var.e0(1485846079);
        byte b = 2;
        int i2 = (ih1Var.f(str) ? 4 : 2) | i;
        byte b2 = 1;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) ih1Var.j(e7.b);
            od odVar = (od) ih1Var.j(qc0.s);
            y4 y4Var = (y4) ih1Var.j(g5.a);
            vl1.d(null, null, null, 0.0f, d7.I(330975259, new ir1(str, b2), ih1Var), ih1Var, 24576, 15);
            vl1.d(null, null, ho4.d(2131755701, ih1Var), 0.0f, d7.I(1536059154, new b(y4Var, context, odVar, new uf4(ho4.d(2131755714, ih1Var), ho4.e(2131755717, new Object[]{"https://play.google.com/store/apps/details?id=com.siddastic.liquid_launcher"}, ih1Var)), (byte) 0), ih1Var), ih1Var, 24576, 11);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ir1(str, i, b);
        }
    }

    public static int b(Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }

    public static final void c(Context context, od odVar) {
        context.getClass();
        odVar.getClass();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.siddastic.liquid_launcher")).setPackage("com.android.vending");
        intent.getClass();
        if (pl6.c(context, intent) != me2.o) {
            try {
                odVar.a("https://play.google.com/store/apps/details?id=com.siddastic.liquid_launcher");
            } catch (Throwable unused) {
            }
        }
    }

    public static final void d(Context context, uf4 uf4Var) {
        context.getClass();
        Intent putExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", uf4Var.b);
        putExtra.getClass();
        Intent createChooser = Intent.createChooser(putExtra, uf4Var.a);
        createChooser.getClass();
        pl6.c(context, createChooser);
    }
}
