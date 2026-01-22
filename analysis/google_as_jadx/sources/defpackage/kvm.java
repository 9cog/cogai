package defpackage;
/* compiled from: PG */
/* renamed from: kvm  reason: default package */
/* loaded from: classes.dex */
final class kvm extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        jxe.b();
        nvp nvpVar = new nvp((byte[]) null);
        Thread currentThread = Thread.currentThread();
        synchronized (kvr.a) {
            kvr.a.put(currentThread, nvpVar);
        }
        return nvpVar;
    }
}
