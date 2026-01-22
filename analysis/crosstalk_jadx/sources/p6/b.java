package p6;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final RenderScript f12627a;

    /* renamed from: b  reason: collision with root package name */
    private final ScriptIntrinsicYuvToRGB f12628b;

    /* renamed from: c  reason: collision with root package name */
    private ByteBuffer f12629c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f12630d;

    /* renamed from: e  reason: collision with root package name */
    private Allocation f12631e;

    /* renamed from: f  reason: collision with root package name */
    private Allocation f12632f;

    public b(Context context) {
        k.e(context, "context");
        RenderScript create = RenderScript.create(context);
        this.f12627a = create;
        this.f12628b = ScriptIntrinsicYuvToRGB.create(create, Element.U8_4(create));
        this.f12630d = new byte[0];
    }

    private final boolean a(Image image, a aVar) {
        Allocation allocation = this.f12631e;
        if (allocation != null) {
            k.b(allocation);
            if (allocation.getType().getX() == image.getWidth()) {
                Allocation allocation2 = this.f12631e;
                k.b(allocation2);
                if (allocation2.getType().getY() == image.getHeight()) {
                    Allocation allocation3 = this.f12631e;
                    k.b(allocation3);
                    if (allocation3.getType().getYuv() == aVar.c() && this.f12630d.length != aVar.b().capacity()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final synchronized void b(Image image, Bitmap output) {
        k.e(image, "image");
        k.e(output, "output");
        a aVar = new a(image, this.f12629c);
        this.f12629c = aVar.b();
        if (a(image, aVar)) {
            RenderScript renderScript = this.f12627a;
            this.f12631e = Allocation.createTyped(this.f12627a, new Type.Builder(renderScript, Element.U8(renderScript)).setX(image.getWidth()).setY(image.getHeight()).setYuvFormat(aVar.c()).create(), 1);
            this.f12630d = new byte[aVar.b().capacity()];
            RenderScript renderScript2 = this.f12627a;
            this.f12632f = Allocation.createTyped(this.f12627a, new Type.Builder(renderScript2, Element.RGBA_8888(renderScript2)).setX(image.getWidth()).setY(image.getHeight()).create(), 1);
        }
        aVar.b().get(this.f12630d);
        Allocation allocation = this.f12631e;
        k.b(allocation);
        allocation.copyFrom(this.f12630d);
        Allocation allocation2 = this.f12631e;
        k.b(allocation2);
        allocation2.copyFrom(this.f12630d);
        this.f12628b.setInput(this.f12631e);
        this.f12628b.forEach(this.f12632f);
        Allocation allocation3 = this.f12632f;
        k.b(allocation3);
        allocation3.copyTo(output);
    }
}
