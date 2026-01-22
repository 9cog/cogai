package defpackage;
/* compiled from: PG */
/* renamed from: ors  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ors {
    public static final int a = Runtime.getRuntime().availableProcessors();

    public static final String a(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
