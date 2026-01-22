package defpackage;

import java.io.Serializable;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: oev  reason: default package */
/* loaded from: classes.dex */
public abstract class oev implements Serializable, oei, oey {
    public final oei l;

    public oev(oei oeiVar) {
        this.l = oeiVar;
    }

    protected abstract Object b(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oei
    public final void bN(Object obj) {
        while (true) {
            ogl.E(this);
            oev oevVar = this;
            oei oeiVar = oevVar.l;
            ogo.b(oeiVar);
            try {
                obj = oevVar.b(obj);
                if (obj == oeq.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = obr.j(th);
            }
            oevVar.g();
            if (oeiVar instanceof oev) {
                this = oeiVar;
            } else {
                oeiVar.bN(obj);
                return;
            }
        }
    }

    public oei c(Object obj, oei oeiVar) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @Override // defpackage.oey
    public oey d() {
        oei oeiVar = this.l;
        if (oeiVar instanceof oey) {
            return (oey) oeiVar;
        }
        return null;
    }

    public String toString() {
        String name = getClass().getName();
        Objects.toString(name);
        return "Continuation at ".concat(String.valueOf(name));
    }

    @Override // defpackage.oey
    public void bI() {
    }

    protected void g() {
    }
}
