package defpackage;

import j$.util.List;
import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ofc  reason: default package */
/* loaded from: classes.dex */
public final class ofc extends ocu implements Serializable, List, java.util.List, ogz {
    private final Enum[] a;

    public ofc(Enum[] enumArr) {
        ogo.e(enumArr, "entries");
        this.a = enumArr;
    }

    private final Object writeReplace() {
        return new ofd(this.a);
    }

    @Override // defpackage.ocq
    public final int a() {
        return this.a.length;
    }

    @Override // defpackage.ocq, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        ogo.e(r3, "element");
        if (obr.aS(this.a, r3.ordinal()) != r3) {
            return false;
        }
        return true;
    }

    @Override // defpackage.ocu, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        obr.f(i, this.a.length);
        return this.a[i];
    }

    @Override // defpackage.ocu, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        ogo.e(r3, "element");
        int ordinal = r3.ordinal();
        if (obr.aS(this.a, ordinal) != r3) {
            return -1;
        }
        return ordinal;
    }

    @Override // defpackage.ocu, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r2 = (Enum) obj;
        ogo.e(r2, "element");
        return indexOf(r2);
    }
}
