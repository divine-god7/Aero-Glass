package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.PowerManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hy4 implements SensorEventListener {
    public final Context a;
    public final el1 b;
    public final SensorManager c;
    public final da1 d;
    public final float[] e;
    public final float[] f;
    public boolean g;

    public hy4(Context context, el1 el1Var) {
        context.getClass();
        el1Var.getClass();
        this.a = context;
        this.b = el1Var;
        this.c = (SensorManager) context.getSystemService(SensorManager.class);
        da1 da1Var = new da1();
        long j = el1.b;
        da1Var.o = Float.intBitsToFloat((int) (j >> 32));
        da1Var.p = Float.intBitsToFloat((int) (j & 4294967295L));
        this.d = da1Var;
        this.e = new float[9];
        this.f = new float[3];
    }

    public final void a(mo1 mo1Var) {
        Sensor defaultSensor;
        SensorManager sensorManager = this.c;
        if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(15)) == null) {
            return;
        }
        Context context = this.a;
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        boolean z = false;
        boolean z2 = powerManager != null && powerManager.isPowerSaveMode();
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
            z = true;
        }
        if (mo1Var.compareTo(mo1.q) < 0 || z2 || z || this.g) {
            return;
        }
        this.g = sensorManager.registerListener(this, defaultSensor, 60000);
    }

    public final void b() {
        if (this.g) {
            SensorManager sensorManager = this.c;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            this.g = false;
            int i = el1.c;
            this.b.a(el1.b);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        sensor.getClass();
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        long floatToRawIntBits;
        sensorEvent.getClass();
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.e;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        float[] fArr3 = this.f;
        SensorManager.getOrientation(fArr2, fArr3);
        float f = fArr3[2];
        float f2 = fArr3[1];
        float abs = Math.abs(f);
        da1 da1Var = this.d;
        if (abs <= Float.MAX_VALUE && Math.abs(f2) <= Float.MAX_VALUE) {
            long j = el1.b;
            float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - (b33.x(f / 0.6f, -1.0f, 1.0f) * 0.8f);
            float x = (b33.x(f2 / 0.6f, -1.0f, 1.0f) * 0.6f) + Float.intBitsToFloat((int) (j & 4294967295L));
            float f3 = da1Var.o;
            da1Var.o = ((intBitsToFloat - f3) * 0.15f) + f3;
            float f4 = da1Var.p;
            da1Var.p = ((x - f4) * 0.15f) + f4;
        }
        float f5 = da1Var.o;
        float f6 = da1Var.p;
        float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
        if (sqrt < 1.0E-4f) {
            floatToRawIntBits = el1.b;
        } else {
            float f7 = da1Var.o / sqrt;
            float f8 = da1Var.p / sqrt;
            floatToRawIntBits = (Float.floatToRawIntBits(f8) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32);
        }
        this.b.a(floatToRawIntBits);
    }
}
