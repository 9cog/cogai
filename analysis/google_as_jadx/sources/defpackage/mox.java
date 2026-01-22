package defpackage;
/* compiled from: PG */
/* renamed from: mox  reason: default package */
/* loaded from: classes.dex */
public class mox {
    protected volatile mpk a;
    public volatile mmy b;
    private volatile boolean c;

    public final mmy a() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b != null) {
                return this.b;
            }
            if (this.a == null) {
                this.b = mmy.b;
            } else {
                this.b = this.a.toByteString();
            }
            return this.b;
        }
    }

    public final mpk b(mpk mpkVar) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    try {
                        this.a = mpkVar;
                        this.b = mmy.b;
                    } catch (mor unused) {
                        this.c = true;
                        this.a = mpkVar;
                        this.b = mmy.b;
                    }
                }
            }
        }
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mox)) {
            return false;
        }
        mox moxVar = (mox) obj;
        mpk mpkVar = this.a;
        mpk mpkVar2 = moxVar.a;
        if (mpkVar == null && mpkVar2 == null) {
            return a().equals(moxVar.a());
        }
        if (mpkVar != null && mpkVar2 != null) {
            return mpkVar.equals(mpkVar2);
        }
        if (mpkVar != null) {
            return mpkVar.equals(moxVar.b(mpkVar.getDefaultInstanceForType()));
        }
        return b(mpkVar2.getDefaultInstanceForType()).equals(mpkVar2);
    }

    public int hashCode() {
        return 1;
    }
}
