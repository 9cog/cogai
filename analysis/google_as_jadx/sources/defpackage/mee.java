package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: mee  reason: default package */
/* loaded from: classes.dex */
final class mee extends mdo {
    private final iht a;
    private final mgu b;

    public mee() {
        throw null;
    }

    @Override // defpackage.mdk
    public final /* synthetic */ mdl a(mdl mdlVar) {
        mgq mgqVar;
        mgt mgtVar;
        mgk mgkVar;
        mdp mdpVar = (mdp) mdlVar;
        this.a.b("Dispatching message %s to %s", mgl.a(this.b.b), mdpVar.c());
        int ordinal = mgl.a(this.b.b).ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    mgu mguVar = this.b;
                    if (mguVar.b == 3) {
                        mgkVar = (mgk) mguVar.c;
                    } else {
                        mgkVar = mgk.a;
                    }
                    return mdpVar.g(mgkVar);
                }
                throw new IllegalStateException(String.format(Locale.US, "Unrecognized message type: %s", mgl.a(this.b.b)));
            }
            mgu mguVar2 = this.b;
            if (mguVar2.b == 2) {
                mgtVar = (mgt) mguVar2.c;
            } else {
                mgtVar = mgt.a;
            }
            return mdpVar.i(mgtVar);
        }
        mgu mguVar3 = this.b;
        if (mguVar3.b == 1) {
            mgqVar = (mgq) mguVar3.c;
        } else {
            mgqVar = mgq.a;
        }
        return mdpVar.h(mgqVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mee) {
            mee meeVar = (mee) obj;
            if (this.a.equals(meeVar.a) && this.b.equals(meeVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        mgu mguVar = this.b;
        String obj = this.a.toString();
        String obj2 = mguVar.toString();
        return "ServerToClientMessageEvent{logger=" + obj + ", message=" + obj2 + "}";
    }

    public mee(iht ihtVar, mgu mguVar) {
        this.a = ihtVar;
        if (mguVar == null) {
            throw new NullPointerException("Null message");
        }
        this.b = mguVar;
    }
}
