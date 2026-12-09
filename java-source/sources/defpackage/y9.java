package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.support.v4.media.session.MediaSessionCompat$Token;
import com.siddastic.launcher.core.data.notifications.DotsListenerService;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y9 implements x33 {
    public final Context a;
    public final gr4 b;
    public final MediaSessionManager c;
    public final ComponentName d;
    public final kn4 e;
    public final kn4 f;
    public MediaController g;
    public q72 h;
    public final x9 i;
    public int j;
    public final ay3 k;
    public final ay3 l;
    public final t9 m;
    public final w9 n;

    /* JADX WARN: Type inference failed for: r3v5, types: [t9] */
    public y9(Context context) {
        v9 v9Var = v9.v;
        this.a = context;
        this.b = new gr4(v9Var);
        this.c = (MediaSessionManager) context.getSystemService(MediaSessionManager.class);
        this.d = new ComponentName(context, (Class<?>) DotsListenerService.class);
        kn4 f = o35.f(null);
        this.e = f;
        kn4 f2 = o35.f(Boolean.FALSE);
        this.f = f2;
        this.i = new x9(this);
        this.k = or4.e(f);
        this.l = or4.e(f2);
        this.m = new MediaSessionManager.OnActiveSessionsChangedListener() { // from class: t9
            @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
            public final void onActiveSessionsChanged(List list) {
                if (list == null) {
                    list = s31.o;
                }
                y9.this.h(list);
            }
        };
        this.n = new w9(this);
    }

    @Override // defpackage.x33
    public final in4 a() {
        return this.l;
    }

    @Override // defpackage.x33
    public final void b() {
        i(new q9(this, (byte) 2));
    }

    @Override // defpackage.x33
    public final void c() {
        i(new q9(this, (byte) 5));
    }

    @Override // defpackage.x33
    public final AutoCloseable d() {
        i(new e9(this, (byte) 1));
        return new AutoCloseable() { // from class: s9
            @Override // java.lang.AutoCloseable
            public final void close() {
                y9 y9Var = y9.this;
                y9Var.i(new q9(y9Var, (byte) 3));
            }
        };
    }

    @Override // defpackage.x33
    public final void e() {
        i(new q9(this, (byte) 0));
    }

    @Override // defpackage.x33
    public final in4 f() {
        return this.k;
    }

    @Override // defpackage.x33
    public final void g(long j) {
        i(new r9(this, j));
    }

    public final void h(List list) {
        q72 q72Var;
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            q72Var = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            PlaybackState playbackState = ((MediaController) obj).getPlaybackState();
            if (playbackState != null && playbackState.getState() == 3) {
                break;
            }
        }
        MediaController mediaController = (MediaController) obj;
        if (mediaController == null) {
            mediaController = (MediaController) v70.w0(list);
        }
        MediaSession.Token sessionToken = mediaController != null ? mediaController.getSessionToken() : null;
        MediaController mediaController2 = this.g;
        if (!x92.j(sessionToken, mediaController2 != null ? mediaController2.getSessionToken() : null)) {
            MediaController mediaController3 = this.g;
            w9 w9Var = this.n;
            if (mediaController3 != null) {
                mediaController3.unregisterCallback(w9Var);
            }
            this.g = mediaController;
            gr4 gr4Var = this.b;
            if (mediaController != null) {
                mediaController.registerCallback(w9Var, (Handler) gr4Var.getValue());
            }
            q72 q72Var2 = this.h;
            x9 x9Var = this.i;
            if (q72Var2 != null) {
                try {
                    q72Var2.K(x9Var);
                } catch (RuntimeException unused) {
                }
            }
            this.h = null;
            if (mediaController != null) {
                try {
                    q72 q72Var3 = new q72(this.a, MediaSessionCompat$Token.a(mediaController.getSessionToken()));
                    q72Var3.D(x9Var, (Handler) gr4Var.getValue());
                    q72Var = q72Var3;
                } catch (RuntimeException unused2) {
                }
            }
            this.h = q72Var;
        }
        j();
    }

    public final void i(zf1 zf1Var) {
        ((Handler) this.b.getValue()).post(new u9(zf1Var, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Type inference failed for: r7v1, types: [zb3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            r25 = this;
            r0 = r25
            android.media.session.MediaController r1 = r0.g
            r2 = 0
            if (r1 == 0) goto Lbc
            android.media.session.PlaybackState r3 = r1.getPlaybackState()
            android.media.MediaMetadata r4 = r1.getMetadata()
            java.lang.String r5 = r1.getPackageName()
            r5.getClass()
            zb3 r4 = defpackage.y33.c(r4, r5, r3)
            if (r4 == 0) goto Lbc
            java.util.List r1 = r1.getQueue()     // Catch: java.lang.RuntimeException -> L21
            goto L22
        L21:
            r1 = r2
        L22:
            if (r1 != 0) goto L26
            s31 r1 = defpackage.s31.o
        L26:
            java.util.Iterator r5 = r1.iterator()
            r6 = 0
        L2b:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L49
            java.lang.Object r7 = r5.next()
            android.media.session.MediaSession$QueueItem r7 = (android.media.session.MediaSession.QueueItem) r7
            if (r3 == 0) goto L46
            long r7 = r7.getQueueId()
            long r9 = r3.getActiveQueueItemId()
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L46
            goto L4a
        L46:
            int r6 = r6 + 1
            goto L2b
        L49:
            r6 = -1
        L4a:
            q72 r3 = r0.h     // Catch: java.lang.RuntimeException -> L53
            java.lang.Boolean r3 = defpackage.y33.g(r3)     // Catch: java.lang.RuntimeException -> L53
            r21 = r3
            goto L55
        L53:
            r21 = r2
        L55:
            q72 r3 = r0.h     // Catch: java.lang.RuntimeException -> L5e
            u04 r3 = defpackage.y33.e(r3)     // Catch: java.lang.RuntimeException -> L5e
            r22 = r3
            goto L60
        L5e:
            r22 = r2
        L60:
            int r3 = r6 + (-1)
            java.lang.Object r3 = defpackage.v70.x0(r3, r1)
            android.media.session.MediaSession$QueueItem r3 = (android.media.session.MediaSession.QueueItem) r3
            if (r3 == 0) goto L7d
            if (r6 <= 0) goto L6d
            goto L6e
        L6d:
            r3 = r2
        L6e:
            if (r3 == 0) goto L7d
            android.media.MediaDescription r3 = r3.getDescription()
            if (r3 == 0) goto L7d
            android.graphics.Bitmap r3 = r3.getIconBitmap()
            r23 = r3
            goto L7f
        L7d:
            r23 = r2
        L7f:
            int r3 = r6 + 1
            java.lang.Object r1 = defpackage.v70.x0(r3, r1)
            android.media.session.MediaSession$QueueItem r1 = (android.media.session.MediaSession.QueueItem) r1
            if (r1 == 0) goto L99
            if (r6 < 0) goto L8c
            goto L8d
        L8c:
            r1 = r2
        L8d:
            if (r1 == 0) goto L99
            android.media.MediaDescription r1 = r1.getDescription()
            if (r1 == 0) goto L99
            android.graphics.Bitmap r2 = r1.getIconBitmap()
        L99:
            r24 = r2
            java.lang.String r8 = r4.a
            java.lang.String r9 = r4.b
            java.lang.String r10 = r4.c
            boolean r11 = r4.d
            android.graphics.Bitmap r12 = r4.e
            long r13 = r4.f
            long r1 = r4.g
            long r5 = r4.h
            float r3 = r4.i
            boolean r4 = r4.j
            zb3 r7 = new zb3
            r15 = r1
            r19 = r3
            r20 = r4
            r17 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r15, r17, r19, r20, r21, r22, r23, r24)
            r2 = r7
        Lbc:
            kn4 r0 = r0.e
            r0.j(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9.j():void");
    }

    @Override // defpackage.x33
    public final void next() {
        i(new q9(this, (byte) 1));
    }

    @Override // defpackage.x33
    public final void previous() {
        i(new q9(this, (byte) 4));
    }
}
