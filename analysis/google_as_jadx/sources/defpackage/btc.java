package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: btc  reason: default package */
/* loaded from: classes.dex */
public final class btc implements SensorEventListener {
    final /* synthetic */ btd a;
    private final /* synthetic */ int b;

    public btc(btd btdVar, int i) {
        this.b = i;
        this.a = btdVar;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (this.b != 0) {
            if (sensorEvent.sensor.getType() == 8 && sensorEvent.values[0] < 0.1f) {
                ((lpe) btd.a.l().j("com/google/android/apps/miphone/aiai/attention/sensors/impl/SensorMonitorImpl$1", "onSensorChanged", 93, "SensorMonitorImpl.java")).s("isProximityNear detected!");
                pac pacVar = this.a.e;
                if (pacVar != null) {
                    ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 303, "AttentionCheckService.java")).s("proximity!");
                    AttentionCheckService attentionCheckService = (AttentionCheckService) pacVar.a;
                    attentionCheckService.t = 0;
                    attentionCheckService.u.b = -2;
                    attentionCheckService.d(0);
                }
            }
        } else if (sensorEvent.sensor.getType() != 1) {
        } else {
            btb btbVar = this.a.b;
            float[] fArr = sensorEvent.values;
            int length = fArr.length;
            if (length < 2) {
                ((lpe) ((lpe) btb.a.g()).j("com/google/android/apps/miphone/aiai/attention/sensors/impl/InHandsMotionDetector", "isMotion", 37, "InHandsMotionDetector.java")).t("Wrong input. Expecting 3 values, but received: %s", length);
            } else if (!btbVar.c) {
                btbVar.c = true;
                btbVar.a(fArr);
            } else {
                double pow = Math.pow(fArr[0] - btbVar.d, 2.0d) + Math.pow(fArr[1] - btbVar.e, 2.0d) + Math.pow(fArr[2] - btbVar.f, 2.0d);
                ((lpe) btb.a.l().j("com/google/android/apps/miphone/aiai/attention/sensors/impl/InHandsMotionDetector", "isMotion", 50, "InHandsMotionDetector.java")).v("[Accel sensor changed] distance: %s", Double.valueOf(Math.sqrt(pow)));
                double d = btbVar.b;
                btbVar.a(fArr);
                btbVar.g = pow;
                if (pow > d) {
                    ((lpe) btd.a.l().j("com/google/android/apps/miphone/aiai/attention/sensors/impl/SensorMonitorImpl$2", "onSensorChanged", 115, "SensorMonitorImpl.java")).s("In-hands motion detected!");
                    pac pacVar2 = this.a.d;
                    if (pacVar2 != null) {
                        AttentionCheckService attentionCheckService2 = (AttentionCheckService) pacVar2.a;
                        if (attentionCheckService2.c.g) {
                            ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 330, "AttentionCheckService.java")).s("InHandsMotion!");
                            attentionCheckService2.t++;
                            attentionCheckService2.u.b = -3;
                            attentionCheckService2.d(1);
                        }
                        this.a.d = null;
                    }
                }
            }
            btd btdVar = this.a;
            btdVar.c = Math.max(btdVar.c, btdVar.b.g);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
