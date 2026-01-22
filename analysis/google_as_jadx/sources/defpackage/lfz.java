package defpackage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: lfz  reason: default package */
/* loaded from: classes.dex */
public final class lfz extends lds {
    private static final long serialVersionUID = 0;
    transient int c;

    public lfz() {
        super(new lem(null));
        this.c = 2;
        hgz.aa(true);
        this.c = 2;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.c = 2;
        int readInt = objectInputStream.readInt();
        o(new lem(null));
        hie.y(this, objectInputStream, readInt);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        hie.z(this, objectOutputStream);
    }

    @Override // defpackage.lds, defpackage.ldj
    public final /* bridge */ /* synthetic */ Collection a() {
        return new leo(this.c);
    }
}
