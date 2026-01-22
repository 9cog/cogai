package defpackage;
/* compiled from: PG */
/* renamed from: nki  reason: default package */
/* loaded from: classes.dex */
public final class nki extends RuntimeException {
    private static final long serialVersionUID = 1950934672280720624L;
    public final nkf a;
    public final niy b;

    public nki(nkf nkfVar) {
        this(nkfVar, null);
    }

    public nki(nkf nkfVar, niy niyVar) {
        this(nkfVar, niyVar, true);
    }

    public nki(nkf nkfVar, niy niyVar, boolean z) {
        super(nkf.g(nkfVar), nkfVar.p, true, z);
        this.a = nkfVar;
        this.b = niyVar;
    }
}
