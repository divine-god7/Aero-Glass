package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.media.session.MediaController;
import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class r9 implements zf1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;

    public /* synthetic */ r9(long j, la5 la5Var) {
        this.p = j;
        this.q = la5Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        MediaController.TransportControls transportControls;
        int i;
        Object k24Var;
        byte b = this.o;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                MediaController mediaController = ((y9) obj).g;
                if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
                    long j = this.p;
                    if (j < 0) {
                        j = 0;
                    }
                    transportControls.seekTo(j);
                }
                return t45.a;
            default:
                la5 la5Var = (la5) obj;
                long j2 = this.p;
                int i2 = (int) (j2 >> 32);
                if (i2 <= 0 || (i = (int) (4294967295L & j2)) <= 0) {
                    return null;
                }
                fb5 k = la5Var.k(la5Var.a.A());
                if (k instanceof cb5) {
                    bb5 bb5Var = ((cb5) k).a.b;
                    if (bb5Var instanceof za5) {
                        try {
                            k24Var = ((za5) bb5Var).a.b(j2, la5Var.f);
                        } catch (Throwable th) {
                            k24Var = new k24(th);
                        }
                        return (Bitmap) (k24Var instanceof k24 ? null : k24Var);
                    }
                    if (!bb5Var.equals(ab5.a)) {
                        g24.c();
                        return null;
                    }
                    try {
                        ImageDecoder.Source createSource = ImageDecoder.createSource(la5Var.a.v(((cb5) k).a.a));
                        createSource.getClass();
                        return av6.l(createSource, j2, false, null, 12);
                    } catch (IOException unused) {
                        return null;
                    }
                }
                if (!(k instanceof db5)) {
                    if (k.equals(eb5.a)) {
                        return null;
                    }
                    g24.c();
                    return null;
                }
                hr4 hr4Var = ((db5) k).b;
                if (hr4Var == null) {
                    return null;
                }
                long j3 = hr4Var.a;
                if (i2 < 1) {
                    i2 = 1;
                }
                if (i < 1) {
                    i = 1;
                }
                Bitmap createBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                createBitmap.getClass();
                long G = x92.G(j3, b80.b, 0.6f);
                Paint paint = new Paint();
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, createBitmap.getHeight(), x92.h0(j3), x92.h0(G), Shader.TileMode.CLAMP));
                new Canvas(createBitmap).drawPaint(paint);
                return createBitmap;
        }
    }

    public /* synthetic */ r9(y9 y9Var, long j) {
        this.q = y9Var;
        this.p = j;
    }
}
