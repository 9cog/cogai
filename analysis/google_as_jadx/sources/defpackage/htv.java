package defpackage;

import android.hardware.camera2.params.Face;
import android.media.ImageReader;
import android.view.Surface;
/* compiled from: PG */
/* renamed from: htv  reason: default package */
/* loaded from: classes.dex */
public final class htv implements htt {
    public Face a;
    final ImageReader.OnImageAvailableListener b = new htu(this);
    public btl c;
    private ImageReader d;

    @Override // defpackage.htt
    public final Surface a() {
        return this.d.getSurface();
    }

    @Override // defpackage.htt
    public final void b() {
        this.c = null;
    }

    @Override // defpackage.htt
    public final void c(Face face) {
        this.a = face;
    }

    @Override // defpackage.htt
    public final void d() {
        btl btlVar = this.c;
        if (btlVar != null) {
            btlVar.b();
        }
    }

    @Override // defpackage.htt
    public final void e(btl btlVar, htm htmVar) {
        this.c = btlVar;
        ImageReader newInstance = ImageReader.newInstance(htmVar.d, htmVar.e, 35, 3);
        this.d = newInstance;
        newInstance.setOnImageAvailableListener(this.b, null);
    }
}
