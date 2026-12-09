package defpackage;

import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sw6 {
    public static IOException a(File file, IOException iOException) {
        file.getClass();
        return file.exists() ? file.isFile() ? file.canRead() ? file.canWrite() ? c(file, iOException) : c(file, iOException) : file.canWrite() ? c(file, iOException) : c(file, iOException) : file.canRead() ? file.canWrite() ? c(file, iOException) : c(file, iOException) : file.canWrite() ? c(file, iOException) : c(file, iOException) : c(file, iOException);
    }

    public static IOException b(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        return new IOException(sb.toString(), iOException);
    }

    public static IOException c(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        return parentFile == null ? b(file, iOException) : parentFile.exists() ? parentFile.isFile() ? parentFile.canRead() ? parentFile.canWrite() ? b(file, iOException) : b(file, iOException) : parentFile.canWrite() ? b(file, iOException) : b(file, iOException) : parentFile.canRead() ? parentFile.canWrite() ? b(file, iOException) : b(file, iOException) : parentFile.canWrite() ? b(file, iOException) : b(file, iOException) : b(file, iOException);
    }
}
