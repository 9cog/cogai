package defpackage;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
/* compiled from: PG */
/* renamed from: lgs  reason: default package */
/* loaded from: classes.dex */
public class lgs extends lhp implements lit {
    private static final long serialVersionUID = 0;

    public lgs(lgy lgyVar, int i) {
        super(lgyVar, i);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            lgu lguVar = new lgu();
            int i = 0;
            for (int i2 = 0; i2 < readInt; i2++) {
                Object requireNonNull = Objects.requireNonNull(objectInputStream.readObject());
                int readInt2 = objectInputStream.readInt();
                if (readInt2 > 0) {
                    int i3 = lgq.d;
                    lgl lglVar = new lgl();
                    for (int i4 = 0; i4 < readInt2; i4++) {
                        lglVar.h(Objects.requireNonNull(objectInputStream.readObject()));
                    }
                    lguVar.h(requireNonNull, lglVar.f());
                    i += readInt2;
                } else {
                    throw new InvalidObjectException(a.ak(readInt2, "Invalid value count "));
                }
            }
            try {
                lhl.a.C(this, lguVar.b());
                lhl.b.B(this, i);
                return;
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        }
        throw new InvalidObjectException(a.ak(readInt, "Invalid key count "));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        hie.z(this, objectOutputStream);
    }

    @Override // defpackage.lhp, defpackage.llh
    /* renamed from: a */
    public final lgq b(Object obj) {
        lgq lgqVar = (lgq) this.map.get(obj);
        if (lgqVar == null) {
            int i = lgq.d;
            return lmc.a;
        }
        return lgqVar;
    }
}
