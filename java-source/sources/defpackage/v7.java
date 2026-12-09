package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class v7 extends ah1 implements bg1 {
    public static final v7 v = new v7(1, sv0.class, "bondedOf", "bondedOf(Landroid/bluetooth/BluetoothAdapter;)Ljava/util/Set;", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) obj;
        bluetoothAdapter.getClass();
        x31 x31Var = x31.o;
        try {
            Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
            return bondedDevices == null ? x31Var : bondedDevices;
        } catch (SecurityException unused) {
            return x31Var;
        }
    }
}
