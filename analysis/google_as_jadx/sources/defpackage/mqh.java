package defpackage;
/* compiled from: PG */
/* renamed from: mqh  reason: default package */
/* loaded from: classes.dex */
public final class mqh extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    public mqh() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final mor a() {
        return new mor(getMessage());
    }
}
