package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p63 extends Binder implements j32 {
    public final /* synthetic */ MultiInstanceInvalidationService d;

    public p63(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.d = multiInstanceInvalidationService;
        attachInterface(this, j32.b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        q63 q63Var;
        String str = j32.b;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i3 = 0;
        i32 i32Var = null;
        i32 i32Var2 = null;
        if (i == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(i32.a);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof i32)) {
                    h32 h32Var = new h32();
                    h32Var.d = readStrongBinder;
                    i32Var = h32Var;
                } else {
                    i32Var = (i32) queryLocalInterface;
                }
            }
            String readString = parcel.readString();
            i32Var.getClass();
            if (readString != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.d;
                synchronized (multiInstanceInvalidationService.q) {
                    try {
                        int i4 = multiInstanceInvalidationService.o + 1;
                        multiInstanceInvalidationService.o = i4;
                        if (multiInstanceInvalidationService.q.register(i32Var, Integer.valueOf(i4))) {
                            multiInstanceInvalidationService.p.put(Integer.valueOf(i4), readString);
                            i3 = i4;
                        } else {
                            multiInstanceInvalidationService.o--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(i32.a);
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof i32)) {
                    h32 h32Var2 = new h32();
                    h32Var2.d = readStrongBinder2;
                    i32Var2 = h32Var2;
                } else {
                    i32Var2 = (i32) queryLocalInterface2;
                }
            }
            int readInt = parcel.readInt();
            i32Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.d;
            synchronized (multiInstanceInvalidationService2.q) {
                multiInstanceInvalidationService2.q.unregister(i32Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int readInt2 = parcel.readInt();
        String[] createStringArray = parcel.createStringArray();
        createStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.d;
        synchronized (multiInstanceInvalidationService3.q) {
            String str2 = (String) multiInstanceInvalidationService3.p.get(Integer.valueOf(readInt2));
            if (str2 == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
            } else {
                int beginBroadcast = multiInstanceInvalidationService3.q.beginBroadcast();
                while (true) {
                    q63Var = multiInstanceInvalidationService3.q;
                    if (i3 >= beginBroadcast) {
                        break;
                    }
                    try {
                        Object broadcastCookie = q63Var.getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int intValue = num.intValue();
                        String str3 = (String) multiInstanceInvalidationService3.p.get(num);
                        if (readInt2 != intValue && str2.equals(str3)) {
                            try {
                                ((i32) multiInstanceInvalidationService3.q.getBroadcastItem(i3)).t(createStringArray);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i3++;
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService3.q.finishBroadcast();
                        throw th2;
                    }
                }
                q63Var.finishBroadcast();
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
