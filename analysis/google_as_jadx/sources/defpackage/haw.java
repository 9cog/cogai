package defpackage;

import android.graphics.Bitmap;
import com.google.android.libraries.vision.visionkit.pipeline.PipelineException;
import j$.time.Duration;
import j$.util.Optional;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: haw  reason: default package */
/* loaded from: classes.dex */
public final class haw implements hap, har {
    public static final lph a = fmh.a;
    private static final Duration h = Duration.ofSeconds(5);
    public man c;
    public man d;
    public final Set e;
    private final mar i;
    public final Object b = new Object();
    public kgn f = null;
    public kgr g = null;

    public haw(Set set, mar marVar) {
        this.e = set;
        this.i = marVar;
    }

    public static kgr e(kgn kgnVar) {
        kgr kgrVar = new kgr(kgnVar);
        long j = kgrVar.b;
        if (j != 0) {
            try {
                kgrVar.a.start(j);
                return kgrVar;
            } catch (PipelineException e) {
                throw new IllegalStateException("Pipeline did not start successfully.", e);
            }
        }
        throw new IllegalStateException("Pipeline has been closed or was not initialized");
    }

    private final Optional g(long j, Bitmap bitmap, kgu kguVar) {
        boolean z;
        kzi h2;
        Optional empty;
        synchronized (this.b) {
            if (this.g != null) {
                z = true;
            } else {
                z = false;
            }
            hgz.an(z, "VKP isn't initialized.");
            kgr kgrVar = this.g;
            long j2 = kgrVar.b;
            if (j2 != 0) {
                kgrVar.a.receiveProcessContext(j2, j, kguVar.toByteArray());
                if (kgrVar.b != 0) {
                    if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                        byte[] processBitmap = kgrVar.a.processBitmap(kgrVar.b, j, bitmap, bitmap.getWidth(), bitmap.getHeight(), 0, 0);
                        if (processBitmap == null) {
                            h2 = kyi.a;
                        } else {
                            try {
                                h2 = kzi.h((kgv) mnz.parseFrom(kgv.a, processBitmap, kgrVar.c));
                            } catch (mor e) {
                                throw new IllegalStateException("Could not parse results", e);
                            }
                        }
                        if (h2.e()) {
                            empty = Optional.of(h2.b());
                        } else {
                            empty = Optional.empty();
                        }
                    } else {
                        throw new IllegalArgumentException("Unsupported bitmap config ".concat(String.valueOf(String.valueOf(bitmap.getConfig()))));
                    }
                } else {
                    throw new IllegalStateException("Pipeline has been closed or was not initialized");
                }
            } else {
                throw new IllegalStateException("Pipeline has been closed or was not initialized");
            }
        }
        return empty;
    }

    @Override // defpackage.hap
    public final kgs a() {
        boolean z;
        kgs kgsVar;
        synchronized (this.b) {
            if (this.f != null) {
                z = true;
            } else {
                z = false;
            }
            hgz.an(z, "VKP isn't initialized.");
            kgsVar = this.f.a;
        }
        return kgsVar;
    }

    @Override // defpackage.hap
    public final mlm b(Bitmap bitmap, mlk mlkVar, long j) {
        Object ae;
        mns createBuilder = kgy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        kgy kgyVar = (kgy) createBuilder.b;
        kgyVar.b |= 1;
        kgyVar.c = true;
        if (mlkVar != null) {
            mmy byteString = mlkVar.toByteString();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            kgy kgyVar2 = (kgy) createBuilder.b;
            kgyVar2.b |= 2;
            kgyVar2.d = byteString;
        }
        mns createBuilder2 = kgl.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        kgl kglVar = (kgl) createBuilder2.b;
        kgy kgyVar3 = (kgy) createBuilder.m();
        kgyVar3.getClass();
        kglVar.d = kgyVar3;
        kglVar.c |= 1;
        mnu mnuVar = (mnu) kgu.a.createBuilder();
        mnuVar.as(kgl.b, (kgl) createBuilder2.m());
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        kgu.a((kgu) mnuVar.b);
        kgu kguVar = (kgu) mnuVar.m();
        mlm mlmVar = mlm.a;
        if (f()) {
            try {
                Optional g = g(j, bitmap, kguVar);
                if (g.isPresent()) {
                    Object obj = g.get();
                    mnx mnxVar = khb.b;
                    mnv mnvVar = (mnv) obj;
                    mnvVar.c(mnxVar);
                    if (mnvVar.i.n(mnxVar.d)) {
                        Object obj2 = g.get();
                        mnx mnxVar2 = khb.b;
                        mnv mnvVar2 = (mnv) obj2;
                        mnvVar2.c(mnxVar2);
                        Object k = mnvVar2.i.k(mnxVar2.d);
                        if (k == null) {
                            ae = mnxVar2.b;
                        } else {
                            ae = mnxVar2.ae(k);
                        }
                        kgz kgzVar = ((khb) ae).c;
                        if (kgzVar == null) {
                            kgzVar = kgz.a;
                        }
                        if ((kgzVar.b & 2) != 0) {
                            try {
                                mlm mlmVar2 = kgzVar.d;
                                if (mlmVar2 == null) {
                                    mlmVar2 = mlm.a;
                                }
                                return (mlm) mnz.parseFrom(mlm.a, mlmVar2.toByteArray(), mnl.a());
                            } catch (mor unused) {
                                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "ocrDetect", 249, "VisionkitPipelineImpl.java")).s("Error parsing DetectionBoxes proto.");
                                return mlmVar;
                            }
                        }
                        return mlmVar;
                    }
                }
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "ocrDetect", 253, "VisionkitPipelineImpl.java")).s("No ScreenResults detected.");
                return mlmVar;
            } catch (RuntimeException e) {
                ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "ocrDetect", (char) 236, "VisionkitPipelineImpl.java")).s("Unexpected error processing bitmap for OCR.");
                return mlmVar;
            }
        }
        ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "ocrDetect", 229, "VisionkitPipelineImpl.java")).s("VisionKit Pipeline is not initialized.");
        return mlmVar;
    }

    @Override // defpackage.hap
    public final mls c(Bitmap bitmap, mlk mlkVar, mlm mlmVar, mls mlsVar, long j) {
        Object ae;
        mns createBuilder = kgy.a.createBuilder();
        if (mlkVar != null) {
            mmy byteString = mlkVar.toByteString();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            kgy kgyVar = (kgy) createBuilder.b;
            kgyVar.b |= 2;
            kgyVar.d = byteString;
        }
        if (mlmVar != null) {
            mmy byteString2 = mlmVar.toByteString();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            kgy kgyVar2 = (kgy) createBuilder.b;
            kgyVar2.b |= 4;
            kgyVar2.e = byteString2;
        }
        if (mlsVar != null) {
            mmy byteString3 = mlsVar.toByteString();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            kgy kgyVar3 = (kgy) createBuilder.b;
            kgyVar3.b |= 8;
            kgyVar3.f = byteString3;
        }
        mns createBuilder2 = kgl.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        kgl kglVar = (kgl) createBuilder2.b;
        kgy kgyVar4 = (kgy) createBuilder.m();
        kgyVar4.getClass();
        kglVar.d = kgyVar4;
        kglVar.c |= 1;
        mnu mnuVar = (mnu) kgu.a.createBuilder();
        mnuVar.as(kgl.b, (kgl) createBuilder2.m());
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        kgu.a((kgu) mnuVar.b);
        kgu kguVar = (kgu) mnuVar.m();
        mns createBuilder3 = mls.a.createBuilder();
        mmy mmyVar = mmy.b;
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        mls mlsVar2 = (mls) createBuilder3.b;
        mmyVar.getClass();
        mlsVar2.b |= 1;
        mlsVar2.c = mmyVar;
        mls mlsVar3 = (mls) createBuilder3.m();
        if (f()) {
            try {
                Optional g = g(j, bitmap, kguVar);
                if (g.isPresent()) {
                    Object obj = g.get();
                    mnx mnxVar = khb.b;
                    mnv mnvVar = (mnv) obj;
                    mnvVar.c(mnxVar);
                    if (mnvVar.i.n(mnxVar.d)) {
                        Object obj2 = g.get();
                        mnx mnxVar2 = khb.b;
                        mnv mnvVar2 = (mnv) obj2;
                        mnvVar2.c(mnxVar2);
                        Object k = mnvVar2.i.k(mnxVar2.d);
                        if (k == null) {
                            ae = mnxVar2.b;
                        } else {
                            ae = mnxVar2.ae(k);
                        }
                        kgz kgzVar = ((khb) ae).c;
                        if (kgzVar == null) {
                            kgzVar = kgz.a;
                        }
                        if ((kgzVar.b & 1) != 0) {
                            mls mlsVar4 = kgzVar.c;
                            if (mlsVar4 == null) {
                                return mls.a;
                            }
                            return mlsVar4;
                        }
                        return mlsVar3;
                    }
                }
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "ocrRecognizeWithBoxAndDetection", 307, "VisionkitPipelineImpl.java")).s("No ScreenResults detected.");
                return mlsVar3;
            } catch (RuntimeException e) {
                ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "ocrRecognizeWithBoxAndDetection", (char) 297, "VisionkitPipelineImpl.java")).s("Unexpected error processing bitmap for OCR.");
                return mlsVar3;
            }
        }
        ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "ocrRecognizeWithBoxAndDetection", 290, "VisionkitPipelineImpl.java")).s("VisionKit Pipeline is not initialized.");
        return mlsVar3;
    }

    @Override // defpackage.hap
    public final void d() {
        if (!f()) {
            this.d = this.i.e(new Callable() { // from class: hau
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    haw hawVar = haw.this;
                    synchronized (hawVar.b) {
                        man manVar = hawVar.c;
                        if (manVar != null && !manVar.isDone()) {
                            ((lpe) ((lpe) haw.a.h()).j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "initialize", 97, "VisionkitPipelineImpl.java")).s("Visionkit Pipeline config provider initialization timeout reached.");
                            hawVar.f = gsc.f(hawVar.e);
                            hawVar.g = haw.e(hawVar.f);
                        }
                    }
                    return null;
                }
            }, h.toMillis(), TimeUnit.MILLISECONDS);
            synchronized (this.b) {
                lnq it = ((lmy) this.e).iterator();
                while (it.hasNext()) {
                    ((hat) it.next()).c = this;
                }
                try {
                    final Set set = this.e;
                    HashSet hashSet = new HashSet();
                    lnq it2 = ((lmy) set).iterator();
                    while (it2.hasNext()) {
                        final hat hatVar = (hat) it2.next();
                        System.loadLibrary(hatVar.b);
                        hatVar.d = hatVar.f.b();
                        hatVar.e = hatVar.c();
                        hatVar.a.g(new hel() { // from class: has
                            @Override // defpackage.hel
                            public final void m(Object obj, Object obj2) {
                                fte fteVar = (fte) obj;
                                fte fteVar2 = (fte) obj2;
                                hat.this.d();
                            }
                        });
                        hashSet.add(mai.a);
                    }
                    this.c = lys.g(mgb.U(hashSet).a(new Callable() { // from class: hay
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return gsc.f(set);
                        }
                    }, lzj.a), new kza() { // from class: hav
                        @Override // defpackage.kza
                        public final Object a(Object obj) {
                            haw hawVar = haw.this;
                            kgn kgnVar = (kgn) obj;
                            synchronized (hawVar.b) {
                                hawVar.f = kgnVar;
                                hawVar.g = haw.e(hawVar.f);
                                hawVar.d.cancel(true);
                            }
                            return null;
                        }
                    }, lzj.a);
                } catch (IOException e) {
                    this.c = null;
                    ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl", "initialize", (char) 129, "VisionkitPipelineImpl.java")).s("Error initializing VisionKitPipeline.");
                }
            }
        }
    }

    public final boolean f() {
        boolean z;
        synchronized (this.b) {
            if (this.g != null) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }
}
