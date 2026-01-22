package r8;

import n8.h0;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final h0 f15177a = new h0("NO_OWNER");

    /* renamed from: b  reason: collision with root package name */
    private static final h0 f15178b = new h0("ALREADY_LOCKED_BY_OWNER");

    public static final a a(boolean z9) {
        return new b(z9);
    }

    public static /* synthetic */ a b(boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        return a(z9);
    }
}
