package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
/* compiled from: PG */
/* renamed from: ljq  reason: default package */
/* loaded from: classes.dex */
final class ljq extends lje {
    private static final long serialVersionUID = 3;

    public ljq(ljr ljrVar, ljr ljrVar2, kyz kyzVar, int i, ConcurrentMap concurrentMap) {
        super(ljrVar, ljrVar2, kyzVar, i, concurrentMap);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ConcurrentMap lkpVar;
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        ljc ljcVar = new ljc();
        int i = ljcVar.b;
        boolean z5 = false;
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        hgz.ao(z, "initial capacity was already set to %s", i);
        if (readInt >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        hgz.aa(z2);
        ljcVar.b = readInt;
        ljcVar.f(this.a);
        ljr ljrVar = ljcVar.e;
        if (ljrVar == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        hgz.aq(z3, "Value strength was already set to %s", ljrVar);
        ljr ljrVar2 = this.b;
        hgz.at(ljrVar2);
        ljcVar.e = ljrVar2;
        if (ljrVar2 != ljr.STRONG) {
            ljcVar.a = true;
        }
        ljcVar.e(this.c);
        int i2 = this.d;
        int i3 = ljcVar.c;
        if (i3 == -1) {
            z4 = true;
        } else {
            z4 = false;
        }
        hgz.ao(z4, "concurrency level was already set to %s", i3);
        if (i2 > 0) {
            z5 = true;
        }
        hgz.aa(z5);
        ljcVar.c = i2;
        if (!ljcVar.a) {
            lkpVar = new ConcurrentHashMap(ljcVar.b(), 0.75f, ljcVar.a());
        } else {
            int i4 = lkp.k;
            if (ljcVar.c() == ljr.STRONG && ljcVar.d() == ljr.STRONG) {
                lkpVar = new lkp(ljcVar, lju.a);
            } else if (ljcVar.c() == ljr.STRONG && ljcVar.d() == ljr.WEAK) {
                lkpVar = new lkp(ljcVar, lju.c);
            } else if (ljcVar.c() == ljr.WEAK && ljcVar.d() == ljr.STRONG) {
                lkpVar = new lkp(ljcVar, lju.e);
            } else if (ljcVar.c() == ljr.WEAK && ljcVar.d() == ljr.WEAK) {
                lkpVar = new lkp(ljcVar, lju.f);
            } else {
                throw new AssertionError();
            }
        }
        this.e = lkpVar;
        while (true) {
            Object readObject = objectInputStream.readObject();
            if (readObject == null) {
                return;
            }
            this.e.put(readObject, objectInputStream.readObject());
        }
    }

    private Object readResolve() {
        return this.e;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.e.size());
        for (Map.Entry entry : this.e.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
        objectOutputStream.writeObject(null);
    }
}
