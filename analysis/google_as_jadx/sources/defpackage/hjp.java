package defpackage;

import com.google.android.gms.common.api.Status;
/* compiled from: PG */
/* renamed from: hjp  reason: default package */
/* loaded from: classes.dex */
public class hjp extends Exception {
    @Deprecated
    public final Status a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hjp(Status status) {
        super(r0 + ": " + r1);
        int i = status.a;
        String str = status.b;
        str = str == null ? "" : str;
        this.a = status;
    }
}
