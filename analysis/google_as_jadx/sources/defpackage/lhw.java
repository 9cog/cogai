package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lhw  reason: default package */
/* loaded from: classes.dex */
public final class lhw extends ldq implements Serializable {
    public static final lhw a;
    public static final lhw b;
    private final transient lgq c;

    static {
        int i = lgq.d;
        a = new lhw(lmc.a);
        b = new lhw(lgq.m(llu.a));
    }

    public lhw(lgq lgqVar) {
        this.c = lgqVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // defpackage.llv
    public final /* bridge */ /* synthetic */ Set a() {
        if (this.c.isEmpty()) {
            return lmi.a;
        }
        lgq lgqVar = this.c;
        llu lluVar = llu.a;
        return new lmj(lgqVar, llt.a);
    }

    Object writeReplace() {
        return new lhv(this.c);
    }
}
