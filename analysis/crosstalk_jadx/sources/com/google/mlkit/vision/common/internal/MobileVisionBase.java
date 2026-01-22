package com.google.mlkit.vision.common.internal;

import androidx.lifecycle.g;
import androidx.lifecycle.k;
import androidx.lifecycle.t;
import b3.j;
import b3.r;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import r3.jb;
import w3.g;
import w3.l;
import w3.o;
import x5.f;
/* loaded from: classes.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, k {

    /* renamed from: j  reason: collision with root package name */
    private static final j f8216j = new j("MobileVisionBase", "");

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ int f8217k = 0;

    /* renamed from: e  reason: collision with root package name */
    private final AtomicBoolean f8218e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    private final f f8219f;

    /* renamed from: g  reason: collision with root package name */
    private final w3.b f8220g;

    /* renamed from: h  reason: collision with root package name */
    private final Executor f8221h;

    /* renamed from: i  reason: collision with root package name */
    private final l f8222i;

    public MobileVisionBase(f<DetectionResultT, e6.a> fVar, Executor executor) {
        this.f8219f = fVar;
        w3.b bVar = new w3.b();
        this.f8220g = bVar;
        this.f8221h = executor;
        fVar.c();
        this.f8222i = fVar.a(executor, new Callable() { // from class: f6.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i10 = MobileVisionBase.f8217k;
                return null;
            }
        }, bVar.b()).e(new g() { // from class: com.google.mlkit.vision.common.internal.c
            @Override // w3.g
            public final void d(Exception exc) {
                MobileVisionBase.f8216j.d("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    public synchronized l<DetectionResultT> c(final e6.a aVar) {
        r.l(aVar, "InputImage can not be null");
        if (this.f8218e.get()) {
            return o.c(new t5.a("This detector is already closed!", 14));
        } else if (aVar.k() < 32 || aVar.g() < 32) {
            return o.c(new t5.a("InputImage width and height should be at least 32!", 3));
        } else {
            return this.f8219f.a(this.f8221h, new Callable() { // from class: com.google.mlkit.vision.common.internal.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return MobileVisionBase.this.h(aVar);
                }
            }, this.f8220g.b());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, z5.a
    @t(g.a.ON_DESTROY)
    public synchronized void close() {
        if (this.f8218e.getAndSet(true)) {
            return;
        }
        this.f8220g.a();
        this.f8219f.e(this.f8221h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object h(e6.a aVar) {
        jb h10 = jb.h("detectorTaskWithResource#run");
        h10.b();
        try {
            Object i10 = this.f8219f.i(aVar);
            h10.close();
            return i10;
        } catch (Throwable th) {
            try {
                h10.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }
}
