package defpackage;

import android.os.Process;
import java.util.List;
/* compiled from: PG */
/* renamed from: feg  reason: default package */
/* loaded from: classes.dex */
public final class feg implements fdc {
    private final ewi a = new ewi(evx.b, "com.google.android.dialer", "com.google.android.dialer.extensions.GoogleDialtactsActivity", Process.myUserHandle().getIdentifier(), null, 0.0f, 48);
    private final ewi b = new ewi(evx.b, "com.google.android.GoogleCamera", "com.android.camera.CameraLauncher", Process.myUserHandle().getIdentifier(), null, 0.0f, 48);

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        ogo.e(ewxVar, "predictionUpdate");
        List list = ewxVar.b;
        list.remove(this.a);
        list.remove(this.b);
        list.add(0, this.a);
        list.add(1, this.b);
        return ewxVar;
    }
}
