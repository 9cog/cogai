package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final Map f6407a = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final Map f6408b = Collections.synchronizedMap(new WeakHashMap());

    private final void f(boolean z9, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.f6407a) {
            hashMap = new HashMap(this.f6407a);
        }
        synchronized (this.f6408b) {
            hashMap2 = new HashMap(this.f6408b);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z9 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).b(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z9 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((w3.m) entry2.getKey()).d(new z2.b(status));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(w3.m mVar, boolean z9) {
        this.f6408b.put(mVar, Boolean.valueOf(z9));
        mVar.a().c(new i(this, mVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i10, String str) {
        String str2;
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i10 != 1) {
            str2 = i10 == 3 ? " due to dead object exception." : " due to dead object exception.";
            if (str != null) {
                sb.append(" Last reason for disconnect: ");
                sb.append(str);
            }
            f(true, new Status(20, sb.toString()));
        }
        str2 = " due to service disconnection.";
        sb.append(str2);
        if (str != null) {
        }
        f(true, new Status(20, sb.toString()));
    }

    public final void d() {
        f(false, b.f6348p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean e() {
        return (this.f6407a.isEmpty() && this.f6408b.isEmpty()) ? false : true;
    }
}
