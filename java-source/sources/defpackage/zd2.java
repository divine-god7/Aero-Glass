package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zd2 {
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;

    public zd2() {
        this.b = new Object();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.a = true;
    }

    public Bitmap a(vj3 vj3Var, long j, boolean z) {
        File v = ((f44) this.b).v(vj3Var.a);
        if (v.isFile()) {
            ImageDecoder.Source createSource = ImageDecoder.createSource(v);
            createSource.getClass();
            return av6.l(createSource, j, z, null, 8);
        }
        throw new IOException("the stored wallpaper " + v + " is missing");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x021f, code lost:
    
        r22 = new defpackage.lb5(r15, r8.b, defpackage.n13.m(new java.io.File(r11, "luminance.bin")), null);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.qt2 b(defpackage.vj3 r31, long r32, float r34) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.b(vj3, long, float):qt2");
    }

    public zd2(f44 f44Var, n13 n13Var, Resources resources) {
        boolean z = Build.VERSION.SDK_INT >= 31;
        this.b = f44Var;
        this.c = n13Var;
        this.a = z;
        this.d = resources;
    }

    public zd2(mn2 mn2Var, gp4 gp4Var, wu3 wu3Var) {
        this.b = mn2Var;
        this.c = gp4Var;
        this.d = wu3Var;
        this.a = true;
    }
}
