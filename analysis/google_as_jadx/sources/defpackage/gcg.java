package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
/* compiled from: PG */
/* renamed from: gcg  reason: default package */
/* loaded from: classes.dex */
final class gcg {
    private static final lph d = fls.a;
    public final int a;
    public Bitmap b;
    public mbc c = new mbc();
    private long e;

    public gcg(int i, Bitmap bitmap, Bundle bundle) {
        this.e = -1L;
        this.a = i;
        this.b = bitmap;
        doz.M(bundle);
        doz.K(bundle);
        this.e = doz.L(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Bitmap bitmap, long j) {
        this.b = bitmap;
        this.e = j;
        b();
    }

    public final void b() {
        mbc mbcVar = this.c;
        this.c = new mbc();
        mbcVar.d(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean c(long j, int i) {
        long abs = Math.abs(this.e - j);
        if (abs > 100) {
            ((lpe) d.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentInfo", "checkContentInfo", 94, "ContentInfo.java")).u("-- CaptureTimestampMs in ContentInfo and extractContents call expired with time difference in ms %s.", abs);
            return false;
        } else if (this.a != i) {
            ((lpe) ((lpe) d.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentInfo", "checkContentInfo", 102, "ContentInfo.java")).s("Passed in taskId does not match the <taskId, bitmap> pair");
            return false;
        } else {
            return true;
        }
    }
}
