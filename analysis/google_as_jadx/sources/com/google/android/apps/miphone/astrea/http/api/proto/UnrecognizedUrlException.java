package com.google.android.apps.miphone.astrea.http.api.proto;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class UnrecognizedUrlException extends mnz implements mpl {
    private static final UnrecognizedUrlException DEFAULT_INSTANCE;
    private static volatile mpr PARSER;
    private String url_ = "";

    static {
        UnrecognizedUrlException unrecognizedUrlException = new UnrecognizedUrlException();
        DEFAULT_INSTANCE = unrecognizedUrlException;
        mnz.registerDefaultInstance(UnrecognizedUrlException.class, unrecognizedUrlException);
    }

    private UnrecognizedUrlException() {
    }

    public static UnrecognizedUrlException getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        int ordinal = mnyVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                mpr mprVar = PARSER;
                                if (mprVar == null) {
                                    synchronized (UnrecognizedUrlException.class) {
                                        mprVar = PARSER;
                                        if (mprVar == null) {
                                            mprVar = new mnt(DEFAULT_INSTANCE);
                                            PARSER = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return DEFAULT_INSTANCE;
                    }
                    return new mns(DEFAULT_INSTANCE);
                }
                return new UnrecognizedUrlException();
            }
            return newMessageInfo(DEFAULT_INSTANCE, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
