package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lbq  reason: default package */
/* loaded from: classes.dex */
public class lbq implements Serializable, lak {
    private static final long serialVersionUID = 1;
    public final lco a;

    public lbq(lco lcoVar) {
        this.a = lcoVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use ManualSerializationProxy");
    }

    @Override // defpackage.lak
    public final void l() {
        this.a.clear();
    }

    Object writeReplace() {
        return new lbr(this.a);
    }
}
