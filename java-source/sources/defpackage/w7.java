package defpackage;

import android.bluetooth.BluetoothDevice;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class w7 extends ah1 implements bg1 {
    public static final w7 v = new w7(1, sv0.class, "levelOf", "levelOf(Landroid/bluetooth/BluetoothDevice;)I", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
        bluetoothDevice.getClass();
        int i = -1;
        try {
            Object invoke = BluetoothDevice.class.getMethod("getBatteryLevel", null).invoke(bluetoothDevice, null);
            Integer num = invoke instanceof Integer ? (Integer) invoke : null;
            if (num != null) {
                i = num.intValue();
            }
        } catch (ReflectiveOperationException | SecurityException unused) {
        }
        return Integer.valueOf(i);
    }
}
