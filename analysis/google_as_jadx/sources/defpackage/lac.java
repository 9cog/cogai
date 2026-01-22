package defpackage;

import java.io.ObjectInputStream;
import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lac  reason: default package */
/* loaded from: classes.dex */
public final class lac implements Serializable, lab {
    private static final long serialVersionUID = 0;
    final lab a;
    volatile transient boolean b;
    transient Object c;
    private transient luy d = new luy(null, null);

    public lac(lab labVar) {
        hgz.at(labVar);
        this.a = labVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.d = new luy(null, null);
    }

    @Override // defpackage.lab
    public final Object a() {
        if (!this.b) {
            synchronized (this.d) {
                if (!this.b) {
                    Object a = this.a.a();
                    this.c = a;
                    this.b = true;
                    return a;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj;
        if (this.b) {
            obj = "<supplier that returned " + String.valueOf(this.c) + ">";
        } else {
            obj = this.a;
        }
        return bfn.c(obj, "Suppliers.memoize(", ")");
    }
}
