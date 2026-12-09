package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Message;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ei1 implements SurfaceHolder.Callback {
    public final /* synthetic */ fi1 a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ sk c;
    public final /* synthetic */ RectF d;
    public final /* synthetic */ SurfaceView e;

    public ei1(fi1 fi1Var, Bitmap bitmap, sk skVar, RectF rectF, SurfaceView surfaceView) {
        this.a = fi1Var;
        this.b = bitmap;
        this.c = skVar;
        this.d = rectF;
        this.e = surfaceView;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        surfaceHolder.getClass();
        fi1.b(surfaceHolder, this.b);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        surfaceHolder.getClass();
        fi1.b(surfaceHolder, this.b);
        SurfaceControl surfaceControl = this.e.getSurfaceControl();
        Message obtain = Message.obtain();
        obtain.what = 0;
        obtain.replyTo = this.a.e;
        this.c.b(this.d, surfaceControl, obtain);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        surfaceHolder.getClass();
    }
}
