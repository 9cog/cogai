package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: aar  reason: default package */
/* loaded from: classes.dex */
public final class aar implements aba {
    private final aaq a;
    private final aba b;

    public aar(aaq aaqVar, aba abaVar) {
        ogo.e(aaqVar, "defaultLifecycleObserver");
        this.a = aaqVar;
        this.b = abaVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        switch (aaxVar.ordinal()) {
            case 0:
                this.a.b();
                break;
            case 1:
                this.a.e();
                break;
            case 2:
                this.a.a(abcVar);
                break;
            case 3:
                this.a.d();
                break;
            case 4:
                this.a.f();
                break;
            case Barcode.PRODUCT /* 5 */:
                this.a.c();
                break;
            case Barcode.SMS /* 6 */:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        aba abaVar = this.b;
        if (abaVar != null) {
            abaVar.a(abcVar, aaxVar);
        }
    }
}
