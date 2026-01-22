package defpackage;
/* compiled from: PG */
/* renamed from: mci  reason: default package */
/* loaded from: classes.dex */
public final class mci extends mcg {
    public final mcu a = new mcu(mcu.a, false);

    public final void a(String str, mcg mcgVar) {
        this.a.put(str, mcgVar);
    }

    public final void b(String str, String str2) {
        mcg mckVar;
        if (str2 == null) {
            mckVar = mch.a;
        } else {
            mckVar = new mck(str2);
        }
        a(str, mckVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof mci) && ((mci) obj).a.equals(this.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
