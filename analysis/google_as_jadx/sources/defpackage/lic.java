package defpackage;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lic  reason: default package */
/* loaded from: classes.dex */
public class lic extends lhp implements lmp {
    private static final long serialVersionUID = 0;
    private final transient lhz emptySet;

    public lic(lgy lgyVar, int i) {
        super(lgyVar, i);
        this.emptySet = o(null);
    }

    private static lhz o(Comparator comparator) {
        if (comparator == null) {
            return lmi.a;
        }
        return lif.Q(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        lgg lidVar;
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            lgu lguVar = new lgu();
            int i = 0;
            for (int i2 = 0; i2 < readInt; i2++) {
                Object requireNonNull = Objects.requireNonNull(objectInputStream.readObject());
                int readInt2 = objectInputStream.readInt();
                if (readInt2 > 0) {
                    if (comparator == null) {
                        lidVar = new lhx();
                    } else {
                        lidVar = new lid(comparator);
                    }
                    for (int i3 = 0; i3 < readInt2; i3++) {
                        lidVar.c(Objects.requireNonNull(objectInputStream.readObject()));
                    }
                    lhz f = lidVar.f();
                    if (f.size() == readInt2) {
                        lguVar.h(requireNonNull, f);
                        i += readInt2;
                    } else {
                        throw new InvalidObjectException("Duplicate key-value pairs exist for key ".concat(String.valueOf(String.valueOf(requireNonNull))));
                    }
                } else {
                    throw new InvalidObjectException(a.ak(readInt2, "Invalid value count "));
                }
            }
            try {
                lhl.a.C(this, lguVar.b());
                lhl.b.B(this, i);
                lib.a.C(this, o(comparator));
                return;
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        }
        throw new InvalidObjectException(a.ak(readInt, "Invalid key count "));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        Comparator comparator;
        objectOutputStream.defaultWriteObject();
        lhz lhzVar = this.emptySet;
        if (lhzVar instanceof lif) {
            comparator = ((lif) lhzVar).b;
        } else {
            comparator = null;
        }
        objectOutputStream.writeObject(comparator);
        hie.z(this, objectOutputStream);
    }

    @Override // defpackage.lmp
    public final /* bridge */ /* synthetic */ Set A(Object obj) {
        throw null;
    }

    @Override // defpackage.lhp, defpackage.llh
    /* renamed from: a */
    public final lhz b(Object obj) {
        return (lhz) hgz.aB((lhz) this.map.get(obj), this.emptySet);
    }

    @Override // defpackage.lmp
    public final /* bridge */ /* synthetic */ Set d() {
        throw null;
    }

    @Override // defpackage.lhp, defpackage.ldo, defpackage.llh
    public final /* bridge */ /* synthetic */ Collection s() {
        throw null;
    }
}
