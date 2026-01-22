package defpackage;

import android.os.RemoteException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iwo  reason: default package */
/* loaded from: classes.dex */
public final class iwo extends ofb implements ofx {
    int a;
    final /* synthetic */ ofx b;
    private /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwo(ofx ofxVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = ofxVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((iwo) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        try {
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                okh okhVar = (okh) this.c;
                ofx ofxVar = this.b;
                this.a = 1;
                obj = ofxVar.a(okhVar, this);
                if (obj == oeqVar) {
                    return oeqVar;
                }
            }
            return obj;
        } catch (RemoteException e) {
            ((lpe) ((lpe) iwp.a.g()).i(e)).s("Superpacks service was terminated");
            return null;
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        iwo iwoVar = new iwo(this.b, oeiVar);
        iwoVar.c = obj;
        return iwoVar;
    }
}
