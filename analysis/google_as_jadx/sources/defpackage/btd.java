package defpackage;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
/* compiled from: PG */
/* renamed from: btd  reason: default package */
/* loaded from: classes.dex */
public final class btd implements bta {
    public static final lph a = fkz.a;
    public btb b;
    public pac d;
    public pac e;
    private final hdy f;
    private final SensorManager g;
    public double c = -1.0d;
    private final SensorEventListener h = new btc(this, 1);
    private final SensorEventListener i = new btc(this, 0);

    public btd(Context context, hdy hdyVar) {
        this.f = hdyVar;
        this.g = (SensorManager) context.getSystemService("sensor");
    }

    @Override // defpackage.bta
    public final double a() {
        return this.c;
    }

    @Override // defpackage.bta
    public final void b() {
        this.e = null;
        this.d = null;
        SensorManager sensorManager = this.g;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.h);
            this.g.unregisterListener(this.i);
        }
        this.c = -1.0d;
    }

    @Override // defpackage.bta
    public final void c(pac pacVar) {
        this.d = pacVar;
        this.b = new btb(((bsx) this.f.f()).i);
        SensorManager sensorManager = this.g;
        if (sensorManager != null) {
            sensorManager.registerListener(this.i, sensorManager.getDefaultSensor(1), 1);
        }
    }

    @Override // defpackage.bta
    public final void d(pac pacVar) {
        this.e = pacVar;
        SensorManager sensorManager = this.g;
        if (sensorManager != null) {
            sensorManager.registerListener(this.h, sensorManager.getDefaultSensor(8), 1);
        }
    }
}
