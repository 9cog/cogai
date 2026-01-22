package io.flutter.embedding.engine.renderer;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import androidx.annotation.Keep;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.view.TextureRegistry;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class FlutterRenderer implements TextureRegistry {

    /* renamed from: l  reason: collision with root package name */
    public static boolean f10027l = false;

    /* renamed from: e  reason: collision with root package name */
    private final FlutterJNI f10028e;

    /* renamed from: g  reason: collision with root package name */
    private Surface f10030g;

    /* renamed from: k  reason: collision with root package name */
    private final io.flutter.embedding.engine.renderer.d f10034k;

    /* renamed from: f  reason: collision with root package name */
    private final AtomicLong f10029f = new AtomicLong(0);

    /* renamed from: h  reason: collision with root package name */
    private boolean f10031h = false;

    /* renamed from: i  reason: collision with root package name */
    private final Handler f10032i = new Handler();

    /* renamed from: j  reason: collision with root package name */
    private final Set<WeakReference<TextureRegistry.b>> f10033j = new HashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Keep
    @TargetApi(29)
    /* loaded from: classes.dex */
    public final class ImageReaderSurfaceProducer implements TextureRegistry.SurfaceProducer, TextureRegistry.ImageConsumer, TextureRegistry.b {
        private static final boolean CLEANUP_ON_MEMORY_PRESSURE = true;
        private static final int MAX_IMAGES = 5;
        private static final String TAG = "ImageReaderSurfaceProducer";
        private static final boolean VERBOSE_LOGS = false;
        private final long id;
        private boolean released;
        private boolean ignoringFence = false;
        private boolean trimOnMemoryPressure = true;
        private int requestedWidth = 1;
        private int requestedHeight = 1;
        private boolean createNewReader = true;
        private long lastDequeueTime = 0;
        private long lastQueueTime = 0;
        private long lastScheduleTime = 0;
        private int numTrims = 0;
        private Object lock = new Object();
        private final ArrayDeque<b> imageReaderQueue = new ArrayDeque<>();
        private final HashMap<ImageReader, b> perImageReaders = new HashMap<>();
        private a lastDequeuedImage = null;
        private b lastReaderDequeuedFrom = null;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public class a {

            /* renamed from: a  reason: collision with root package name */
            public final Image f10035a;

            /* renamed from: b  reason: collision with root package name */
            public final long f10036b;

            public a(Image image, long j10) {
                this.f10035a = image;
                this.f10036b = j10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public class b {

            /* renamed from: a  reason: collision with root package name */
            public final ImageReader f10038a;

            /* renamed from: b  reason: collision with root package name */
            private final ArrayDeque<a> f10039b = new ArrayDeque<>();

            /* renamed from: c  reason: collision with root package name */
            private boolean f10040c = false;

            /* renamed from: d  reason: collision with root package name */
            private final ImageReader.OnImageAvailableListener f10041d;

            public b(ImageReader imageReader) {
                ImageReader.OnImageAvailableListener onImageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: io.flutter.embedding.engine.renderer.a
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader2) {
                        FlutterRenderer.ImageReaderSurfaceProducer.b.this.f(imageReader2);
                    }
                };
                this.f10041d = onImageAvailableListener;
                this.f10038a = imageReader;
                imageReader.setOnImageAvailableListener(onImageAvailableListener, new Handler(Looper.getMainLooper()));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void f(ImageReader imageReader) {
                Image image;
                try {
                    image = imageReader.acquireLatestImage();
                } catch (IllegalStateException e10) {
                    r6.b.b(ImageReaderSurfaceProducer.TAG, "onImageAvailable acquireLatestImage failed: " + e10);
                    image = null;
                }
                if (image == null) {
                    return;
                }
                if (ImageReaderSurfaceProducer.this.released || this.f10040c) {
                    image.close();
                } else {
                    ImageReaderSurfaceProducer.this.onImage(imageReader, image);
                }
            }

            boolean c() {
                return this.f10039b.size() == 0 && ImageReaderSurfaceProducer.this.lastReaderDequeuedFrom != this;
            }

            void d() {
                this.f10040c = true;
                this.f10038a.close();
                this.f10039b.clear();
            }

            a e() {
                if (this.f10039b.size() == 0) {
                    return null;
                }
                return this.f10039b.removeFirst();
            }

            a g(Image image) {
                if (this.f10040c) {
                    return null;
                }
                a aVar = new a(image, System.nanoTime());
                this.f10039b.add(aVar);
                while (this.f10039b.size() > 2) {
                    this.f10039b.removeFirst().f10035a.close();
                }
                return aVar;
            }
        }

        ImageReaderSurfaceProducer(long j10) {
            this.id = j10;
        }

        private void cleanup() {
            synchronized (this.lock) {
                for (b bVar : this.perImageReaders.values()) {
                    if (this.lastReaderDequeuedFrom == bVar) {
                        this.lastReaderDequeuedFrom = null;
                    }
                    bVar.d();
                }
                this.perImageReaders.clear();
                a aVar = this.lastDequeuedImage;
                if (aVar != null) {
                    aVar.f10035a.close();
                    this.lastDequeuedImage = null;
                }
                b bVar2 = this.lastReaderDequeuedFrom;
                if (bVar2 != null) {
                    bVar2.d();
                    this.lastReaderDequeuedFrom = null;
                }
                this.imageReaderQueue.clear();
            }
        }

        private ImageReader createImageReader() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                return createImageReader33();
            }
            if (i10 >= 29) {
                return createImageReader29();
            }
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }

        @TargetApi(29)
        private ImageReader createImageReader29() {
            ImageReader newInstance;
            newInstance = ImageReader.newInstance(this.requestedWidth, this.requestedHeight, 34, 5, 256L);
            return newInstance;
        }

        @TargetApi(33)
        private ImageReader createImageReader33() {
            ImageReader.Builder builder = new ImageReader.Builder(this.requestedWidth, this.requestedHeight);
            builder.setMaxImages(5);
            builder.setImageFormat(34);
            builder.setUsage(256L);
            return builder.build();
        }

        private b getActiveReader() {
            synchronized (this.lock) {
                if (!this.createNewReader) {
                    return this.imageReaderQueue.peekLast();
                }
                this.createNewReader = false;
                return getOrCreatePerImageReader(createImageReader());
            }
        }

        private void maybeWaitOnFence(Image image) {
            if (image == null || this.ignoringFence) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                waitOnFence(image);
                return;
            }
            this.ignoringFence = true;
            r6.b.g(TAG, "ImageTextureEntry can't wait on the fence on Android < 33");
        }

        private void releaseInternal() {
            cleanup();
            this.released = true;
        }

        @TargetApi(33)
        private void waitOnFence(Image image) {
            try {
                image.getFence().awaitForever();
            } catch (IOException unused) {
            }
        }

        @Override // io.flutter.view.TextureRegistry.ImageConsumer
        @TargetApi(29)
        public Image acquireLatestImage() {
            a dequeueImage = dequeueImage();
            if (dequeueImage == null) {
                return null;
            }
            maybeWaitOnFence(dequeueImage.f10035a);
            return dequeueImage.f10035a;
        }

        double deltaMillis(long j10) {
            return j10 / 1000000.0d;
        }

        a dequeueImage() {
            a aVar;
            synchronized (this.lock) {
                Iterator<b> it = this.imageReaderQueue.iterator();
                aVar = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    b next = it.next();
                    a e10 = next.e();
                    if (e10 == null) {
                        aVar = e10;
                    } else {
                        a aVar2 = this.lastDequeuedImage;
                        if (aVar2 != null) {
                            aVar2.f10035a.close();
                            this.lastDequeuedImage = null;
                        }
                        this.lastDequeuedImage = e10;
                        this.lastReaderDequeuedFrom = next;
                        aVar = e10;
                    }
                }
                pruneImageReaderQueue();
            }
            return aVar;
        }

        public void disableFenceForTest() {
            this.ignoringFence = true;
        }

        protected void finalize() {
            try {
                if (this.released) {
                    return;
                }
                releaseInternal();
                FlutterRenderer.this.f10032i.post(new f(this.id, FlutterRenderer.this.f10028e));
            } finally {
                super.finalize();
            }
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceProducer
        public int getHeight() {
            return this.requestedHeight;
        }

        b getOrCreatePerImageReader(ImageReader imageReader) {
            b bVar = this.perImageReaders.get(imageReader);
            if (bVar == null) {
                b bVar2 = new b(imageReader);
                this.perImageReaders.put(imageReader, bVar2);
                this.imageReaderQueue.add(bVar2);
                return bVar2;
            }
            return bVar;
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceProducer
        public Surface getSurface() {
            return getActiveReader().f10038a.getSurface();
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceProducer
        public int getWidth() {
            return this.requestedWidth;
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceProducer
        public long id() {
            return this.id;
        }

        public int numImageReaders() {
            int size;
            synchronized (this.lock) {
                size = this.imageReaderQueue.size();
            }
            return size;
        }

        public int numImages() {
            int i10;
            synchronized (this.lock) {
                Iterator<b> it = this.imageReaderQueue.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    i10 += it.next().f10039b.size();
                }
            }
            return i10;
        }

        public int numTrims() {
            int i10;
            synchronized (this.lock) {
                i10 = this.numTrims;
            }
            return i10;
        }

        void onImage(ImageReader imageReader, Image image) {
            a g10;
            synchronized (this.lock) {
                g10 = getOrCreatePerImageReader(imageReader).g(image);
            }
            if (g10 == null) {
                return;
            }
            FlutterRenderer.this.v();
        }

        @Override // io.flutter.view.TextureRegistry.b
        public void onTrimMemory(int i10) {
            if (this.trimOnMemoryPressure && i10 >= 40) {
                synchronized (this.lock) {
                    this.numTrims++;
                }
                cleanup();
                this.createNewReader = true;
            }
        }

        void pruneImageReaderQueue() {
            while (this.imageReaderQueue.size() > 1) {
                b peekFirst = this.imageReaderQueue.peekFirst();
                if (!peekFirst.c()) {
                    return;
                }
                this.imageReaderQueue.removeFirst();
                this.perImageReaders.remove(peekFirst.f10038a);
                peekFirst.d();
            }
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceProducer
        public void release() {
            if (this.released) {
                return;
            }
            releaseInternal();
            FlutterRenderer.this.C(this.id);
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceProducer
        public void scheduleFrame() {
            FlutterRenderer.this.v();
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceProducer
        public void setSize(int i10, int i11) {
            int max = Math.max(1, i10);
            int max2 = Math.max(1, i11);
            if (this.requestedWidth == max && this.requestedHeight == max2) {
                return;
            }
            this.createNewReader = true;
            this.requestedHeight = max2;
            this.requestedWidth = max;
        }
    }

    @Keep
    /* loaded from: classes.dex */
    final class ImageTextureRegistryEntry implements TextureRegistry.ImageTextureEntry, TextureRegistry.ImageConsumer {
        private static final String TAG = "ImageTextureRegistryEntry";
        private final long id;
        private boolean ignoringFence = false;
        private Image image;
        private boolean released;

        ImageTextureRegistryEntry(long j10) {
            this.id = j10;
        }

        @TargetApi(29)
        private void maybeWaitOnFence(Image image) {
            if (image == null || this.ignoringFence) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                waitOnFence(image);
                return;
            }
            this.ignoringFence = true;
            r6.b.g(TAG, "ImageTextureEntry can't wait on the fence on Android < 33");
        }

        @TargetApi(33)
        private void waitOnFence(Image image) {
            try {
                image.getFence().awaitForever();
            } catch (IOException unused) {
            }
        }

        @Override // io.flutter.view.TextureRegistry.ImageConsumer
        @TargetApi(29)
        public Image acquireLatestImage() {
            Image image;
            synchronized (this) {
                image = this.image;
                this.image = null;
            }
            maybeWaitOnFence(image);
            return image;
        }

        protected void finalize() {
            try {
                if (this.released) {
                    return;
                }
                Image image = this.image;
                if (image != null) {
                    image.close();
                    this.image = null;
                }
                this.released = true;
                FlutterRenderer.this.f10032i.post(new f(this.id, FlutterRenderer.this.f10028e));
            } finally {
                super.finalize();
            }
        }

        @Override // io.flutter.view.TextureRegistry.ImageTextureEntry
        public long id() {
            return this.id;
        }

        @Override // io.flutter.view.TextureRegistry.ImageTextureEntry
        public void pushImage(Image image) {
            Image image2;
            if (this.released) {
                return;
            }
            synchronized (this) {
                image2 = this.image;
                this.image = image;
            }
            if (image2 != null) {
                r6.b.b(TAG, "Dropping PlatformView Frame");
                image2.close();
            }
            if (image != null) {
                FlutterRenderer.this.v();
            }
        }

        @Override // io.flutter.view.TextureRegistry.ImageTextureEntry
        public void release() {
            if (this.released) {
                return;
            }
            this.released = true;
            Image image = this.image;
            if (image != null) {
                image.close();
                this.image = null;
            }
            FlutterRenderer.this.C(this.id);
        }
    }

    /* loaded from: classes.dex */
    class a implements io.flutter.embedding.engine.renderer.d {
        a() {
        }

        @Override // io.flutter.embedding.engine.renderer.d
        public void b() {
            FlutterRenderer.this.f10031h = false;
        }

        @Override // io.flutter.embedding.engine.renderer.d
        public void e() {
            FlutterRenderer.this.f10031h = true;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Rect f10044a;

        /* renamed from: b  reason: collision with root package name */
        public final d f10045b;

        /* renamed from: c  reason: collision with root package name */
        public final c f10046c;

        public b(Rect rect, d dVar) {
            this.f10044a = rect;
            this.f10045b = dVar;
            this.f10046c = c.UNKNOWN;
        }

        public b(Rect rect, d dVar, c cVar) {
            this.f10044a = rect;
            this.f10045b = dVar;
            this.f10046c = cVar;
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        UNKNOWN(0),
        POSTURE_FLAT(1),
        POSTURE_HALF_OPENED(2);
        
        public final int encodedValue;

        c(int i10) {
            this.encodedValue = i10;
        }
    }

    /* loaded from: classes.dex */
    public enum d {
        UNKNOWN(0),
        FOLD(1),
        HINGE(2),
        CUTOUT(3);
        
        public final int encodedValue;

        d(int i10) {
            this.encodedValue = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class e implements TextureRegistry.SurfaceTextureEntry, TextureRegistry.b {

        /* renamed from: a  reason: collision with root package name */
        private final long f10047a;

        /* renamed from: b  reason: collision with root package name */
        private final SurfaceTextureWrapper f10048b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10049c;

        /* renamed from: d  reason: collision with root package name */
        private TextureRegistry.b f10050d;

        /* renamed from: e  reason: collision with root package name */
        private TextureRegistry.a f10051e;

        e(long j10, SurfaceTexture surfaceTexture) {
            this.f10047a = j10;
            this.f10048b = new SurfaceTextureWrapper(surfaceTexture, new Runnable() { // from class: io.flutter.embedding.engine.renderer.b
                @Override // java.lang.Runnable
                public final void run() {
                    FlutterRenderer.e.this.c();
                }
            });
            surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.c
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    FlutterRenderer.e.this.d(surfaceTexture2);
                }
            }, new Handler());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            TextureRegistry.a aVar = this.f10051e;
            if (aVar != null) {
                aVar.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(SurfaceTexture surfaceTexture) {
            if (this.f10049c || !FlutterRenderer.this.f10028e.isAttached()) {
                return;
            }
            this.f10048b.markDirty();
            FlutterRenderer.this.v();
        }

        private void e() {
            FlutterRenderer.this.u(this);
        }

        public SurfaceTextureWrapper f() {
            return this.f10048b;
        }

        protected void finalize() {
            try {
                if (this.f10049c) {
                    return;
                }
                FlutterRenderer.this.f10032i.post(new f(this.f10047a, FlutterRenderer.this.f10028e));
            } finally {
                super.finalize();
            }
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public long id() {
            return this.f10047a;
        }

        @Override // io.flutter.view.TextureRegistry.b
        public void onTrimMemory(int i10) {
            TextureRegistry.b bVar = this.f10050d;
            if (bVar != null) {
                bVar.onTrimMemory(i10);
            }
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public void release() {
            if (this.f10049c) {
                return;
            }
            r6.b.f("FlutterRenderer", "Releasing a SurfaceTexture (" + this.f10047a + ").");
            this.f10048b.release();
            FlutterRenderer.this.C(this.f10047a);
            e();
            this.f10049c = true;
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public void setOnFrameConsumedListener(TextureRegistry.a aVar) {
            this.f10051e = aVar;
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public void setOnTrimMemoryListener(TextureRegistry.b bVar) {
            this.f10050d = bVar;
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public SurfaceTexture surfaceTexture() {
            return this.f10048b.surfaceTexture();
        }
    }

    /* loaded from: classes.dex */
    static final class f implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final long f10053e;

        /* renamed from: f  reason: collision with root package name */
        private final FlutterJNI f10054f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public f(long j10, FlutterJNI flutterJNI) {
            this.f10053e = j10;
            this.f10054f = flutterJNI;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10054f.isAttached()) {
                r6.b.f("FlutterRenderer", "Releasing a Texture (" + this.f10053e + ").");
                this.f10054f.unregisterTexture(this.f10053e);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public float f10055a = 1.0f;

        /* renamed from: b  reason: collision with root package name */
        public int f10056b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f10057c = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f10058d = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f10059e = 0;

        /* renamed from: f  reason: collision with root package name */
        public int f10060f = 0;

        /* renamed from: g  reason: collision with root package name */
        public int f10061g = 0;

        /* renamed from: h  reason: collision with root package name */
        public int f10062h = 0;

        /* renamed from: i  reason: collision with root package name */
        public int f10063i = 0;

        /* renamed from: j  reason: collision with root package name */
        public int f10064j = 0;

        /* renamed from: k  reason: collision with root package name */
        public int f10065k = 0;

        /* renamed from: l  reason: collision with root package name */
        public int f10066l = 0;

        /* renamed from: m  reason: collision with root package name */
        public int f10067m = 0;

        /* renamed from: n  reason: collision with root package name */
        public int f10068n = 0;

        /* renamed from: o  reason: collision with root package name */
        public int f10069o = 0;

        /* renamed from: p  reason: collision with root package name */
        public int f10070p = -1;

        /* renamed from: q  reason: collision with root package name */
        public List<b> f10071q = new ArrayList();

        boolean a() {
            return this.f10056b > 0 && this.f10057c > 0 && this.f10055a > 0.0f;
        }
    }

    public FlutterRenderer(FlutterJNI flutterJNI) {
        a aVar = new a();
        this.f10034k = aVar;
        this.f10028e = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(long j10) {
        this.f10028e.unregisterTexture(j10);
    }

    private void i() {
        Iterator<WeakReference<TextureRegistry.b>> it = this.f10033j.iterator();
        while (it.hasNext()) {
            if (it.next().get() == null) {
                it.remove();
            }
        }
    }

    private void p(long j10, TextureRegistry.ImageConsumer imageConsumer) {
        this.f10028e.registerImageTexture(j10, imageConsumer);
    }

    private TextureRegistry.SurfaceTextureEntry q(long j10, SurfaceTexture surfaceTexture) {
        surfaceTexture.detachFromGLContext();
        e eVar = new e(j10, surfaceTexture);
        r6.b.f("FlutterRenderer", "New SurfaceTexture ID: " + eVar.id());
        s(eVar.id(), eVar.f());
        h(eVar);
        return eVar;
    }

    private void s(long j10, SurfaceTextureWrapper surfaceTextureWrapper) {
        this.f10028e.registerTexture(j10, surfaceTextureWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        this.f10028e.scheduleFrame();
    }

    public void A(int i10, int i11) {
        this.f10028e.onSurfaceChanged(i10, i11);
    }

    public void B(Surface surface) {
        this.f10030g = surface;
        this.f10028e.onSurfaceWindowChanged(surface);
    }

    public void f(io.flutter.embedding.engine.renderer.d dVar) {
        this.f10028e.addIsDisplayingFlutterUiListener(dVar);
        if (this.f10031h) {
            dVar.e();
        }
    }

    @Override // io.flutter.view.TextureRegistry
    public TextureRegistry.ImageTextureEntry g() {
        ImageTextureRegistryEntry imageTextureRegistryEntry = new ImageTextureRegistryEntry(this.f10029f.getAndIncrement());
        r6.b.f("FlutterRenderer", "New ImageTextureEntry ID: " + imageTextureRegistryEntry.id());
        p(imageTextureRegistryEntry.id(), imageTextureRegistryEntry);
        return imageTextureRegistryEntry;
    }

    void h(TextureRegistry.b bVar) {
        i();
        this.f10033j.add(new WeakReference<>(bVar));
    }

    @Override // io.flutter.view.TextureRegistry
    public TextureRegistry.SurfaceProducer j() {
        if (f10027l || Build.VERSION.SDK_INT < 29) {
            TextureRegistry.SurfaceTextureEntry k10 = k();
            io.flutter.embedding.engine.renderer.f fVar = new io.flutter.embedding.engine.renderer.f(k10.id(), this.f10032i, this.f10028e, k10);
            r6.b.f("FlutterRenderer", "New SurfaceTextureSurfaceProducer ID: " + k10.id());
            return fVar;
        }
        long andIncrement = this.f10029f.getAndIncrement();
        ImageReaderSurfaceProducer imageReaderSurfaceProducer = new ImageReaderSurfaceProducer(andIncrement);
        p(andIncrement, imageReaderSurfaceProducer);
        h(imageReaderSurfaceProducer);
        r6.b.f("FlutterRenderer", "New ImageReaderSurfaceProducer ID: " + andIncrement);
        return imageReaderSurfaceProducer;
    }

    @Override // io.flutter.view.TextureRegistry
    public TextureRegistry.SurfaceTextureEntry k() {
        r6.b.f("FlutterRenderer", "Creating a SurfaceTexture.");
        return r(new SurfaceTexture(0));
    }

    public void l(ByteBuffer byteBuffer, int i10) {
        this.f10028e.dispatchPointerDataPacket(byteBuffer, i10);
    }

    public boolean m() {
        return this.f10031h;
    }

    public boolean n() {
        return this.f10028e.getIsSoftwareRenderingEnabled();
    }

    public void o(int i10) {
        Iterator<WeakReference<TextureRegistry.b>> it = this.f10033j.iterator();
        while (it.hasNext()) {
            TextureRegistry.b bVar = it.next().get();
            if (bVar != null) {
                bVar.onTrimMemory(i10);
            } else {
                it.remove();
            }
        }
    }

    public TextureRegistry.SurfaceTextureEntry r(SurfaceTexture surfaceTexture) {
        return q(this.f10029f.getAndIncrement(), surfaceTexture);
    }

    public void t(io.flutter.embedding.engine.renderer.d dVar) {
        this.f10028e.removeIsDisplayingFlutterUiListener(dVar);
    }

    void u(TextureRegistry.b bVar) {
        for (WeakReference<TextureRegistry.b> weakReference : this.f10033j) {
            if (weakReference.get() == bVar) {
                this.f10033j.remove(weakReference);
                return;
            }
        }
    }

    public void w(boolean z9) {
        this.f10028e.setSemanticsEnabled(z9);
    }

    public void x(g gVar) {
        if (gVar.a()) {
            r6.b.f("FlutterRenderer", "Setting viewport metrics\nSize: " + gVar.f10056b + " x " + gVar.f10057c + "\nPadding - L: " + gVar.f10061g + ", T: " + gVar.f10058d + ", R: " + gVar.f10059e + ", B: " + gVar.f10060f + "\nInsets - L: " + gVar.f10065k + ", T: " + gVar.f10062h + ", R: " + gVar.f10063i + ", B: " + gVar.f10064j + "\nSystem Gesture Insets - L: " + gVar.f10069o + ", T: " + gVar.f10066l + ", R: " + gVar.f10067m + ", B: " + gVar.f10067m + "\nDisplay Features: " + gVar.f10071q.size());
            int[] iArr = new int[gVar.f10071q.size() * 4];
            int[] iArr2 = new int[gVar.f10071q.size()];
            int[] iArr3 = new int[gVar.f10071q.size()];
            for (int i10 = 0; i10 < gVar.f10071q.size(); i10++) {
                b bVar = gVar.f10071q.get(i10);
                int i11 = i10 * 4;
                Rect rect = bVar.f10044a;
                iArr[i11] = rect.left;
                iArr[i11 + 1] = rect.top;
                iArr[i11 + 2] = rect.right;
                iArr[i11 + 3] = rect.bottom;
                iArr2[i10] = bVar.f10045b.encodedValue;
                iArr3[i10] = bVar.f10046c.encodedValue;
            }
            this.f10028e.setViewportMetrics(gVar.f10055a, gVar.f10056b, gVar.f10057c, gVar.f10058d, gVar.f10059e, gVar.f10060f, gVar.f10061g, gVar.f10062h, gVar.f10063i, gVar.f10064j, gVar.f10065k, gVar.f10066l, gVar.f10067m, gVar.f10068n, gVar.f10069o, gVar.f10070p, iArr, iArr2, iArr3);
        }
    }

    public void y(Surface surface, boolean z9) {
        if (!z9) {
            z();
        }
        this.f10030g = surface;
        if (z9) {
            this.f10028e.onSurfaceWindowChanged(surface);
        } else {
            this.f10028e.onSurfaceCreated(surface);
        }
    }

    public void z() {
        if (this.f10030g != null) {
            this.f10028e.onSurfaceDestroyed();
            if (this.f10031h) {
                this.f10034k.b();
            }
            this.f10031h = false;
            this.f10030g = null;
        }
    }
}
