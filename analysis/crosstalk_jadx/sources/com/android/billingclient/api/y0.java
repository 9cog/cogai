package com.android.billingclient.api;

import android.content.Context;
/* loaded from: classes.dex */
final class y0 {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f6210a = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized boolean a(Context context) {
        synchronized (y0.class) {
            if (f6210a) {
                return false;
            }
            f6210a = true;
            return false;
        }
    }
}
