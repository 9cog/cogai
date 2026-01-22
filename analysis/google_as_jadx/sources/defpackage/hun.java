package defpackage;
/* compiled from: PG */
/* renamed from: hun  reason: default package */
/* loaded from: classes.dex */
public enum hun implements mob {
    DOWNLOAD_ONLY_ON_WIFI(0),
    DOWNLOAD_ON_ANY_NETWORK(1),
    DOWNLOAD_FIRST_ON_WIFI_THEN_ON_ANY_NETWORK(2);
    
    public final int d;

    hun(int i) {
        this.d = i;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.d);
    }
}
