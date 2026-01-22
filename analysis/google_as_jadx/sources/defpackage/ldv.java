package defpackage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: ldv  reason: default package */
/* loaded from: classes.dex */
public final class ldv extends lcu {
    private static final long serialVersionUID = 0;
    transient int c;

    public ldv() {
        super(new lem(null));
        hgz.S(3, "expectedValuesPerKey");
        this.c = 3;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.c = 3;
        int readInt = objectInputStream.readInt();
        o(new lem());
        hie.y(this, objectInputStream, readInt);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        hie.z(this, objectOutputStream);
    }

    @Override // defpackage.lcu, defpackage.ldj
    public final /* bridge */ /* synthetic */ Collection a() {
        return new ArrayList(this.c);
    }
}
