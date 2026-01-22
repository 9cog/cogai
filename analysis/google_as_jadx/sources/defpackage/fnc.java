package defpackage;
/* compiled from: PG */
/* renamed from: fnc  reason: default package */
/* loaded from: classes.dex */
public final class fnc extends mnz implements mpl {
    public static final fnc a;
    private static volatile mpr i;
    public int b;
    public fmu c;
    public moo d = emptyProtobufList();
    public fml e;
    public int f;
    public int g;
    public fnf h;

    static {
        fnc fncVar = new fnc();
        a = fncVar;
        mnz.registerDefaultInstance(fnc.class, fncVar);
    }

    private fnc() {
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
                                mpr mprVar = i;
                                if (mprVar == null) {
                                    synchronized (fnc.class) {
                                        mprVar = i;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            i = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return a;
                    }
                    return new mns(a);
                }
                return new fnc();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0001\u0000\u0001ဉ\u0000\u0003\u001b\u0004ဉ\u0002\u0005᠌\u0003\u0006င\u0004\bဉ\u0006", new Object[]{"b", "c", "d", fml.class, "e", "f", mfb.a, "g", "h"});
        }
        return (byte) 1;
    }
}
