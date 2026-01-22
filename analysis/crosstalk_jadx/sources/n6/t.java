package n6;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.display.DisplayManager;
import android.media.Image;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.camera.core.f;
import androidx.camera.core.s;
import androidx.lifecycle.LiveData;
import i0.c;
import io.flutter.view.TextureRegistry;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import x.l1;
import x.n1;
import x.x0;
/* loaded from: classes.dex */
public final class t {

    /* renamed from: s  reason: collision with root package name */
    public static final b f12044s = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private final Activity f12045a;

    /* renamed from: b  reason: collision with root package name */
    private final TextureRegistry f12046b;

    /* renamed from: c  reason: collision with root package name */
    private final y7.r<List<? extends Map<String, ? extends Object>>, byte[], Integer, Integer, o7.r> f12047c;

    /* renamed from: d  reason: collision with root package name */
    private final y7.l<String, o7.r> f12048d;

    /* renamed from: e  reason: collision with root package name */
    private final y7.l<z5.b, z5.a> f12049e;

    /* renamed from: f  reason: collision with root package name */
    private androidx.camera.lifecycle.e f12050f;

    /* renamed from: g  reason: collision with root package name */
    private x.i f12051g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.camera.core.s f12052h;

    /* renamed from: i  reason: collision with root package name */
    private TextureRegistry.SurfaceTextureEntry f12053i;

    /* renamed from: j  reason: collision with root package name */
    private z5.a f12054j;

    /* renamed from: k  reason: collision with root package name */
    private List<String> f12055k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f12056l;

    /* renamed from: m  reason: collision with root package name */
    private DisplayManager.DisplayListener f12057m;

    /* renamed from: n  reason: collision with root package name */
    private List<Float> f12058n;

    /* renamed from: o  reason: collision with root package name */
    private o6.b f12059o;

    /* renamed from: p  reason: collision with root package name */
    private long f12060p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f12061q;

    /* renamed from: r  reason: collision with root package name */
    private final f.a f12062r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public /* synthetic */ class a extends kotlin.jvm.internal.j implements y7.l<z5.b, z5.a> {
        a(Object obj) {
            super(1, obj, b.class, "defaultBarcodeScannerFactory", "defaultBarcodeScannerFactory(Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;)Lcom/google/mlkit/vision/barcode/BarcodeScanner;", 0);
        }

        @Override // y7.l
        /* renamed from: d */
        public final z5.a invoke(z5.b bVar) {
            return ((b) this.receiver).a(bVar);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final z5.a a(z5.b bVar) {
            z5.a a10 = bVar == null ? z5.c.a() : z5.c.b(bVar);
            kotlin.jvm.internal.k.d(a10, "getClient(...)");
            return a10;
        }
    }

    /* loaded from: classes.dex */
    static final class c extends kotlin.jvm.internal.l implements y7.l<List<b6.a>, o7.r> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ y7.l<List<? extends Map<String, ? extends Object>>, o7.r> f12063e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(y7.l<? super List<? extends Map<String, ? extends Object>>, o7.r> lVar) {
            super(1);
            this.f12063e = lVar;
        }

        public final void a(List<b6.a> list) {
            int i10;
            y7.l<List<? extends Map<String, ? extends Object>>, o7.r> lVar;
            kotlin.jvm.internal.k.b(list);
            i10 = p7.o.i(list, 10);
            ArrayList arrayList = new ArrayList(i10);
            for (b6.a aVar : list) {
                kotlin.jvm.internal.k.b(aVar);
                arrayList.add(c0.m(aVar));
            }
            if (arrayList.isEmpty()) {
                lVar = this.f12063e;
                arrayList = null;
            } else {
                lVar = this.f12063e;
            }
            lVar.invoke(arrayList);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(List<b6.a> list) {
            a(list);
            return o7.r.f12379a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class d extends kotlin.jvm.internal.l implements y7.l<List<b6.a>, o7.r> {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ androidx.camera.core.o f12065f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Image f12066g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.camera.core.o oVar, Image image) {
            super(1);
            this.f12065f = oVar;
            this.f12066g = image;
        }

        public final void a(List<b6.a> list) {
            x.p a10;
            List B;
            if (t.this.f12059o == o6.b.NO_DUPLICATES) {
                kotlin.jvm.internal.k.b(list);
                ArrayList arrayList = new ArrayList();
                for (b6.a aVar : list) {
                    String l10 = aVar.l();
                    if (l10 != null) {
                        arrayList.add(l10);
                    }
                }
                B = p7.v.B(arrayList);
                if (kotlin.jvm.internal.k.a(B, t.this.f12055k)) {
                    return;
                }
                if (!B.isEmpty()) {
                    t.this.f12055k = B;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (b6.a aVar2 : list) {
                if (t.this.H() == null) {
                    kotlin.jvm.internal.k.b(aVar2);
                } else {
                    t tVar = t.this;
                    List<Float> H = tVar.H();
                    kotlin.jvm.internal.k.b(H);
                    kotlin.jvm.internal.k.b(aVar2);
                    androidx.camera.core.o imageProxy = this.f12065f;
                    kotlin.jvm.internal.k.d(imageProxy, "$imageProxy");
                    if (tVar.I(H, aVar2, imageProxy)) {
                    }
                }
                arrayList2.add(c0.m(aVar2));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (!t.this.f12061q) {
                t.this.f12047c.f(arrayList2, null, null, null);
                return;
            }
            Bitmap createBitmap = Bitmap.createBitmap(this.f12066g.getWidth(), this.f12066g.getHeight(), Bitmap.Config.ARGB_8888);
            kotlin.jvm.internal.k.d(createBitmap, "createBitmap(...)");
            Context applicationContext = t.this.f12045a.getApplicationContext();
            kotlin.jvm.internal.k.d(applicationContext, "getApplicationContext(...)");
            new p6.b(applicationContext).b(this.f12066g, createBitmap);
            t tVar2 = t.this;
            x.i iVar = tVar2.f12051g;
            Bitmap L = tVar2.L(createBitmap, (iVar == null || (a10 = iVar.a()) == null) ? 90.0f : a10.a());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            L.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            int width = L.getWidth();
            int height = L.getHeight();
            L.recycle();
            t.this.f12047c.f(arrayList2, byteArray, Integer.valueOf(width), Integer.valueOf(height));
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(List<b6.a> list) {
            a(list);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    public static final class e implements DisplayManager.DisplayListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f12067a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Size f12068b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f.c f12069c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ t f12070d;

        e(boolean z9, Size size, f.c cVar, t tVar) {
            this.f12067a = z9;
            this.f12068b = size;
            this.f12069c = cVar;
            this.f12070d = tVar;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (!this.f12067a) {
                this.f12069c.o(this.f12070d.G(this.f12068b));
                return;
            }
            c.a aVar = new c.a();
            aVar.f(new i0.d(this.f12068b, 1));
            this.f12069c.j(aVar.a()).c();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class f extends kotlin.jvm.internal.l implements y7.l<Integer, o7.r> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ y7.l<Integer, o7.r> f12071e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(y7.l<? super Integer, o7.r> lVar) {
            super(1);
            this.f12071e = lVar;
        }

        public final void a(Integer num) {
            y7.l<Integer, o7.r> lVar = this.f12071e;
            kotlin.jvm.internal.k.b(num);
            lVar.invoke(num);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(Integer num) {
            a(num);
            return o7.r.f12379a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class g extends kotlin.jvm.internal.l implements y7.l<n1, o7.r> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ y7.l<Double, o7.r> f12072e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(y7.l<? super Double, o7.r> lVar) {
            super(1);
            this.f12072e = lVar;
        }

        public final void a(n1 n1Var) {
            this.f12072e.invoke(Double.valueOf(n1Var.d()));
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(n1 n1Var) {
            a(n1Var);
            return o7.r.f12379a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(Activity activity, TextureRegistry textureRegistry, y7.r<? super List<? extends Map<String, ? extends Object>>, ? super byte[], ? super Integer, ? super Integer, o7.r> mobileScannerCallback, y7.l<? super String, o7.r> mobileScannerErrorCallback, y7.l<? super z5.b, ? extends z5.a> barcodeScannerFactory) {
        kotlin.jvm.internal.k.e(activity, "activity");
        kotlin.jvm.internal.k.e(textureRegistry, "textureRegistry");
        kotlin.jvm.internal.k.e(mobileScannerCallback, "mobileScannerCallback");
        kotlin.jvm.internal.k.e(mobileScannerErrorCallback, "mobileScannerErrorCallback");
        kotlin.jvm.internal.k.e(barcodeScannerFactory, "barcodeScannerFactory");
        this.f12045a = activity;
        this.f12046b = textureRegistry;
        this.f12047c = mobileScannerCallback;
        this.f12048d = mobileScannerErrorCallback;
        this.f12049e = barcodeScannerFactory;
        this.f12059o = o6.b.NO_DUPLICATES;
        this.f12060p = 250L;
        this.f12062r = new f.a() { // from class: n6.k
            @Override // androidx.camera.core.f.a
            public /* synthetic */ Size a() {
                return x.f0.a(this);
            }

            @Override // androidx.camera.core.f.a
            public final void b(androidx.camera.core.o oVar) {
                t.A(t.this, oVar);
            }
        };
    }

    public /* synthetic */ t(Activity activity, TextureRegistry textureRegistry, y7.r rVar, y7.l lVar, y7.l lVar2, int i10, kotlin.jvm.internal.g gVar) {
        this(activity, textureRegistry, rVar, lVar, (i10 & 16) != 0 ? new a(f12044s) : lVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(final t this$0, final androidx.camera.core.o imageProxy) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(imageProxy, "imageProxy");
        Image E = imageProxy.E();
        if (E == null) {
            return;
        }
        e6.a b10 = e6.a.b(E, imageProxy.x().d());
        kotlin.jvm.internal.k.d(b10, "fromMediaImage(...)");
        o6.b bVar = this$0.f12059o;
        o6.b bVar2 = o6.b.NORMAL;
        if (bVar == bVar2 && this$0.f12056l) {
            imageProxy.close();
            return;
        }
        if (bVar == bVar2) {
            this$0.f12056l = true;
        }
        z5.a aVar = this$0.f12054j;
        if (aVar != null) {
            w3.l<List<b6.a>> o10 = aVar.o(b10);
            final d dVar = new d(imageProxy, E);
            o10.g(new w3.h() { // from class: n6.l
                @Override // w3.h
                public final void a(Object obj) {
                    t.B(y7.l.this, obj);
                }
            }).e(new w3.g() { // from class: n6.m
                @Override // w3.g
                public final void d(Exception exc) {
                    t.C(t.this, exc);
                }
            }).c(new w3.f() { // from class: n6.n
                @Override // w3.f
                public final void a(w3.l lVar) {
                    t.D(androidx.camera.core.o.this, lVar);
                }
            });
        }
        if (this$0.f12059o == bVar2) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: n6.o
                @Override // java.lang.Runnable
                public final void run() {
                    t.E(t.this);
                }
            }, this$0.f12060p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(y7.l tmp0, Object obj) {
        kotlin.jvm.internal.k.e(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(t this$0, Exception e10) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(e10, "e");
        y7.l<String, o7.r> lVar = this$0.f12048d;
        String localizedMessage = e10.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = e10.toString();
        }
        lVar.invoke(localizedMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(androidx.camera.core.o imageProxy, w3.l it) {
        kotlin.jvm.internal.k.e(imageProxy, "$imageProxy");
        kotlin.jvm.internal.k.e(it, "it");
        imageProxy.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(t this$0) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        this$0.f12056l = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Size G(Size size) {
        Display defaultDisplay;
        if (Build.VERSION.SDK_INT >= 30) {
            defaultDisplay = this.f12045a.getDisplay();
            kotlin.jvm.internal.k.b(defaultDisplay);
        } else {
            Object systemService = this.f12045a.getApplicationContext().getSystemService("window");
            kotlin.jvm.internal.k.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        }
        int rotation = defaultDisplay.getRotation();
        int width = size.getWidth();
        int height = size.getHeight();
        return (rotation == 0 || rotation == 2) ? new Size(width, height) : new Size(height, width);
    }

    private final boolean J() {
        return this.f12051g == null && this.f12052h == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap L(Bitmap bitmap, float f10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(f10);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        kotlin.jvm.internal.k.d(createBitmap, "createBitmap(...)");
        return createBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(final t this$0, b5.a cameraProviderFuture, y7.l mobileScannerErrorCallback, Size size, boolean z9, x.q cameraPosition, y7.l mobileScannerStartedCallback, final Executor executor, boolean z10, y7.l torchStateCallback, y7.l zoomScaleStateCallback) {
        int i10;
        x.p a10;
        Integer e10;
        x.p a11;
        List<x.p> f10;
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(cameraProviderFuture, "$cameraProviderFuture");
        kotlin.jvm.internal.k.e(mobileScannerErrorCallback, "$mobileScannerErrorCallback");
        kotlin.jvm.internal.k.e(cameraPosition, "$cameraPosition");
        kotlin.jvm.internal.k.e(mobileScannerStartedCallback, "$mobileScannerStartedCallback");
        kotlin.jvm.internal.k.e(torchStateCallback, "$torchStateCallback");
        kotlin.jvm.internal.k.e(zoomScaleStateCallback, "$zoomScaleStateCallback");
        androidx.camera.lifecycle.e eVar = (androidx.camera.lifecycle.e) cameraProviderFuture.get();
        this$0.f12050f = eVar;
        x.i iVar = null;
        Integer valueOf = (eVar == null || (f10 = eVar.f()) == null) ? null : Integer.valueOf(f10.size());
        androidx.camera.lifecycle.e eVar2 = this$0.f12050f;
        if (eVar2 == null) {
            mobileScannerErrorCallback.invoke(new n6.e());
            return;
        }
        if (eVar2 != null) {
            eVar2.p();
        }
        this$0.f12053i = this$0.f12046b.k();
        s.c cVar = new s.c() { // from class: n6.g
            @Override // androidx.camera.core.s.c
            public final void a(l1 l1Var) {
                t.S(t.this, executor, l1Var);
            }
        };
        androidx.camera.core.s c10 = new s.a().c();
        c10.k0(cVar);
        this$0.f12052h = c10;
        f.c f11 = new f.c().f(0);
        kotlin.jvm.internal.k.d(f11, "setBackpressureStrategy(...)");
        Object systemService = this$0.f12045a.getApplicationContext().getSystemService("display");
        kotlin.jvm.internal.k.c(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        DisplayManager displayManager = (DisplayManager) systemService;
        if (size != null) {
            if (z9) {
                c.a aVar = new c.a();
                aVar.f(new i0.d(size, 1));
                f11.j(aVar.a()).c();
            } else {
                f11.o(this$0.G(size));
            }
            if (this$0.f12057m == null) {
                e eVar3 = new e(z9, size, f11, this$0);
                this$0.f12057m = eVar3;
                displayManager.registerDisplayListener(eVar3, null);
            }
        }
        androidx.camera.core.f c11 = f11.c();
        c11.n0(executor, this$0.f12062r);
        kotlin.jvm.internal.k.d(c11, "apply(...)");
        try {
            androidx.camera.lifecycle.e eVar4 = this$0.f12050f;
            if (eVar4 != null) {
                Activity activity = this$0.f12045a;
                kotlin.jvm.internal.k.c(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                iVar = eVar4.e((androidx.lifecycle.l) activity, cameraPosition, this$0.f12052h, c11);
            }
            this$0.f12051g = iVar;
            if (iVar != null) {
                LiveData<Integer> c12 = iVar.a().c();
                Activity activity2 = this$0.f12045a;
                kotlin.jvm.internal.k.c(activity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                final f fVar = new f(torchStateCallback);
                c12.h((androidx.lifecycle.l) activity2, new androidx.lifecycle.s() { // from class: n6.h
                    @Override // androidx.lifecycle.s
                    public final void a(Object obj) {
                        t.Q(y7.l.this, obj);
                    }
                });
                final g gVar = new g(zoomScaleStateCallback);
                iVar.a().l().h((androidx.lifecycle.l) this$0.f12045a, new androidx.lifecycle.s() { // from class: n6.i
                    @Override // androidx.lifecycle.s
                    public final void a(Object obj) {
                        t.R(y7.l.this, obj);
                    }
                });
                if (iVar.a().i()) {
                    iVar.c().h(z10);
                }
            }
            x0 g02 = c11.g0();
            kotlin.jvm.internal.k.b(g02);
            Size a12 = g02.a();
            kotlin.jvm.internal.k.d(a12, "getResolution(...)");
            double width = a12.getWidth();
            double height = a12.getHeight();
            x.i iVar2 = this$0.f12051g;
            boolean z11 = ((iVar2 == null || (a11 = iVar2.a()) == null) ? 0 : a11.a()) % 180 == 0;
            x.i iVar3 = this$0.f12051g;
            int i11 = -1;
            if (iVar3 == null || (a10 = iVar3.a()) == null) {
                i10 = -1;
            } else {
                if (a10.i() && (e10 = a10.c().e()) != null) {
                    kotlin.jvm.internal.k.b(e10);
                    i11 = e10.intValue();
                }
                i10 = i11;
            }
            double d10 = z11 ? width : height;
            double d11 = z11 ? height : width;
            TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = this$0.f12053i;
            kotlin.jvm.internal.k.b(surfaceTextureEntry);
            mobileScannerStartedCallback.invoke(new o6.c(d10, d11, i10, surfaceTextureEntry.id(), valueOf != null ? valueOf.intValue() : 0));
        } catch (Exception unused) {
            mobileScannerErrorCallback.invoke(new d0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(y7.l tmp0, Object obj) {
        kotlin.jvm.internal.k.e(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(y7.l tmp0, Object obj) {
        kotlin.jvm.internal.k.e(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(t this$0, Executor executor, l1 request) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(request, "request");
        if (this$0.J()) {
            return;
        }
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = this$0.f12053i;
        kotlin.jvm.internal.k.b(surfaceTextureEntry);
        SurfaceTexture surfaceTexture = surfaceTextureEntry.surfaceTexture();
        kotlin.jvm.internal.k.d(surfaceTexture, "surfaceTexture(...)");
        surfaceTexture.setDefaultBufferSize(request.k().getWidth(), request.k().getHeight());
        request.v(new Surface(surfaceTexture), executor, new w0.a() { // from class: n6.j
            @Override // w0.a
            public final void accept(Object obj) {
                t.T((l1.g) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(l1.g gVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(y7.l tmp0, Object obj) {
        kotlin.jvm.internal.k.e(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(y7.l onError, Exception e10) {
        kotlin.jvm.internal.k.e(onError, "$onError");
        kotlin.jvm.internal.k.e(e10, "e");
        String localizedMessage = e10.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = e10.toString();
        }
        onError.invoke(localizedMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(z5.a barcodeScanner, w3.l it) {
        kotlin.jvm.internal.k.e(barcodeScanner, "$barcodeScanner");
        kotlin.jvm.internal.k.e(it, "it");
        barcodeScanner.close();
    }

    public final void F() {
        if (J()) {
            return;
        }
        U();
    }

    public final List<Float> H() {
        return this.f12058n;
    }

    public final boolean I(List<Float> scanWindow, b6.a barcode, androidx.camera.core.o inputImage) {
        int a10;
        int a11;
        int a12;
        int a13;
        kotlin.jvm.internal.k.e(scanWindow, "scanWindow");
        kotlin.jvm.internal.k.e(barcode, "barcode");
        kotlin.jvm.internal.k.e(inputImage, "inputImage");
        Rect a14 = barcode.a();
        if (a14 == null) {
            return false;
        }
        try {
            int height = inputImage.getHeight();
            int width = inputImage.getWidth();
            float f10 = height;
            a10 = a8.c.a(scanWindow.get(0).floatValue() * f10);
            float f11 = width;
            a11 = a8.c.a(scanWindow.get(1).floatValue() * f11);
            a12 = a8.c.a(scanWindow.get(2).floatValue() * f10);
            a13 = a8.c.a(scanWindow.get(3).floatValue() * f11);
            return new Rect(a10, a11, a12, a13).contains(a14);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public final void K() {
        x.j c10;
        x.i iVar = this.f12051g;
        if (iVar == null) {
            throw new f0();
        }
        if (iVar == null || (c10 = iVar.c()) == null) {
            return;
        }
        c10.e(1.0f);
    }

    public final void M(double d10) {
        x.j c10;
        if (d10 > 1.0d || d10 < 0.0d) {
            throw new e0();
        }
        x.i iVar = this.f12051g;
        if (iVar == null) {
            throw new f0();
        }
        if (iVar == null || (c10 = iVar.c()) == null) {
            return;
        }
        c10.b((float) d10);
    }

    public final void N(List<Float> list) {
        this.f12058n = list;
    }

    public final void O(z5.b bVar, boolean z9, final x.q cameraPosition, final boolean z10, o6.b detectionSpeed, final y7.l<? super Integer, o7.r> torchStateCallback, final y7.l<? super Double, o7.r> zoomScaleStateCallback, final y7.l<? super o6.c, o7.r> mobileScannerStartedCallback, final y7.l<? super Exception, o7.r> mobileScannerErrorCallback, long j10, final Size size, final boolean z11) {
        kotlin.jvm.internal.k.e(cameraPosition, "cameraPosition");
        kotlin.jvm.internal.k.e(detectionSpeed, "detectionSpeed");
        kotlin.jvm.internal.k.e(torchStateCallback, "torchStateCallback");
        kotlin.jvm.internal.k.e(zoomScaleStateCallback, "zoomScaleStateCallback");
        kotlin.jvm.internal.k.e(mobileScannerStartedCallback, "mobileScannerStartedCallback");
        kotlin.jvm.internal.k.e(mobileScannerErrorCallback, "mobileScannerErrorCallback");
        this.f12059o = detectionSpeed;
        this.f12060p = j10;
        this.f12061q = z9;
        x.i iVar = this.f12051g;
        if ((iVar != null ? iVar.a() : null) != null && this.f12052h != null && this.f12053i != null) {
            mobileScannerErrorCallback.invoke(new n6.a());
            return;
        }
        this.f12055k = null;
        this.f12054j = this.f12049e.invoke(bVar);
        final b5.a<androidx.camera.lifecycle.e> h10 = androidx.camera.lifecycle.e.h(this.f12045a);
        kotlin.jvm.internal.k.d(h10, "getInstance(...)");
        final Executor g10 = androidx.core.content.a.g(this.f12045a);
        h10.g(new Runnable() { // from class: n6.p
            @Override // java.lang.Runnable
            public final void run() {
                t.P(t.this, h10, mobileScannerErrorCallback, size, z11, cameraPosition, mobileScannerStartedCallback, g10, z10, torchStateCallback, zoomScaleStateCallback);
            }
        }, g10);
    }

    public final void U() {
        x.p a10;
        if (J()) {
            throw new n6.b();
        }
        if (this.f12057m != null) {
            Object systemService = this.f12045a.getApplicationContext().getSystemService("display");
            kotlin.jvm.internal.k.c(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            ((DisplayManager) systemService).unregisterDisplayListener(this.f12057m);
            this.f12057m = null;
        }
        Activity activity = this.f12045a;
        kotlin.jvm.internal.k.c(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        androidx.lifecycle.l lVar = (androidx.lifecycle.l) activity;
        x.i iVar = this.f12051g;
        if (iVar != null && (a10 = iVar.a()) != null) {
            a10.c().n(lVar);
            a10.l().n(lVar);
            a10.e().n(lVar);
        }
        androidx.camera.lifecycle.e eVar = this.f12050f;
        if (eVar != null) {
            eVar.p();
        }
        this.f12050f = null;
        this.f12051g = null;
        this.f12052h = null;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = this.f12053i;
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
        }
        this.f12053i = null;
        z5.a aVar = this.f12054j;
        if (aVar != null) {
            aVar.close();
        }
        this.f12054j = null;
        this.f12055k = null;
    }

    public final void V() {
        x.i iVar = this.f12051g;
        if (iVar == null || !iVar.a().i()) {
            return;
        }
        Integer e10 = iVar.a().c().e();
        if (e10 != null && e10.intValue() == 0) {
            iVar.c().h(true);
        } else if (e10 != null && e10.intValue() == 1) {
            iVar.c().h(false);
        }
    }

    public final void w(Uri image, z5.b bVar, y7.l<? super List<? extends Map<String, ? extends Object>>, o7.r> onSuccess, final y7.l<? super String, o7.r> onError) {
        kotlin.jvm.internal.k.e(image, "image");
        kotlin.jvm.internal.k.e(onSuccess, "onSuccess");
        kotlin.jvm.internal.k.e(onError, "onError");
        e6.a a10 = e6.a.a(this.f12045a, image);
        kotlin.jvm.internal.k.d(a10, "fromFilePath(...)");
        final z5.a invoke = this.f12049e.invoke(bVar);
        w3.l<List<b6.a>> o10 = invoke.o(a10);
        final c cVar = new c(onSuccess);
        o10.g(new w3.h() { // from class: n6.q
            @Override // w3.h
            public final void a(Object obj) {
                t.x(y7.l.this, obj);
            }
        }).e(new w3.g() { // from class: n6.r
            @Override // w3.g
            public final void d(Exception exc) {
                t.y(y7.l.this, exc);
            }
        }).c(new w3.f() { // from class: n6.s
            @Override // w3.f
            public final void a(w3.l lVar) {
                t.z(z5.a.this, lVar);
            }
        });
    }
}
