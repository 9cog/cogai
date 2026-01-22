package io.flutter.plugin.platform;

import android.content.Context;
/* loaded from: classes.dex */
public abstract class l {
    private final f7.i<Object> createArgsCodec;

    public l(f7.i<Object> iVar) {
        this.createArgsCodec = iVar;
    }

    public abstract k create(Context context, int i10, Object obj);

    public final f7.i<Object> getCreateArgsCodec() {
        return this.createArgsCodec;
    }
}
