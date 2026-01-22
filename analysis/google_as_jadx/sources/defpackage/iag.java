package defpackage;
/* compiled from: PG */
/* renamed from: iag  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iag implements kza {
    public final /* synthetic */ Boolean a;
    private final /* synthetic */ int b;

    public /* synthetic */ iag(Boolean bool, int i) {
        this.b = i;
        this.a = bool;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        boolean z = true;
        if (this.b != 0) {
            if (!((Boolean) obj).booleanValue() || !this.a.booleanValue()) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (!((Boolean) obj).booleanValue() || !this.a.booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
