package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: kzi  reason: default package */
/* loaded from: classes.dex */
public abstract class kzi implements Serializable {
    private static final long serialVersionUID = 0;

    public static kzi f() {
        return kyi.a;
    }

    public static kzi g(Object obj) {
        if (obj == null) {
            return kyi.a;
        }
        return new kzm(obj);
    }

    public static kzi h(Object obj) {
        hgz.at(obj);
        return new kzm(obj);
    }

    public abstract kzi a(kza kzaVar);

    public abstract Object b();

    public abstract Object c(Object obj);

    public abstract Object d();

    public abstract boolean e();

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
