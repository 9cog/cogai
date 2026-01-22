package defpackage;

import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
/* compiled from: PG */
/* renamed from: enb  reason: default package */
/* loaded from: classes.dex */
public final class enb extends ofb implements ofx {
    int a;
    final /* synthetic */ SettingsFragment b;
    final /* synthetic */ enk c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enb(SettingsFragment settingsFragment, enk enkVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.b = settingsFragment;
        this.c = enkVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.d != 0) {
            return ((enb) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((enb) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.d != 0) {
            oeq oeqVar = oeq.a;
            int i = this.a;
            obr.k(obj);
            if (i == 0) {
                okn aD = this.b.aD();
                this.a = 1;
                if (((olt) aD).y(this) == oeqVar) {
                    return oeqVar;
                }
            }
            ((aen) this.b).a.f = this.c;
            return ocn.a;
        }
        oeq oeqVar2 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            oms omsVar = efh.a;
            SettingsFragment settingsFragment = this.b;
            enk enkVar = this.c;
            old oldVar = efh.i;
            enb enbVar = new enb(settingsFragment, enkVar, null, 1, null);
            this.a = 1;
            if (ogo.u(oldVar, enbVar, this) == oeqVar2) {
                return oeqVar2;
            }
        }
        this.b.aE();
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.d != 0) {
            return new enb(this.b, this.c, oeiVar, 1, null);
        }
        return new enb(this.b, this.c, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enb(SettingsFragment settingsFragment, enk enkVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.d = i;
        this.b = settingsFragment;
        this.c = enkVar;
    }
}
