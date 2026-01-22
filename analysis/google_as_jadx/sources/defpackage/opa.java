package defpackage;
/* compiled from: PG */
/* renamed from: opa  reason: default package */
/* loaded from: classes.dex */
public final class opa {
    public static final orr a = new orr("NO_VALUE");

    public static final Object a(Object[] objArr, long j) {
        return objArr[((int) j) & (objArr.length - 1)];
    }

    public static final void b(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }
}
