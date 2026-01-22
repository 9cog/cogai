package a5;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import y4.d;
/* loaded from: classes.dex */
public abstract class b<T> extends a<T> implements Serializable {

    /* renamed from: e  reason: collision with root package name */
    private final Type f101e;

    /* JADX INFO: Access modifiers changed from: protected */
    public b() {
        Type a10 = a();
        this.f101e = a10;
        d.j(!(a10 instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", a10);
    }

    public final Type b() {
        return this.f101e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f101e.equals(((b) obj).f101e);
        }
        return false;
    }

    public int hashCode() {
        return this.f101e.hashCode();
    }

    public String toString() {
        return c.a(this.f101e);
    }
}
