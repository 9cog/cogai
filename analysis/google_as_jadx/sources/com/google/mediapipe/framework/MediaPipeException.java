package com.google.mediapipe.framework;

import java.nio.charset.StandardCharsets;
/* compiled from: PG */
/* loaded from: classes.dex */
public class MediaPipeException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaPipeException(int i, String str) {
        super(r0 + ": " + str);
        String str2 = mle.values()[i].s;
        mle mleVar = mle.values()[i];
    }

    MediaPipeException(int i, byte[] bArr) {
        this(i, new String(bArr, StandardCharsets.UTF_8));
    }
}
