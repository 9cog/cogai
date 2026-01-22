package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.camera2.params.Face;
import android.os.Trace;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: htw  reason: default package */
/* loaded from: classes.dex */
final class htw implements Allocation.OnBufferAvailableListener, htt {
    int a;
    int b;
    long c;
    final AtomicBoolean d;
    private final RenderScript e;
    private final ScriptIntrinsicYuvToRGB f;
    private Face g;
    private Allocation h;
    private Allocation i;
    private long j;
    private btl k;

    public htw(Context context) {
        RenderScript create = RenderScript.create(context);
        this.e = create;
        this.f = ScriptIntrinsicYuvToRGB.create(create, Element.U8_4(create));
        this.j = 0L;
        this.d = new AtomicBoolean(false);
    }

    @Override // defpackage.htt
    public final Surface a() {
        return this.i.getSurface();
    }

    @Override // defpackage.htt
    public final void b() {
        this.k = null;
        this.c = 0L;
    }

    @Override // defpackage.htt
    public final void c(Face face) {
        this.g = face;
    }

    @Override // defpackage.htt
    public final void d() {
        this.d.set(false);
        btl btlVar = this.k;
        if (btlVar != null) {
            btlVar.b();
        }
    }

    @Override // defpackage.htt
    public final void e(btl btlVar, htm htmVar) {
        this.d.set(true);
        this.k = btlVar;
        this.a = htmVar.d;
        this.b = htmVar.e;
        this.c = htmVar.a;
        RenderScript renderScript = this.e;
        Allocation createTyped = Allocation.createTyped(this.e, new Type.Builder(renderScript, Element.YUV(renderScript)).setX(this.b).setY(this.a).setYuvFormat(35).create(), 33);
        this.i = createTyped;
        createTyped.setOnBufferAvailableListener(this);
        RenderScript renderScript2 = this.e;
        this.h = Allocation.createTyped(this.e, new Type.Builder(renderScript2, Element.RGBA_8888(renderScript2)).setX(this.b).setY(this.a).create(), 1);
        this.f.setInput(this.i);
    }

    @Override // android.renderscript.Allocation.OnBufferAvailableListener
    public final void onBufferAvailable(Allocation allocation) {
        Trace.beginSection("YUVtoRGB");
        this.i.ioReceive();
        if (this.k != null && this.d.get()) {
            long epochMilli = hnd.K().toEpochMilli();
            if (epochMilli - this.j >= this.c) {
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(this.b, this.a, Bitmap.Config.ARGB_8888);
                    this.f.forEach(this.h);
                    this.h.copyTo(createBitmap);
                    this.j = epochMilli;
                    if (this.k != null) {
                        htg htgVar = new htg();
                        htgVar.a = createBitmap;
                        htgVar.b(epochMilli);
                        Face face = this.g;
                        if (face != null) {
                            htgVar.b = new gsc(face);
                        }
                        this.k.a(htgVar.a());
                    }
                    createBitmap.recycle();
                } finally {
                    Trace.endSection();
                }
            }
        }
    }
}
