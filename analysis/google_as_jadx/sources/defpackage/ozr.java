package defpackage;
/* compiled from: PG */
/* renamed from: ozr  reason: default package */
/* loaded from: classes.dex */
final class ozr extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        int i = ozs.a;
        return new char[8192];
    }
}
