package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ivz  reason: default package */
/* loaded from: classes.dex */
public final class ivz extends bjp implements iwa {
    final /* synthetic */ iws a;

    public ivz() {
        super("com.google.android.libraries.micore.superpacks.service.ISuperpacksService");
    }

    @Override // defpackage.iwa
    public final inv e(String str) {
        return this.a.e(str);
    }

    @Override // defpackage.iwa
    public final inv f(String str, String str2) {
        return this.a.f(str, str2);
    }

    @Override // defpackage.iwa
    public final void g(iwd iwdVar) {
        this.a.b.register(iwdVar);
    }

    @Override // defpackage.iwa
    public final void h(String str) {
        this.a.h(str);
    }

    @Override // defpackage.iwa
    public final void i(String str, String str2) {
        this.a.i(str, str2);
    }

    @Override // defpackage.iwa
    public final void j(inc incVar, imd imdVar, ivu ivuVar) {
        this.a.j(incVar, imdVar, ivuVar);
    }

    @Override // defpackage.iwa
    public final void k(List list, ivx ivxVar) {
        this.a.k(list, ivxVar);
    }

    @Override // defpackage.iwa
    public final void l(iwd iwdVar) {
        this.a.b.unregister(iwdVar);
    }

    @Override // defpackage.iwa
    public final void m(String str, ikz ikzVar) {
        this.a.l(str, ikzVar);
    }

    @Override // defpackage.iwa
    public final void n(String str, int i) {
        this.a.m(str, i);
    }

    @Override // defpackage.iwa
    public final void o(String str, long j) {
        this.a.n(str, j);
    }

    @Override // defpackage.iwa
    public final void p(String str, ijf ijfVar, iwg iwgVar) {
        this.a.o(str, ijfVar, iwgVar);
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        iwd iwdVar = null;
        ivx ivxVar = null;
        iwg iwgVar = null;
        ivu ivuVar = null;
        iwd iwdVar2 = null;
        switch (i) {
            case 1:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.libraries.micore.superpacks.service.ISuperpacksServiceListener");
                    if (queryLocalInterface instanceof iwd) {
                        iwdVar = (iwd) queryLocalInterface;
                    } else {
                        iwdVar = new iwb(readStrongBinder);
                    }
                }
                bjq.b(parcel);
                g(iwdVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.libraries.micore.superpacks.service.ISuperpacksServiceListener");
                    if (queryLocalInterface2 instanceof iwd) {
                        iwdVar2 = (iwd) queryLocalInterface2;
                    } else {
                        iwdVar2 = new iwb(readStrongBinder2);
                    }
                }
                bjq.b(parcel);
                l(iwdVar2);
                parcel2.writeNoException();
                return true;
            case 3:
                String readString = parcel.readString();
                long readLong = parcel.readLong();
                bjq.b(parcel);
                o(readString, readLong);
                parcel2.writeNoException();
                return true;
            case 4:
                String readString2 = parcel.readString();
                int readInt = parcel.readInt();
                bjq.b(parcel);
                n(readString2, readInt);
                parcel2.writeNoException();
                return true;
            case Barcode.PRODUCT /* 5 */:
                bjq.b(parcel);
                m(parcel.readString(), (ikz) bjq.a(parcel, ikz.CREATOR));
                parcel2.writeNoException();
                return true;
            case Barcode.SMS /* 6 */:
                inc incVar = (inc) bjq.a(parcel, inc.CREATOR);
                imd imdVar = (imd) bjq.a(parcel, imd.CREATOR);
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.libraries.micore.superpacks.service.IRegisterManifestCallback");
                    if (queryLocalInterface3 instanceof ivu) {
                        ivuVar = (ivu) queryLocalInterface3;
                    } else {
                        ivuVar = new ivs(readStrongBinder3);
                    }
                }
                bjq.b(parcel);
                j(incVar, imdVar, ivuVar);
                parcel2.writeNoException();
                return true;
            case Barcode.TEXT /* 7 */:
                String readString3 = parcel.readString();
                ijf ijfVar = (ijf) bjq.a(parcel, ijf.CREATOR);
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.libraries.micore.superpacks.service.ISyncCallback");
                    if (queryLocalInterface4 instanceof iwg) {
                        iwgVar = (iwg) queryLocalInterface4;
                    } else {
                        iwgVar = new iwe(readStrongBinder4);
                    }
                }
                bjq.b(parcel);
                p(readString3, ijfVar, iwgVar);
                parcel2.writeNoException();
                return true;
            case 8:
                String readString4 = parcel.readString();
                bjq.b(parcel);
                Map g = this.a.g(readString4);
                parcel2.writeNoException();
                parcel2.writeMap(g);
                return true;
            case Barcode.WIFI /* 9 */:
                String readString5 = parcel.readString();
                bjq.b(parcel);
                inv e = e(readString5);
                parcel2.writeNoException();
                bjq.d(parcel2, e);
                return true;
            case Barcode.GEO /* 10 */:
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                bjq.b(parcel);
                inv f = f(readString6, readString7);
                parcel2.writeNoException();
                bjq.d(parcel2, f);
                return true;
            case Barcode.CALENDAR_EVENT /* 11 */:
                String readString8 = parcel.readString();
                bjq.b(parcel);
                h(readString8);
                parcel2.writeNoException();
                return true;
            case Barcode.DRIVER_LICENSE /* 12 */:
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                bjq.b(parcel);
                i(readString9, readString10);
                parcel2.writeNoException();
                return true;
            case Barcode.BOARDING_PASS /* 13 */:
                ArrayList readArrayList = parcel.readArrayList(bjq.a);
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.libraries.micore.superpacks.service.IReleaseCallback");
                    if (queryLocalInterface5 instanceof ivx) {
                        ivxVar = (ivx) queryLocalInterface5;
                    } else {
                        ivxVar = new ivv(readStrongBinder5);
                    }
                }
                bjq.b(parcel);
                k(readArrayList, ivxVar);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ivz(iws iwsVar) {
        super("com.google.android.libraries.micore.superpacks.service.ISuperpacksService");
        this.a = iwsVar;
    }
}
