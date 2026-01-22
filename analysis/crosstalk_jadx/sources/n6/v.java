package n6;

import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import f7.k;
import io.flutter.view.TextureRegistry;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import n6.v;
import n6.z;
import z5.b;
/* loaded from: classes.dex */
public final class v implements k.c {

    /* renamed from: e  reason: collision with root package name */
    private final Activity f12075e;

    /* renamed from: f  reason: collision with root package name */
    private final n6.d f12076f;

    /* renamed from: g  reason: collision with root package name */
    private final z f12077g;

    /* renamed from: h  reason: collision with root package name */
    private final y7.l<f7.p, o7.r> f12078h;

    /* renamed from: i  reason: collision with root package name */
    private final y7.l<String, o7.r> f12079i;

    /* renamed from: j  reason: collision with root package name */
    private final y7.l<List<? extends Map<String, ? extends Object>>, o7.r> f12080j;

    /* renamed from: k  reason: collision with root package name */
    private k.d f12081k;

    /* renamed from: l  reason: collision with root package name */
    private final y7.r<List<? extends Map<String, ? extends Object>>, byte[], Integer, Integer, o7.r> f12082l;

    /* renamed from: m  reason: collision with root package name */
    private final y7.l<String, o7.r> f12083m;

    /* renamed from: n  reason: collision with root package name */
    private f7.k f12084n;

    /* renamed from: o  reason: collision with root package name */
    private t f12085o;

    /* renamed from: p  reason: collision with root package name */
    private final y7.l<Integer, o7.r> f12086p;

    /* renamed from: q  reason: collision with root package name */
    private final y7.l<Double, o7.r> f12087q;

    /* loaded from: classes.dex */
    static final class a extends kotlin.jvm.internal.l implements y7.l<String, o7.r> {
        a() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(v this$0, String it) {
            kotlin.jvm.internal.k.e(this$0, "this$0");
            kotlin.jvm.internal.k.e(it, "$it");
            k.d dVar = this$0.f12081k;
            if (dVar != null) {
                dVar.error("MobileScanner", it, null);
            }
            this$0.f12081k = null;
        }

        public final void d(final String it) {
            kotlin.jvm.internal.k.e(it, "it");
            Handler handler = new Handler(Looper.getMainLooper());
            final v vVar = v.this;
            handler.post(new Runnable() { // from class: n6.u
                @Override // java.lang.Runnable
                public final void run() {
                    v.a.e(v.this, it);
                }
            });
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(String str) {
            d(str);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class b extends kotlin.jvm.internal.l implements y7.l<List<? extends Map<String, ? extends Object>>, o7.r> {
        b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(v this$0, List list) {
            Map f10;
            kotlin.jvm.internal.k.e(this$0, "this$0");
            k.d dVar = this$0.f12081k;
            if (dVar != null) {
                f10 = p7.e0.f(o7.o.a("name", "barcode"), o7.o.a("data", list));
                dVar.success(f10);
            }
            this$0.f12081k = null;
        }

        public final void d(final List<? extends Map<String, ? extends Object>> list) {
            Handler handler = new Handler(Looper.getMainLooper());
            final v vVar = v.this;
            handler.post(new Runnable() { // from class: n6.w
                @Override // java.lang.Runnable
                public final void run() {
                    v.b.e(v.this, list);
                }
            });
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(List<? extends Map<String, ? extends Object>> list) {
            d(list);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class c extends kotlin.jvm.internal.l implements y7.r<List<? extends Map<String, ? extends Object>>, byte[], Integer, Integer, o7.r> {
        c() {
            super(4);
        }

        public final void a(List<? extends Map<String, ? extends Object>> barcodes, byte[] bArr, Integer num, Integer num2) {
            Map<String, ? extends Object> f10;
            Map<String, ? extends Object> f11;
            kotlin.jvm.internal.k.e(barcodes, "barcodes");
            if (bArr == null) {
                n6.d dVar = v.this.f12076f;
                f10 = p7.e0.f(o7.o.a("name", "barcode"), o7.o.a("data", barcodes));
                dVar.d(f10);
                return;
            }
            n6.d dVar2 = v.this.f12076f;
            kotlin.jvm.internal.k.b(num);
            kotlin.jvm.internal.k.b(num2);
            f11 = p7.e0.f(o7.o.a("name", "barcode"), o7.o.a("data", barcodes), o7.o.a("image", bArr), o7.o.a("width", Double.valueOf(num.intValue())), o7.o.a("height", Double.valueOf(num2.intValue())));
            dVar2.d(f11);
        }

        @Override // y7.r
        public /* bridge */ /* synthetic */ o7.r f(List<? extends Map<String, ? extends Object>> list, byte[] bArr, Integer num, Integer num2) {
            a(list, bArr, num, num2);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class d extends kotlin.jvm.internal.l implements y7.l<String, o7.r> {
        d() {
            super(1);
        }

        public final void a(String error) {
            Map<String, ? extends Object> f10;
            kotlin.jvm.internal.k.e(error, "error");
            n6.d dVar = v.this.f12076f;
            f10 = p7.e0.f(o7.o.a("name", "error"), o7.o.a("data", error));
            dVar.d(f10);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(String str) {
            a(str);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    public static final class e implements z.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k.d f12092a;

        e(k.d dVar) {
            this.f12092a = dVar;
        }

        @Override // n6.z.b
        public void a(String str, String str2) {
            k.d dVar;
            Boolean bool;
            if (str == null) {
                dVar = this.f12092a;
                bool = Boolean.TRUE;
            } else if (!kotlin.jvm.internal.k.a(str, "CameraAccessDenied")) {
                this.f12092a.error(str, str2, null);
                return;
            } else {
                dVar = this.f12092a;
                bool = Boolean.FALSE;
            }
            dVar.success(bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class f extends kotlin.jvm.internal.l implements y7.l<o6.c, o7.r> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ k.d f12093e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(k.d dVar) {
            super(1);
            this.f12093e = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(k.d result, o6.c it) {
            Map f10;
            Map f11;
            kotlin.jvm.internal.k.e(result, "$result");
            kotlin.jvm.internal.k.e(it, "$it");
            f10 = p7.e0.f(o7.o.a("width", Double.valueOf(it.e())), o7.o.a("height", Double.valueOf(it.b())));
            f11 = p7.e0.f(o7.o.a("textureId", Long.valueOf(it.c())), o7.o.a("size", f10), o7.o.a("currentTorchState", Integer.valueOf(it.a())), o7.o.a("numberOfCameras", Integer.valueOf(it.d())));
            result.success(f11);
        }

        public final void d(final o6.c it) {
            kotlin.jvm.internal.k.e(it, "it");
            Handler handler = new Handler(Looper.getMainLooper());
            final k.d dVar = this.f12093e;
            handler.post(new Runnable() { // from class: n6.x
                @Override // java.lang.Runnable
                public final void run() {
                    v.f.e(k.d.this, it);
                }
            });
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(o6.c cVar) {
            d(cVar);
            return o7.r.f12379a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class g extends kotlin.jvm.internal.l implements y7.l<Exception, o7.r> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ k.d f12094e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(k.d dVar) {
            super(1);
            this.f12094e = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Exception it, k.d result) {
            kotlin.jvm.internal.k.e(it, "$it");
            kotlin.jvm.internal.k.e(result, "$result");
            result.error("MobileScanner", it instanceof n6.a ? "Called start() while already started" : it instanceof n6.e ? "Error occurred when setting up camera!" : it instanceof d0 ? "No camera found or failed to open camera!" : "Unknown error occurred.", null);
        }

        public final void d(final Exception it) {
            kotlin.jvm.internal.k.e(it, "it");
            Handler handler = new Handler(Looper.getMainLooper());
            final k.d dVar = this.f12094e;
            handler.post(new Runnable() { // from class: n6.y
                @Override // java.lang.Runnable
                public final void run() {
                    v.g.e(it, dVar);
                }
            });
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(Exception exc) {
            d(exc);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class h extends kotlin.jvm.internal.l implements y7.l<Integer, o7.r> {
        h() {
            super(1);
        }

        public final void a(int i10) {
            Map<String, ? extends Object> f10;
            n6.d dVar = v.this.f12076f;
            f10 = p7.e0.f(o7.o.a("name", "torchState"), o7.o.a("data", Integer.valueOf(i10)));
            dVar.d(f10);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(Integer num) {
            a(num.intValue());
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class i extends kotlin.jvm.internal.l implements y7.l<Double, o7.r> {
        i() {
            super(1);
        }

        public final void a(double d10) {
            Map<String, ? extends Object> f10;
            n6.d dVar = v.this.f12076f;
            f10 = p7.e0.f(o7.o.a("name", "zoomScaleState"), o7.o.a("data", Double.valueOf(d10)));
            dVar.d(f10);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(Double d10) {
            a(d10.doubleValue());
            return o7.r.f12379a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(Activity activity, n6.d barcodeHandler, f7.c binaryMessenger, z permissions, y7.l<? super f7.p, o7.r> addPermissionListener, TextureRegistry textureRegistry) {
        kotlin.jvm.internal.k.e(activity, "activity");
        kotlin.jvm.internal.k.e(barcodeHandler, "barcodeHandler");
        kotlin.jvm.internal.k.e(binaryMessenger, "binaryMessenger");
        kotlin.jvm.internal.k.e(permissions, "permissions");
        kotlin.jvm.internal.k.e(addPermissionListener, "addPermissionListener");
        kotlin.jvm.internal.k.e(textureRegistry, "textureRegistry");
        this.f12075e = activity;
        this.f12076f = barcodeHandler;
        this.f12077g = permissions;
        this.f12078h = addPermissionListener;
        this.f12079i = new a();
        this.f12080j = new b();
        c cVar = new c();
        this.f12082l = cVar;
        d dVar = new d();
        this.f12083m = dVar;
        this.f12086p = new h();
        this.f12087q = new i();
        f7.k kVar = new f7.k(binaryMessenger, "dev.steenbakker.mobile_scanner/scanner/method");
        this.f12084n = kVar;
        kotlin.jvm.internal.k.b(kVar);
        kVar.e(this);
        this.f12085o = new t(activity, textureRegistry, cVar, dVar, null, 16, null);
    }

    private final void d(f7.j jVar, k.d dVar) {
        this.f12081k = dVar;
        Uri fromFile = Uri.fromFile(new File(jVar.f8864b.toString()));
        t tVar = this.f12085o;
        kotlin.jvm.internal.k.b(tVar);
        kotlin.jvm.internal.k.b(fromFile);
        tVar.w(fromFile, null, this.f12080j, this.f12079i);
    }

    private final void f(k.d dVar) {
        try {
            t tVar = this.f12085o;
            kotlin.jvm.internal.k.b(tVar);
            tVar.K();
            dVar.success(null);
        } catch (f0 unused) {
            dVar.error("MobileScanner", "Called resetScale() while stopped!", null);
        }
    }

    private final void g(f7.j jVar, k.d dVar) {
        String str;
        try {
            t tVar = this.f12085o;
            kotlin.jvm.internal.k.b(tVar);
            Object obj = jVar.f8864b;
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.Double");
            tVar.M(((Double) obj).doubleValue());
            dVar.success(null);
        } catch (e0 unused) {
            str = "Scale should be within 0 and 1";
            dVar.error("MobileScanner", str, null);
        } catch (f0 unused2) {
            str = "Called setScale() while stopped!";
            dVar.error("MobileScanner", str, null);
        }
    }

    private final void h(f7.j jVar, k.d dVar) {
        Object p10;
        int[] E;
        b.a b10;
        Object p11;
        Boolean bool = (Boolean) jVar.a("torch");
        boolean booleanValue = bool == null ? false : bool.booleanValue();
        Integer num = (Integer) jVar.a("facing");
        int intValue = num == null ? 0 : num.intValue();
        List<Number> list = (List) jVar.a("formats");
        Boolean bool2 = (Boolean) jVar.a("returnImage");
        boolean booleanValue2 = bool2 == null ? false : bool2.booleanValue();
        Integer num2 = (Integer) jVar.a("speed");
        int intValue2 = num2 == null ? 1 : num2.intValue();
        Integer num3 = (Integer) jVar.a("timeout");
        int intValue3 = num3 == null ? 250 : num3.intValue();
        List list2 = (List) jVar.a("cameraResolution");
        Boolean bool3 = (Boolean) jVar.a("useNewCameraSelector");
        boolean booleanValue3 = bool3 == null ? false : bool3.booleanValue();
        z5.b bVar = null;
        Size size = list2 != null ? new Size(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue()) : null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Number number : list) {
                arrayList.add(Integer.valueOf(o6.a.Companion.a(number.intValue()).i()));
            }
            if (arrayList.size() == 1) {
                b.a aVar = new b.a();
                p11 = p7.v.p(arrayList);
                b10 = aVar.b(((Number) p11).intValue(), new int[0]);
            } else {
                b.a aVar2 = new b.a();
                p10 = p7.v.p(arrayList);
                int intValue4 = ((Number) p10).intValue();
                E = p7.v.E(arrayList.subList(1, arrayList.size()));
                b10 = aVar2.b(intValue4, Arrays.copyOf(E, E.length));
            }
            bVar = b10.a();
        }
        x.q qVar = intValue == 0 ? x.q.f16006b : x.q.f16007c;
        kotlin.jvm.internal.k.b(qVar);
        o6.b bVar2 = intValue2 != 0 ? intValue2 != 1 ? o6.b.UNRESTRICTED : o6.b.NORMAL : o6.b.NO_DUPLICATES;
        t tVar = this.f12085o;
        kotlin.jvm.internal.k.b(tVar);
        tVar.O(bVar, booleanValue2, qVar, booleanValue, bVar2, this.f12086p, this.f12087q, new f(dVar), new g(dVar), intValue3, size, booleanValue3);
    }

    private final void i(k.d dVar) {
        try {
            t tVar = this.f12085o;
            kotlin.jvm.internal.k.b(tVar);
            tVar.U();
            dVar.success(null);
        } catch (n6.b unused) {
            dVar.success(null);
        }
    }

    private final void j(k.d dVar) {
        t tVar = this.f12085o;
        if (tVar != null) {
            tVar.V();
        }
        dVar.success(null);
    }

    private final void k(f7.j jVar, k.d dVar) {
        t tVar = this.f12085o;
        if (tVar != null) {
            tVar.N((List) jVar.a("rect"));
        }
        dVar.success(null);
    }

    public final void e(y6.c activityPluginBinding) {
        kotlin.jvm.internal.k.e(activityPluginBinding, "activityPluginBinding");
        f7.k kVar = this.f12084n;
        if (kVar != null) {
            kVar.e(null);
        }
        this.f12084n = null;
        t tVar = this.f12085o;
        if (tVar != null) {
            tVar.F();
        }
        this.f12085o = null;
        f7.p c10 = this.f12077g.c();
        if (c10 != null) {
            activityPluginBinding.c(c10);
        }
    }

    @Override // f7.k.c
    public void onMethodCall(f7.j call, k.d result) {
        kotlin.jvm.internal.k.e(call, "call");
        kotlin.jvm.internal.k.e(result, "result");
        if (this.f12085o == null) {
            result.error("MobileScanner", "Called " + call.f8863a + " before initializing.", null);
            return;
        }
        String str = call.f8863a;
        if (str != null) {
            switch (str.hashCode()) {
                case -1688013509:
                    if (str.equals("resetScale")) {
                        f(result);
                        return;
                    }
                    break;
                case -655811320:
                    if (str.equals("toggleTorch")) {
                        j(result);
                        return;
                    }
                    break;
                case 3540994:
                    if (str.equals("stop")) {
                        i(result);
                        return;
                    }
                    break;
                case 16698223:
                    if (str.equals("analyzeImage")) {
                        d(call, result);
                        return;
                    }
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        h(call, result);
                        return;
                    }
                    break;
                case 109757585:
                    if (str.equals("state")) {
                        result.success(Integer.valueOf(this.f12077g.d(this.f12075e)));
                        return;
                    }
                    break;
                case 1095692943:
                    if (str.equals("request")) {
                        this.f12077g.e(this.f12075e, this.f12078h, new e(result));
                        return;
                    }
                    break;
                case 1403963912:
                    if (str.equals("setScale")) {
                        g(call, result);
                        return;
                    }
                    break;
                case 2023844470:
                    if (str.equals("updateScanWindow")) {
                        k(call, result);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
