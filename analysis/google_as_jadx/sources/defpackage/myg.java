package defpackage;
/* compiled from: PG */
/* renamed from: myg  reason: default package */
/* loaded from: classes.dex */
public final class myg extends mnz implements mpl {
    public static final myg a;
    public static final mnx b;
    private static volatile mpr i;
    public int c;
    public String d = "";
    public moo e = emptyProtobufList();
    public String f = "";
    public String g = "";
    public boolean h;

    static {
        myg mygVar = new myg();
        a = mygVar;
        mnz.registerDefaultInstance(myg.class, mygVar);
        b = mnz.newSingularGeneratedExtension(naa.a, mygVar, mygVar, null, 420374974, mqr.MESSAGE, myg.class);
    }

    private myg() {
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
                                    synchronized (myg.class) {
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
                return new myg();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003", new Object[]{"c", "d", "e", nay.class, "f", "g", "h"});
        }
        return (byte) 1;
    }
}
