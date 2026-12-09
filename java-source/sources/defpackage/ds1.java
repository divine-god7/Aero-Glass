package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ds1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ Context t;
    public final /* synthetic */ String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds1(Context context, String str, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = context;
        this.u = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((ds1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new ds1(this.t, this.u, ne0Var, (byte) 0);
            default:
                return new ds1(this.t, this.u, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        String str = this.u;
        Context context = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                try {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri parse = Uri.parse(str);
                    parse.getClass();
                    InputStream openInputStream = contentResolver.openInputStream(parse);
                    if (openInputStream == null) {
                        return null;
                    }
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream);
                        z8 z8Var = decodeStream != null ? new z8(decodeStream) : null;
                        openInputStream.close();
                        return z8Var;
                    } finally {
                    }
                } catch (IOException unused) {
                    return null;
                }
            default:
                u42.R(obj);
                return ps1.R(context, str);
        }
    }
}
