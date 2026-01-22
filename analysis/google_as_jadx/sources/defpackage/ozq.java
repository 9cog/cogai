package defpackage;
/* compiled from: PG */
/* renamed from: ozq  reason: default package */
/* loaded from: classes.dex */
final class ozq extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        int i = ozs.a;
        return new byte[8192];
    }
}
