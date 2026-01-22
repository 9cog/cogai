package androidx.camera.core.impl;

import android.content.Context;
/* loaded from: classes.dex */
public interface v2 {

    /* renamed from: a  reason: collision with root package name */
    public static final v2 f2482a = new a();

    /* loaded from: classes.dex */
    class a implements v2 {
        a() {
        }

        @Override // androidx.camera.core.impl.v2
        public t0 a(b bVar, int i10) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* loaded from: classes.dex */
    public interface c {
        v2 a(Context context);
    }

    t0 a(b bVar, int i10);
}
