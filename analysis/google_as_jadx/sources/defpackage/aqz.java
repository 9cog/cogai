package defpackage;
/* compiled from: PG */
/* renamed from: aqz  reason: default package */
/* loaded from: classes.dex */
public final class aqz extends aij {
    public static final aqz c = new aqz();

    private aqz() {
        super(3, 4);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
    }
}
