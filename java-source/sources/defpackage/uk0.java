package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import com.siddastic.launcher.core.data.notifications.DotsListenerService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uk0 extends ContentObserver {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk0(xp4 xp4Var) {
        super(new Handler());
        this.b = xp4Var;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case u42.s /* 0 */:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.a) {
            case 1:
                ((DotsListenerService) this.b).x = null;
                n70 n70Var = ((DotsListenerService) this.b).v;
                if (n70Var != null) {
                    n70Var.b();
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((i10) this.b).c(t45.a);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk0(i10 i10Var, Handler handler) {
        super(handler);
        this.b = i10Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk0(DotsListenerService dotsListenerService) {
        super(null);
        this.b = dotsListenerService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case u42.s /* 0 */:
                xp4 xp4Var = (xp4) this.b;
                if (xp4Var.b && (cursor = xp4Var.c) != null && !cursor.isClosed()) {
                    xp4Var.a = xp4Var.c.requery();
                    break;
                }
                break;
            default:
                super.onChange(z);
                break;
        }
    }
}
