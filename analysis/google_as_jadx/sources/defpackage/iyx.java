package defpackage;
/* compiled from: PG */
/* renamed from: iyx  reason: default package */
/* loaded from: classes.dex */
public final class iyx {
    public final jad a;
    public final jay b;
    public final Class c;
    public final hie d;

    public iyx(Class cls, jad jadVar, jay jayVar) {
        this.d = hie.p(cls);
        this.a = jadVar;
        this.b = jayVar;
        this.c = cls;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iyx)) {
            return false;
        }
        iyx iyxVar = (iyx) obj;
        if (ogo.i(this.d, iyxVar.d) && ogo.i(this.a, iyxVar.a) && ogo.i(this.b, iyxVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.d.hashCode() * 31) + this.a.hashCode();
        jay jayVar = this.b;
        if (jayVar == null) {
            hashCode = 0;
        } else {
            hashCode = jayVar.hashCode();
        }
        return (hashCode2 * 31) + hashCode;
    }

    public final String toString() {
        String str;
        int i = ogx.a;
        String c = new ogj(this.a.getClass()).c();
        jay jayVar = this.b;
        if (jayVar != null) {
            str = jayVar.a;
        } else {
            str = null;
        }
        hie hieVar = this.d;
        return ogy.k("\n      ConnectionRequest(\n        connectionName=" + hieVar + "\n        requester=" + c + "\n        policy=" + str + "\n      )\n    ");
    }
}
