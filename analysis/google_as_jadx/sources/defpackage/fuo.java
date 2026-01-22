package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import com.google.android.libraries.sense.processor.vision.particle.HeuristicParticleExtractor;
/* compiled from: PG */
/* renamed from: fuo  reason: default package */
/* loaded from: classes.dex */
public final class fuo implements fuj {
    private static final lph a = flk.a;
    private final long b;

    public fuo(Context context) {
        this.b = TypedValue.applyDimension(1, 55.0f, context.getResources().getDisplayMetrics());
    }

    @Override // defpackage.fuj
    public final Rect a(Bitmap bitmap, nzn nznVar) {
        boolean z;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ParticleDetectorWrapperImpl", "performImageSelection", 94, "ParticleDetectorWrapperImpl.java")).K("Performing image selection. Bitmap: height=%d, width=%d. Enforcing min_image_size_px=%d", Integer.valueOf(bitmap.getHeight()), Integer.valueOf(bitmap.getWidth()), Long.valueOf(this.b));
        synchronized (HeuristicParticleExtractor.a) {
            z = true;
            if (!HeuristicParticleExtractor.b) {
                System.loadLibrary("particle-extractor_jni");
                HeuristicParticleExtractor.b = true;
            }
        }
        long nativeNew = HeuristicParticleExtractor.nativeNew();
        try {
            int[] nativeExtractFromBitmap = HeuristicParticleExtractor.nativeExtractFromBitmap(nativeNew, bitmap, Math.round(bitmap.getDensity() * 0.08267716f), 42, 33);
            int length = nativeExtractFromBitmap.length;
            if ((length & 3) != 0) {
                z = false;
            }
            hgz.aa(z);
            int i = length >> 2;
            Rect[] rectArr = new Rect[i];
            for (int i2 = 0; i2 < i; i2++) {
                Rect rect = new Rect();
                int i3 = i2 * 4;
                rect.left = nativeExtractFromBitmap[i3];
                rect.top = nativeExtractFromBitmap[i3 + 1];
                rect.right = rect.left + nativeExtractFromBitmap[i3 + 2];
                rect.bottom = rect.top + nativeExtractFromBitmap[i3 + 3];
                rectArr[i2] = rect;
            }
            HeuristicParticleExtractor.nativeClose(nativeNew);
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ParticleDetectorWrapperImpl", "performImageSelection", 99, "ParticleDetectorWrapperImpl.java")).t("Got %d images from particle detector", i);
            Rect rect2 = null;
            if (i > 0) {
                RectF rectF = new RectF();
                double d = 0.0d;
                for (int i4 = 0; i4 < i; i4++) {
                    Rect rect3 = rectArr[i4];
                    if (rect3.width() >= this.b && rect3.height() >= this.b) {
                        rectF.set(rect3);
                        double I = nznVar.I(rectF);
                        if (I > d) {
                            rect2 = rect3;
                            d = I;
                        }
                    }
                }
            }
            return rect2;
        } catch (Throwable th) {
            HeuristicParticleExtractor.nativeClose(nativeNew);
            throw th;
        }
    }
}
