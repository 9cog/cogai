package androidx.camera.camera2.internal;

import androidx.camera.core.impl.v2;
/* loaded from: classes.dex */
public class k3 {

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1911a;

        static {
            int[] iArr = new int[v2.b.values().length];
            f1911a = iArr;
            try {
                iArr[v2.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1911a[v2.b.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1911a[v2.b.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1911a[v2.b.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1911a[v2.b.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int a(v2.b bVar, int i10) {
        int i11 = a.f1911a[bVar.ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? 3 : 1 : i10 == 2 ? 5 : 2;
    }

    public static int b(v2.b bVar, int i10) {
        int i11 = a.f1911a[bVar.ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? 3 : 1 : i10 == 2 ? 5 : 1;
    }
}
