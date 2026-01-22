package defpackage;

import android.util.LruCache;
import android.view.contentcapture.ContentCaptureSessionId;
/* compiled from: PG */
/* renamed from: hbu  reason: default package */
/* loaded from: classes.dex */
final class hbu extends LruCache {
    public hbu() {
        super(5);
    }

    @Override // android.util.LruCache
    protected final /* synthetic */ Object create(Object obj) {
        return ((ContentCaptureSessionId) obj).toString();
    }
}
