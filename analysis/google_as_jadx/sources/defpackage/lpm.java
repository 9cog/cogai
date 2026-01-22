package defpackage;
/* compiled from: PG */
/* renamed from: lpm  reason: default package */
/* loaded from: classes.dex */
public enum lpm {
    GENERAL(true),
    BOOLEAN(false),
    CHARACTER(false),
    INTEGRAL(false),
    FLOAT(true);
    
    public final boolean f;

    lpm(boolean z) {
        this.f = z;
    }
}
