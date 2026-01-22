package defpackage;
/* compiled from: PG */
/* renamed from: cqq  reason: default package */
/* loaded from: classes.dex */
public final class cqq implements cqm {
    private static final lph a = flc.a;
    private final crk b;

    public cqq(crk crkVar) {
        this.b = crkVar;
    }

    @Override // defpackage.cqm
    public final synchronized cqn a() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationRunnerImpl", "startSession", 23, "TextPunctuationRunnerImpl.java")).s("startSession(): initializing");
        lph lphVar = dwy.a;
        return new cqw(this.b, dwh.a, new cqp());
    }
}
