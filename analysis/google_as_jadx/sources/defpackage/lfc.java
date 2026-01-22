package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lfc  reason: default package */
/* loaded from: classes.dex */
public abstract class lfc extends lgw {
    private final int a;

    public lfc(int i) {
        this.a = i;
    }

    public abstract lgy a();

    public abstract Object b(int i);

    @Override // defpackage.lgw, defpackage.lgy
    public final lhz d() {
        if (this.a == ((lmh) a()).c) {
            return a().keySet();
        }
        return new lhc(this);
    }

    @Override // defpackage.lgw
    public final lnq e() {
        return new lfb(this);
    }

    @Override // defpackage.lgy, java.util.Map
    public final Object get(Object obj) {
        Integer num = (Integer) a().get(obj);
        if (num == null) {
            return null;
        }
        return b(num.intValue());
    }

    @Override // java.util.Map
    public final int size() {
        return this.a;
    }

    @Override // defpackage.lgw, defpackage.lgy
    public Object writeReplace() {
        return super.writeReplace();
    }
}
