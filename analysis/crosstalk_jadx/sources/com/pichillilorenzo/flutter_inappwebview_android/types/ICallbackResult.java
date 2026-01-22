package com.pichillilorenzo.flutter_inappwebview_android.types;

import f7.k;
/* loaded from: classes.dex */
public interface ICallbackResult<T> extends k.d {
    T decodeResult(Object obj);

    void defaultBehaviour(T t9);

    @Override // f7.k.d
    /* synthetic */ void error(String str, String str2, Object obj);

    boolean nonNullSuccess(T t9);

    @Override // f7.k.d
    /* synthetic */ void notImplemented();

    boolean nullSuccess();

    @Override // f7.k.d
    /* synthetic */ void success(Object obj);
}
