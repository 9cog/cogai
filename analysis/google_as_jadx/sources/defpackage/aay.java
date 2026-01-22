package defpackage;
/* compiled from: PG */
/* renamed from: aay  reason: default package */
/* loaded from: classes.dex */
public enum aay {
    DESTROYED,
    INITIALIZED,
    CREATED,
    STARTED,
    RESUMED;

    public final boolean a(aay aayVar) {
        ogo.e(aayVar, "state");
        if (compareTo(aayVar) >= 0) {
            return true;
        }
        return false;
    }
}
