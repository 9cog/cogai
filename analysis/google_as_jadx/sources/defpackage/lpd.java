package defpackage;
/* compiled from: PG */
/* renamed from: lpd  reason: default package */
/* loaded from: classes.dex */
public enum lpd {
    SMALL(10),
    MEDIUM(20),
    LARGE(50),
    FULL(-1),
    NONE(0);
    
    public final int f;

    lpd(int i) {
        this.f = i;
    }
}
