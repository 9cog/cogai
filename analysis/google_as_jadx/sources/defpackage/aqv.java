package defpackage;
/* compiled from: PG */
/* renamed from: aqv  reason: default package */
/* loaded from: classes.dex */
public final class aqv extends aij {
    public static final aqv c = new aqv();

    private aqv() {
        super(12, 13);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        ajmVar.g("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
