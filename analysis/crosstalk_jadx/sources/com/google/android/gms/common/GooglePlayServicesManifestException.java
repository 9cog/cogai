package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;
@KeepName
/* loaded from: classes.dex */
public class GooglePlayServicesManifestException extends IllegalStateException {

    /* renamed from: e  reason: collision with root package name */
    private final int f6310e;

    public GooglePlayServicesManifestException(int i10, String str) {
        super(str);
        this.f6310e = i10;
    }
}
