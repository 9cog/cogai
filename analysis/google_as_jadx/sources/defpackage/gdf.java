package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: gdf  reason: default package */
/* loaded from: classes.dex */
public final class gdf {
    public static final lph a = flw.a;
    public long b;
    public ScheduledFuture c;
    public Uri d;
    private final ScheduledExecutorService g;
    private long j = -1;
    public mbc e = new mbc();
    private int i = -1;
    private final Runnable f = new Runnable() { // from class: gde
        @Override // java.lang.Runnable
        public final void run() {
            gdf gdfVar = gdf.this;
            synchronized (gdfVar) {
                if (SystemClock.elapsedRealtime() >= gdfVar.b) {
                    gdfVar.b();
                    ((lpe) ((lpe) gdf.a.f()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/BitmapInfoCache", "<init>", 176, "BitmapInfoCache.java")).u("Evicting the bitmap at evictionTimeStampMs: %d", gdfVar.b);
                }
                gdfVar.c = null;
            }
        }
    };
    private Bitmap h = null;

    public gdf(ScheduledExecutorService scheduledExecutorService) {
        this.g = scheduledExecutorService;
    }

    private final synchronized void g() {
        ScheduledFuture scheduledFuture = this.c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.c = null;
        }
    }

    private final synchronized void h() {
        g();
        this.b = SystemClock.elapsedRealtime() + 180000;
        ScheduledExecutorService scheduledExecutorService = this.g;
        this.c = ((eeg) scheduledExecutorService).schedule(this.f, 180000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized Bitmap a() {
        if (this.h != null) {
            h();
        }
        return this.h;
    }

    public final synchronized void b() {
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            bitmap.recycle();
            this.h = null;
        }
    }

    public final synchronized void c() {
        g();
        b();
    }

    public final synchronized void d(int i, Bitmap bitmap, long j, Uri uri) {
        if (j - this.j < 100 && i == this.i) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/BitmapInfoCache", "setBitmapInfo", 63, "BitmapInfoCache.java")).s("Ignoring call to setBitmapInfo.");
            bitmap.recycle();
            return;
        }
        this.i = i;
        this.j = j;
        this.d = uri;
        Bitmap bitmap2 = this.h;
        if (bitmap2 != null && bitmap2 != bitmap) {
            bitmap2.recycle();
        }
        this.h = bitmap;
        h();
        mbc mbcVar = this.e;
        this.e = new mbc();
        mbcVar.d(null);
    }

    public final synchronized void e(Bitmap bitmap) {
        Bitmap bitmap2 = this.h;
        if (bitmap2 != null && bitmap2 != bitmap) {
            bitmap2.recycle();
        } else {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/BitmapInfoCache", "updateWithSoftwareBitmap", 89, "BitmapInfoCache.java")).s("updateWithSoftwareBitmap called out of order");
        }
        this.h = bitmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized boolean f(long j, int i) {
        long abs = Math.abs(this.j - j);
        if (abs > 150) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/BitmapInfoCache", "checkBitmapInfo", 125, "BitmapInfoCache.java")).u("-- CaptureTimestampMs in BitmapInfoCache and ScreenInput call expired with time difference in ms %s.", abs);
            return false;
        } else if (this.i != i) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/BitmapInfoCache", "checkBitmapInfo", 133, "BitmapInfoCache.java")).s("ScreenInput taskId does not match BitmapInfoCache taskId");
            return false;
        } else {
            return true;
        }
    }
}
