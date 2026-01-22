package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: byd  reason: default package */
/* loaded from: classes.dex */
public final class byd extends ogp implements oft {
    final /* synthetic */ boa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byd(boa boaVar) {
        super(1);
        this.a = boaVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        boa boaVar = (boa) obj;
        ogo.e(boaVar, "suggestion");
        return Boolean.valueOf(ogo.i(this.a.b.a, boaVar.b.a));
    }
}
