package defpackage;
/* compiled from: PG */
/* renamed from: bdw  reason: default package */
/* loaded from: classes.dex */
public enum bdw {
    JSON(".json"),
    ZIP(".zip");
    
    public final String c;

    bdw(String str) {
        this.c = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.c;
    }
}
