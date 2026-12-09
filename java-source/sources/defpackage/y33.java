package defpackage;

import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class y33 {
    public static boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static int b(Object... objArr) {
        return Objects.hash(objArr);
    }

    public static final zb3 c(MediaMetadata mediaMetadata, String str, PlaybackState playbackState) {
        try {
            return d(mediaMetadata, str, playbackState);
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r13 < 0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.zb3 d(android.media.MediaMetadata r21, java.lang.String r22, android.media.session.PlaybackState r23) {
        /*
            r0 = r21
            r1 = 0
            if (r0 != 0) goto L6
            goto L16
        L6:
            java.lang.String r2 = "android.media.metadata.TITLE"
            java.lang.String r2 = r0.getString(r2)
            if (r2 != 0) goto L17
            java.lang.String r2 = "android.media.metadata.DISPLAY_TITLE"
            java.lang.String r2 = r0.getString(r2)
            if (r2 != 0) goto L17
        L16:
            return r1
        L17:
            r4 = r2
            java.lang.String r2 = "android.media.metadata.ARTIST"
            java.lang.String r2 = r0.getString(r2)
            if (r2 != 0) goto L26
            java.lang.String r2 = "android.media.metadata.DISPLAY_SUBTITLE"
            java.lang.String r2 = r0.getString(r2)
        L26:
            r5 = r2
            r2 = 1
            r3 = 0
            if (r23 == 0) goto L34
            int r6 = r23.getState()
            r7 = 3
            if (r6 != r7) goto L34
            r7 = r2
            goto L35
        L34:
            r7 = r3
        L35:
            java.lang.String r6 = "android.media.metadata.ALBUM_ART"
            android.graphics.Bitmap r6 = r0.getBitmap(r6)
            if (r6 != 0) goto L43
            java.lang.String r6 = "android.media.metadata.ART"
            android.graphics.Bitmap r6 = r0.getBitmap(r6)
        L43:
            r8 = r6
            java.lang.String r6 = "android.media.metadata.DURATION"
            long r9 = r0.getLong(r6)
            r11 = 0
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 >= 0) goto L51
            r9 = r11
        L51:
            if (r23 == 0) goto L5b
            long r13 = r23.getPosition()
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 >= 0) goto L5c
        L5b:
            r13 = r11
        L5c:
            if (r23 == 0) goto L73
            long r15 = r23.getLastPositionUpdateTime()
            java.lang.Long r0 = java.lang.Long.valueOf(r15)
            int r6 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            if (r6 <= 0) goto L6b
            goto L6c
        L6b:
            r0 = r1
        L6c:
            if (r0 == 0) goto L73
            long r15 = r0.longValue()
            goto L77
        L73:
            long r15 = android.os.SystemClock.elapsedRealtime()
        L77:
            if (r23 == 0) goto L8f
            float r0 = r23.getPlaybackSpeed()
            java.lang.Float r6 = java.lang.Float.valueOf(r0)
            r17 = 0
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 <= 0) goto L88
            r1 = r6
        L88:
            if (r1 == 0) goto L8f
            float r0 = r1.floatValue()
            goto L91
        L8f:
            r0 = 1065353216(0x3f800000, float:1.0)
        L91:
            if (r23 == 0) goto La0
            long r17 = r23.getActions()
            r19 = 256(0x100, double:1.265E-321)
            long r17 = r17 & r19
            int r1 = (r17 > r11 ? 1 : (r17 == r11 ? 0 : -1))
            if (r1 == 0) goto La0
            goto La1
        La0:
            r2 = r3
        La1:
            zb3 r3 = new zb3
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r6 = r22
            r11 = r13
            r13 = r15
            r15 = r0
            r16 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r13, r15, r16, r17, r18, r19, r20)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y33.d(android.media.MediaMetadata, java.lang.String, android.media.session.PlaybackState):zb3");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.u04 e(defpackage.q72 r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L68
            java.lang.Object r5 = r5.p
            android.support.v4.media.session.a r5 = (android.support.v4.media.session.a) r5
            android.support.v4.media.session.MediaSessionCompat$Token r1 = r5.e
            g32 r1 = r1.b()
            if (r1 == 0) goto L68
            android.support.v4.media.session.MediaSessionCompat$Token r5 = r5.e
            g32 r1 = r5.b()
            if (r1 == 0) goto L53
            g32 r5 = r5.b()     // Catch: android.os.RemoteException -> L4b
            e32 r5 = (defpackage.e32) r5     // Catch: android.os.RemoteException -> L4b
            r5.getClass()     // Catch: android.os.RemoteException -> L4b
            android.os.Parcel r1 = android.os.Parcel.obtain()     // Catch: android.os.RemoteException -> L4b
            android.os.Parcel r2 = android.os.Parcel.obtain()     // Catch: android.os.RemoteException -> L4b
            java.lang.String r3 = "android.support.v4.media.session.IMediaSession"
            r1.writeInterfaceToken(r3)     // Catch: java.lang.Throwable -> L43
            android.os.IBinder r5 = r5.d     // Catch: java.lang.Throwable -> L43
            r3 = 37
            r4 = 0
            r5.transact(r3, r1, r2, r4)     // Catch: java.lang.Throwable -> L43
            r2.readException()     // Catch: java.lang.Throwable -> L43
            int r5 = r2.readInt()     // Catch: java.lang.Throwable -> L43
            r2.recycle()     // Catch: android.os.RemoteException -> L4b
            r1.recycle()     // Catch: android.os.RemoteException -> L4b
            goto L54
        L43:
            r5 = move-exception
            r2.recycle()     // Catch: android.os.RemoteException -> L4b
            r1.recycle()     // Catch: android.os.RemoteException -> L4b
            throw r5     // Catch: android.os.RemoteException -> L4b
        L4b:
            r5 = move-exception
            java.lang.String r1 = "MediaControllerCompat"
            java.lang.String r2 = "Dead object in getRepeatMode."
            android.util.Log.e(r1, r2, r5)
        L53:
            r5 = -1
        L54:
            if (r5 == 0) goto L66
            r1 = 1
            if (r5 == r1) goto L63
            r1 = 2
            if (r5 == r1) goto L60
            r1 = 3
            if (r5 == r1) goto L60
            goto L68
        L60:
            u04 r0 = defpackage.u04.p
            goto L68
        L63:
            u04 r0 = defpackage.u04.q
            goto L68
        L66:
            u04 r0 = defpackage.u04.o
        L68:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y33.e(q72):u04");
    }

    public static void f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        kp.t(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Boolean g(defpackage.q72 r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L62
            java.lang.Object r5 = r5.p
            android.support.v4.media.session.a r5 = (android.support.v4.media.session.a) r5
            android.support.v4.media.session.MediaSessionCompat$Token r1 = r5.e
            g32 r1 = r1.b()
            if (r1 == 0) goto L62
            android.support.v4.media.session.MediaSessionCompat$Token r5 = r5.e
            g32 r1 = r5.b()
            if (r1 == 0) goto L53
            g32 r5 = r5.b()     // Catch: android.os.RemoteException -> L4b
            e32 r5 = (defpackage.e32) r5     // Catch: android.os.RemoteException -> L4b
            r5.getClass()     // Catch: android.os.RemoteException -> L4b
            android.os.Parcel r1 = android.os.Parcel.obtain()     // Catch: android.os.RemoteException -> L4b
            android.os.Parcel r2 = android.os.Parcel.obtain()     // Catch: android.os.RemoteException -> L4b
            java.lang.String r3 = "android.support.v4.media.session.IMediaSession"
            r1.writeInterfaceToken(r3)     // Catch: java.lang.Throwable -> L43
            android.os.IBinder r5 = r5.d     // Catch: java.lang.Throwable -> L43
            r3 = 47
            r4 = 0
            r5.transact(r3, r1, r2, r4)     // Catch: java.lang.Throwable -> L43
            r2.readException()     // Catch: java.lang.Throwable -> L43
            int r5 = r2.readInt()     // Catch: java.lang.Throwable -> L43
            r2.recycle()     // Catch: android.os.RemoteException -> L4b
            r1.recycle()     // Catch: android.os.RemoteException -> L4b
            goto L54
        L43:
            r5 = move-exception
            r2.recycle()     // Catch: android.os.RemoteException -> L4b
            r1.recycle()     // Catch: android.os.RemoteException -> L4b
            throw r5     // Catch: android.os.RemoteException -> L4b
        L4b:
            r5 = move-exception
            java.lang.String r1 = "MediaControllerCompat"
            java.lang.String r2 = "Dead object in getShuffleMode."
            android.util.Log.e(r1, r2, r5)
        L53:
            r5 = -1
        L54:
            if (r5 == 0) goto L60
            r1 = 1
            if (r5 == r1) goto L5d
            r1 = 2
            if (r5 == r1) goto L5d
            goto L62
        L5d:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L62
        L60:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y33.g(q72):java.lang.Boolean");
    }
}
