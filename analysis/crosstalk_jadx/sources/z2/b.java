package z2;

import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public class b extends Exception {
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    protected final Status f16770e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(Status status) {
        super(r0 + ": " + r1);
        int c10 = status.c();
        String d10 = status.d() != null ? status.d() : "";
        this.f16770e = status;
    }

    public Status a() {
        return this.f16770e;
    }

    public int b() {
        return this.f16770e.c();
    }
}
