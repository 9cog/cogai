package com.google.android.libraries.micore.learning.base;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ErrorStatusException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ErrorStatusException(int i, String str) {
        super(r2, null);
        String format;
        int i2 = ihs.a;
        if (str == null) {
            format = ihs.a(i);
        } else {
            format = String.format("%s: %s", ihs.a(i), str);
        }
    }
}
