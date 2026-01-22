package defpackage;
/* compiled from: PG */
/* renamed from: iwz  reason: default package */
/* loaded from: classes.dex */
public final class iwz extends Exception {
    public iwz(String str) {
        super(str);
    }

    public iwz(Throwable th) {
        super("Failed to create AudioTrack", th);
    }
}
