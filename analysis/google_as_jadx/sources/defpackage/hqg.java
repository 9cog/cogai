package defpackage;
/* compiled from: PG */
/* renamed from: hqg  reason: default package */
/* loaded from: classes.dex */
public final class hqg {
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public hqg() {
        throw null;
    }

    public final hqh a() {
        Object obj = this.a;
        if (obj != null) {
            Object obj2 = this.b;
            kzi kziVar = (kzi) obj2;
            mza mzaVar = (mza) obj;
            hqh hqhVar = new hqh(mzaVar, kziVar, (kzi) this.c, (kzi) this.d);
            hgz.at(hqhVar.a);
            return hqhVar;
        }
        throw new IllegalStateException("Missing required properties: sodaCoreConfig");
    }

    public final void b(mza mzaVar) {
        if (mzaVar != null) {
            this.a = mzaVar;
            return;
        }
        throw new NullPointerException("Null sodaCoreConfig");
    }

    public final void c(hqn hqnVar) {
        this.c = kzi.h(hqnVar);
    }

    public final fqz d() {
        Object obj = this.d;
        Object obj2 = this.c;
        return new fqz((mlk) obj, (mlk) obj2, (Float) this.b, (Integer) this.a);
    }

    public hqg(byte[] bArr) {
        kyi kyiVar = kyi.a;
        this.b = kyiVar;
        this.c = kyiVar;
        this.d = kyiVar;
    }

    public hqg(char[] cArr) {
    }
}
