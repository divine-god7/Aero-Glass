package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vf4 {
    public static final /* synthetic */ vf4 a = new vf4();
    public static final NativeSharedCounter b;

    static {
        System.loadLibrary("datastore_shared_counter");
        b = new NativeSharedCounter();
    }

    public static wf4 a(ParcelFileDescriptor parcelFileDescriptor) {
        NativeSharedCounter nativeSharedCounter = b;
        if (nativeSharedCounter == null) {
            kp.w("DataStore failed to load the native library to create SharedCounter.");
            return null;
        }
        int fd = parcelFileDescriptor.getFd();
        if (nativeSharedCounter.nativeTruncateFile(fd) != 0) {
            throw new IOException("Failed to truncate counter file");
        }
        long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
        if (nativeCreateSharedCounter >= 0) {
            return new wf4(nativeSharedCounter, nativeCreateSharedCounter);
        }
        throw new IOException("Failed to mmap counter file");
    }
}
