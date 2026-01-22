package defpackage;

import android.hardware.camera2.params.Face;
import android.media.Image;
import android.media.ImageReader;
import java.nio.ByteBuffer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: htu  reason: default package */
/* loaded from: classes.dex */
public final class htu implements ImageReader.OnImageAvailableListener {
    final /* synthetic */ htv a;

    public htu(htv htvVar) {
        this.a = htvVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image acquireLatestImage;
        gsc gscVar;
        if (this.a.c != null && (acquireLatestImage = imageReader.acquireLatestImage()) != null) {
            Image.Plane plane = acquireLatestImage.getPlanes()[0];
            ByteBuffer buffer = plane.getBuffer();
            long epochMilli = hnd.K().toEpochMilli();
            if (buffer != null) {
                htk htkVar = new htk(buffer, acquireLatestImage.getWidth(), acquireLatestImage.getHeight(), plane.getRowStride());
                btl btlVar = this.a.c;
                htg htgVar = new htg();
                htgVar.c = htkVar;
                htgVar.b(epochMilli);
                Face face = this.a.a;
                if (face == null) {
                    gscVar = null;
                } else {
                    gscVar = new gsc(face);
                }
                htgVar.b = gscVar;
                btlVar.a(htgVar.a());
                acquireLatestImage.close();
                return;
            }
            throw new NullPointerException("Null buffer");
        }
    }
}
