package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.UserHandle;
import android.os.UserManager;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fi1 {
    public final Activity a;
    public final wd2 b;
    public final s32 c;
    public SurfaceView d;
    public final Messenger e;

    public fi1(Activity activity, wd2 wd2Var, s32 s32Var) {
        wd2Var.getClass();
        this.a = activity;
        this.b = wd2Var;
        this.c = s32Var;
        this.e = new Messenger(new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: di1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                message.getClass();
                if (message.what == 0) {
                    fi1.this.a();
                }
                return message.what == 0;
            }
        }));
    }

    public static void b(SurfaceHolder surfaceHolder, Bitmap bitmap) {
        Canvas lockHardwareCanvas = surfaceHolder.lockHardwareCanvas();
        if (lockHardwareCanvas == null) {
            return;
        }
        lockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
        lockHardwareCanvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, lockHardwareCanvas.getWidth(), lockHardwareCanvas.getHeight()), new Paint(2));
        surfaceHolder.unlockCanvasAndPost(lockHardwareCanvas);
    }

    public final void a() {
        SurfaceView surfaceView = this.d;
        if (surfaceView != null) {
            ViewParent parent = surfaceView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(surfaceView);
            }
        }
        this.d = null;
        this.b.c.setValue(null);
    }

    public final void c(Intent intent, boolean z) {
        UserManager userManager;
        Bundle bundleExtra = intent.getBundleExtra("gesture_nav_contract_v1");
        sk skVar = null;
        if (bundleExtra != null) {
            intent.removeExtra("gesture_nav_contract_v1");
            ComponentName componentName = (ComponentName) w70.H(bundleExtra, "android.intent.extra.COMPONENT_NAME", ComponentName.class);
            UserHandle userHandle = (UserHandle) w70.H(bundleExtra, "android.intent.extra.USER", UserHandle.class);
            Message message = (Message) w70.H(bundleExtra, "android.intent.extra.REMOTE_CALLBACK", Message.class);
            if (componentName != null && userHandle != null) {
                if ((message != null ? message.replyTo : null) != null) {
                    message.getClass();
                    skVar = new sk();
                    skVar.o = componentName;
                    skVar.p = userHandle;
                    skVar.q = message;
                }
            }
        }
        if (skVar == null) {
            return;
        }
        a();
        if (z || (userManager = (UserManager) this.a.getSystemService(UserManager.class)) == null) {
            return;
        }
        d(skVar, userManager.getSerialNumberForUser((UserHandle) skVar.p), 20);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(final defpackage.sk r20, final long r21, final int r23) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi1.d(sk, long, int):void");
    }
}
