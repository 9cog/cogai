package com.google.android.apps.miphone.aiai.common.executors.bounded;

import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class OverflowException extends RuntimeException {
    private final String a;

    public OverflowException(int i, Map map, int i2, String str) {
        List ap = obr.ap(map.entrySet(), new eel());
        this.a = obr.aE(ap, "", "[ threadNameFormat = " + str + " ][ queueSizeLimit = " + i + " ]", null, i2, "", new eek(i), 4);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.a;
    }
}
