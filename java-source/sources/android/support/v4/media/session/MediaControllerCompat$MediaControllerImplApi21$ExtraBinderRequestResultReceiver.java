package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import defpackage.e32;
import defpackage.f32;
import defpackage.g32;
import defpackage.i75;
import defpackage.nm3;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
class MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver extends ResultReceiver {
    public WeakReference o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [g32] */
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        e32 e32Var;
        a aVar = (a) this.o.get();
        if (aVar == null || bundle == null) {
            return;
        }
        synchronized (aVar.b) {
            MediaSessionCompat$Token mediaSessionCompat$Token = aVar.e;
            IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
            int i2 = f32.d;
            i75 i75Var = null;
            if (binder == null) {
                e32Var = null;
            } else {
                IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof g32)) {
                    e32 e32Var2 = new e32();
                    e32Var2.d = binder;
                    e32Var = e32Var2;
                } else {
                    e32Var = (g32) queryLocalInterface;
                }
            }
            synchronized (mediaSessionCompat$Token.o) {
                mediaSessionCompat$Token.q = e32Var;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token2 = aVar.e;
            try {
                Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
                if (bundle2 != null) {
                    bundle2.setClassLoader(nm3.class.getClassLoader());
                    Parcelable parcelable = bundle2.getParcelable("a");
                    if (!(parcelable instanceof ParcelImpl)) {
                        throw new IllegalArgumentException("Invalid parcel");
                    }
                    i75Var = ((ParcelImpl) parcelable).o;
                }
            } catch (RuntimeException unused) {
            }
            synchronized (mediaSessionCompat$Token2.o) {
                mediaSessionCompat$Token2.r = i75Var;
            }
            aVar.a();
        }
    }
}
