package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: elp  reason: default package */
/* loaded from: classes.dex */
public final class elp extends bjp implements elq {
    public okh a;
    public final ftc b;
    private final okd c;

    public elp() {
        super("com.google.android.apps.miphone.aiai.common.settings.service.ISettingsService");
    }

    private final void c(ofx ofxVar) {
        okh okhVar = this.a;
        if (okhVar == null) {
            ogo.h("scope");
            okhVar = null;
        }
        ogl.s(okhVar, this.c, null, ofxVar, 2);
    }

    public final void b(int i, String str, long j, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new emd(this, i, str, j, elnVar, null, 1, null));
    }

    @Override // defpackage.elq
    public final void e(int i, String str, boolean z, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new emb(this, i, str, z, elnVar, null, 1, null));
    }

    @Override // defpackage.elq
    public final void f(int i, String str, int i2, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new emc(this, i, str, i2, elnVar, null, 1, null));
    }

    @Override // defpackage.elq
    public final void g(int i, String str, String str2, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new ema(this, i, str, str2, elnVar, (oei) null, 1));
    }

    @Override // defpackage.elq
    public final void h(int i, String str, List list, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new ema(this, i, str, list, elnVar, (oei) null, 0));
    }

    @Override // defpackage.elq
    public final void i(int i, String str, boolean z, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new emb(this, i, str, z, elnVar, null, 0));
    }

    @Override // defpackage.elq
    public final void j(int i, String str, int i2, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new emc(this, i, str, i2, elnVar, null, 0));
    }

    @Override // defpackage.elq
    public final void k(int i, String str, long j, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new emd(this, i, str, j, elnVar, null, 0));
    }

    @Override // defpackage.elq
    public final void l(int i, String str, String str2, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new ema(this, i, str, str2, elnVar, (oei) null, 2, (byte[]) null));
    }

    @Override // defpackage.elq
    public final void m(int i, String str, List list, eln elnVar) {
        ogo.e(str, "key");
        ogo.e(elnVar, "callback");
        c(new ema(this, i, str, list, elnVar, (oei) null, 3, (byte[]) null));
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        eln elnVar = null;
        switch (i) {
            case 1:
                int readInt = parcel.readInt();
                String readString = parcel.readString();
                boolean f = bjq.f(parcel);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface instanceof eln) {
                        elnVar = (eln) queryLocalInterface;
                    } else {
                        elnVar = new ell(readStrongBinder);
                    }
                }
                bjq.b(parcel);
                i(readInt, readString, f, elnVar);
                break;
            case 2:
                int readInt2 = parcel.readInt();
                String readString2 = parcel.readString();
                boolean f2 = bjq.f(parcel);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface2 instanceof eln) {
                        elnVar = (eln) queryLocalInterface2;
                    } else {
                        elnVar = new ell(readStrongBinder2);
                    }
                }
                bjq.b(parcel);
                e(readInt2, readString2, f2, elnVar);
                break;
            case 3:
                int readInt3 = parcel.readInt();
                String readString3 = parcel.readString();
                int readInt4 = parcel.readInt();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface3 instanceof eln) {
                        elnVar = (eln) queryLocalInterface3;
                    } else {
                        elnVar = new ell(readStrongBinder3);
                    }
                }
                bjq.b(parcel);
                j(readInt3, readString3, readInt4, elnVar);
                break;
            case 4:
                int readInt5 = parcel.readInt();
                String readString4 = parcel.readString();
                int readInt6 = parcel.readInt();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface4 instanceof eln) {
                        elnVar = (eln) queryLocalInterface4;
                    } else {
                        elnVar = new ell(readStrongBinder4);
                    }
                }
                bjq.b(parcel);
                f(readInt5, readString4, readInt6, elnVar);
                break;
            case Barcode.PRODUCT /* 5 */:
                int readInt7 = parcel.readInt();
                String readString5 = parcel.readString();
                long readLong = parcel.readLong();
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface5 instanceof eln) {
                        elnVar = (eln) queryLocalInterface5;
                    } else {
                        elnVar = new ell(readStrongBinder5);
                    }
                }
                eln elnVar2 = elnVar;
                bjq.b(parcel);
                k(readInt7, readString5, readLong, elnVar2);
                break;
            case Barcode.SMS /* 6 */:
                int readInt8 = parcel.readInt();
                String readString6 = parcel.readString();
                long readLong2 = parcel.readLong();
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface6 instanceof eln) {
                        elnVar = (eln) queryLocalInterface6;
                    } else {
                        elnVar = new ell(readStrongBinder6);
                    }
                }
                eln elnVar3 = elnVar;
                bjq.b(parcel);
                b(readInt8, readString6, readLong2, elnVar3);
                break;
            case Barcode.TEXT /* 7 */:
                int readInt9 = parcel.readInt();
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface7 instanceof eln) {
                        elnVar = (eln) queryLocalInterface7;
                    } else {
                        elnVar = new ell(readStrongBinder7);
                    }
                }
                bjq.b(parcel);
                l(readInt9, readString7, readString8, elnVar);
                break;
            case 8:
                int readInt10 = parcel.readInt();
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface8 instanceof eln) {
                        elnVar = (eln) queryLocalInterface8;
                    } else {
                        elnVar = new ell(readStrongBinder8);
                    }
                }
                bjq.b(parcel);
                g(readInt10, readString9, readString10, elnVar);
                break;
            case Barcode.WIFI /* 9 */:
                int readInt11 = parcel.readInt();
                String readString11 = parcel.readString();
                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface9 instanceof eln) {
                        elnVar = (eln) queryLocalInterface9;
                    } else {
                        elnVar = new ell(readStrongBinder9);
                    }
                }
                bjq.b(parcel);
                m(readInt11, readString11, createStringArrayList, elnVar);
                break;
            case Barcode.GEO /* 10 */:
                int readInt12 = parcel.readInt();
                String readString12 = parcel.readString();
                ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
                    if (queryLocalInterface10 instanceof eln) {
                        elnVar = (eln) queryLocalInterface10;
                    } else {
                        elnVar = new ell(readStrongBinder10);
                    }
                }
                bjq.b(parcel);
                h(readInt12, readString12, createStringArrayList2, elnVar);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public elp(ftc ftcVar, Executor executor) {
        this();
        this.b = ftcVar;
        this.c = okl.p(executor);
    }
}
