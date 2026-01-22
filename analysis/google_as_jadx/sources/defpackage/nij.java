package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: nij  reason: default package */
/* loaded from: classes.dex */
public abstract class nij extends nhy {
    public nje b(Map map) {
        throw null;
    }

    public abstract String c();

    public abstract void d();

    public abstract void e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return false;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("policy", c());
        aA.e("priority", 5);
        aA.g("available", true);
        return aA.toString();
    }
}
