package defpackage;
/* compiled from: PG */
/* renamed from: olx  reason: default package */
/* loaded from: classes.dex */
public abstract class olx extends okd {
    /* JADX INFO: Access modifiers changed from: protected */
    public final String e() {
        olx olxVar;
        okd okdVar = oks.a;
        olx olxVar2 = orl.a;
        if (this == olxVar2) {
            return "Dispatchers.Main";
        }
        try {
            olxVar = olxVar2.h();
        } catch (UnsupportedOperationException unused) {
            olxVar = null;
        }
        if (this != olxVar) {
            return null;
        }
        return "Dispatchers.Main.immediate";
    }

    public abstract olx h();

    @Override // defpackage.okd
    public String toString() {
        String e = e();
        if (e == null) {
            String a = okl.a(this);
            String b = okl.b(this);
            return a + "@" + b;
        }
        return e;
    }
}
