package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class hi3 {
    public static final j61 a;

    static {
        j61 j61Var = new j61("vision.barcode", 1L);
        j61 j61Var2 = new j61("vision.custom.ica", 1L);
        j61 j61Var3 = new j61("vision.face", 1L);
        j61 j61Var4 = new j61("vision.ica", 1L);
        j61 j61Var5 = new j61("vision.ocr", 1L);
        j61 j61Var6 = new j61("mlkit.langid", 1L);
        j61 j61Var7 = new j61("mlkit.nlclassifier", 1L);
        j61 j61Var8 = new j61("tflite_dynamite", 1L);
        j61 j61Var9 = new j61("mlkit.barcode.ui", 1L);
        j61 j61Var10 = new j61("mlkit.smartreply", 1L);
        a = new j61("mlkit.segmentation.subject", 1L);
        a9 a9Var = new a9((byte) 5);
        a9Var.m("barcode", j61Var);
        a9Var.m("custom_ica", j61Var2);
        a9Var.m("face", j61Var3);
        a9Var.m("ica", j61Var4);
        a9Var.m("ocr", j61Var5);
        a9Var.m("langid", j61Var6);
        a9Var.m("nlclassifier", j61Var7);
        a9Var.m("tflite_dynamite", j61Var8);
        a9Var.m("barcode_ui", j61Var9);
        a9Var.m("smart_reply", j61Var10);
        qw5 qw5Var = (qw5) a9Var.d;
        if (qw5Var != null) {
            throw qw5Var.a();
        }
        fy5.a(a9Var.b, (Object[]) a9Var.c, a9Var);
        qw5 qw5Var2 = (qw5) a9Var.d;
        if (qw5Var2 != null) {
            throw qw5Var2.a();
        }
        a9 a9Var2 = new a9((byte) 5);
        a9Var2.m("com.google.android.gms.vision.barcode", j61Var);
        a9Var2.m("com.google.android.gms.vision.custom.ica", j61Var2);
        a9Var2.m("com.google.android.gms.vision.face", j61Var3);
        a9Var2.m("com.google.android.gms.vision.ica", j61Var4);
        a9Var2.m("com.google.android.gms.vision.ocr", j61Var5);
        a9Var2.m("com.google.android.gms.mlkit.langid", j61Var6);
        a9Var2.m("com.google.android.gms.mlkit.nlclassifier", j61Var7);
        a9Var2.m("com.google.android.gms.tflite_dynamite", j61Var8);
        a9Var2.m("com.google.android.gms.mlkit_smartreply", j61Var10);
        qw5 qw5Var3 = (qw5) a9Var2.d;
        if (qw5Var3 != null) {
            throw qw5Var3.a();
        }
        fy5.a(a9Var2.b, (Object[]) a9Var2.c, a9Var2);
        qw5 qw5Var4 = (qw5) a9Var2.d;
        if (qw5Var4 != null) {
            throw qw5Var4.a();
        }
    }

    public static boolean a(Context context, j61[] j61VarArr) {
        try {
            t67 c = new en5(context, en5.k, ah.a, gt1.c).c(new lx6(j61VarArr, (byte) 1));
            t57 t57Var = t57.F;
            c.getClass();
            c.c(ns4.a, t57Var);
            return ((n53) dh6.d(c)).o;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
            return false;
        }
    }
}
