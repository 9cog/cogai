package defpackage;
/* compiled from: PG */
/* renamed from: cll  reason: default package */
/* loaded from: classes.dex */
public enum cll {
    STATE_NOT_AVAILABLE(0),
    AVAILABLE_FOR_DOWNLOAD(1),
    DOWNLOADING(2),
    DOWNLOADED(3);
    
    public final int e;

    cll(int i) {
        this.e = i;
    }
}
