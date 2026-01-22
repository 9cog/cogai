package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: PG */
/* renamed from: elm  reason: default package */
/* loaded from: classes.dex */
public final class elm extends bjp implements eln {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map e;

    public elm() {
        super("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
    }

    private final ojt k(String str) {
        if (this.a.containsKey(str)) {
            return (ojt) this.a.get(str);
        }
        if (this.b.containsKey(str)) {
            return (ojt) this.b.get(str);
        }
        if (this.c.containsKey(str)) {
            return (ojt) this.c.get(str);
        }
        if (this.d.containsKey(str)) {
            return (ojt) this.d.get(str);
        }
        if (!this.e.containsKey(str)) {
            return null;
        }
        return (ojt) this.e.get(str);
    }

    public final Object b(String[] strArr, oei oeiVar) {
        ArrayList arrayList = new ArrayList(1);
        String str = strArr[0];
        ojt k = k(str);
        if (k != null) {
            arrayList.add(k);
            return ogl.u(arrayList, oeiVar);
        }
        throw new NoSuchElementException(a.am(str, "No value with key ", " was requested. Did you forget to pass it in constructor keys?"));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, oei oeiVar) {
        ely elyVar;
        int i;
        if (oeiVar instanceof ely) {
            elyVar = (ely) oeiVar;
            int i2 = elyVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                elyVar.b = i2 - Integer.MIN_VALUE;
                Object obj = elyVar.a;
                oeq oeqVar = oeq.a;
                i = elyVar.b;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    ojt ojtVar = (ojt) this.a.get(str);
                    if (ojtVar != null) {
                        elyVar.b = 1;
                        obj = ojtVar.y(elyVar);
                        if (obj == oeqVar) {
                            return oeqVar;
                        }
                    } else {
                        throw new NoSuchElementException(a.am(str, "No boolean with key ", " was requested. Did you forget to pass booleanKeys in constructor?"));
                    }
                }
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            }
        }
        elyVar = new ely(this, oeiVar);
        Object obj2 = elyVar.a;
        oeq oeqVar2 = oeq.a;
        i = elyVar.b;
        if (i == 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        bool2.booleanValue();
        return bool2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, oei oeiVar) {
        elz elzVar;
        int i;
        if (oeiVar instanceof elz) {
            elzVar = (elz) oeiVar;
            int i2 = elzVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                elzVar.b = i2 - Integer.MIN_VALUE;
                Object obj = elzVar.a;
                oeq oeqVar = oeq.a;
                i = elzVar.b;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    ojt ojtVar = (ojt) this.b.get(str);
                    if (ojtVar != null) {
                        elzVar.b = 1;
                        obj = ojtVar.y(elzVar);
                        if (obj == oeqVar) {
                            return oeqVar;
                        }
                    } else {
                        throw new NoSuchElementException(a.am(str, "No int with key ", " was requested. Did you forget to pass intKeys in constructor?"));
                    }
                }
                return new Integer(((Number) obj).intValue());
            }
        }
        elzVar = new elz(this, oeiVar);
        Object obj2 = elzVar.a;
        oeq oeqVar2 = oeq.a;
        i = elzVar.b;
        if (i == 0) {
        }
        return new Integer(((Number) obj2).intValue());
    }

    @Override // defpackage.eln
    public final void e(int i, String str, boolean z) {
        ojt ojtVar = (ojt) this.a.get(str);
        if (ojtVar != null) {
            ojtVar.O(Boolean.valueOf(z));
        }
    }

    @Override // defpackage.eln
    public final void f(int i, String str, String str2, String str3) {
        ojt k = k(str);
        if (k != null) {
            k.c(new RemoteException(a.ap(str3, str2, " - ")));
        }
    }

    @Override // defpackage.eln
    public final void g(int i, String str, int i2) {
        ojt ojtVar = (ojt) this.b.get(str);
        if (ojtVar != null) {
            ojtVar.O(Integer.valueOf(i2));
        }
    }

    @Override // defpackage.eln
    public final void h(int i, String str, long j) {
        ojt ojtVar = (ojt) this.c.get(str);
        if (ojtVar != null) {
            ojtVar.O(Long.valueOf(j));
        }
    }

    @Override // defpackage.eln
    public final void i(int i, String str, String str2) {
        ojt ojtVar = (ojt) this.d.get(str);
        if (ojtVar != null) {
            ojtVar.O(str2);
        }
    }

    @Override // defpackage.eln
    public final void j(int i, String str, List list) {
        Set set;
        ojt ojtVar = (ojt) this.e.get(str);
        if (ojtVar != null) {
            if (list != null) {
                set = obr.ax(list);
            } else {
                set = null;
            }
            ojtVar.O(set);
        }
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                int readInt = parcel.readInt();
                String readString = parcel.readString();
                boolean f = bjq.f(parcel);
                bjq.b(parcel);
                e(readInt, readString, f);
                break;
            case 2:
                int readInt2 = parcel.readInt();
                String readString2 = parcel.readString();
                int readInt3 = parcel.readInt();
                bjq.b(parcel);
                g(readInt2, readString2, readInt3);
                break;
            case 3:
                int readInt4 = parcel.readInt();
                String readString3 = parcel.readString();
                long readLong = parcel.readLong();
                bjq.b(parcel);
                h(readInt4, readString3, readLong);
                break;
            case 4:
                int readInt5 = parcel.readInt();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                bjq.b(parcel);
                i(readInt5, readString4, readString5);
                break;
            case Barcode.PRODUCT /* 5 */:
                int readInt6 = parcel.readInt();
                String readString6 = parcel.readString();
                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                bjq.b(parcel);
                j(readInt6, readString6, createStringArrayList);
                break;
            case Barcode.SMS /* 6 */:
                int readInt7 = parcel.readInt();
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                bjq.b(parcel);
                f(readInt7, readString7, readString8, readString9);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ elm(Set set, Set set2, Set set3, Set set4, Set set5, int i) {
        super("com.google.android.apps.miphone.aiai.common.settings.service.ISettingCallback");
        set = (i & 1) != 0 ? ode.a : set;
        set2 = (i & 2) != 0 ? ode.a : set2;
        set3 = (i & 4) != 0 ? ode.a : set3;
        set4 = (i & 8) != 0 ? ode.a : set4;
        set5 = (i & 16) != 0 ? ode.a : set5;
        ogo.e(set, "booleanKeys");
        ogo.e(set2, "intKeys");
        ogo.e(set3, "longKeys");
        ogo.e(set4, "stringKeys");
        ogo.e(set5, "stringSetKeys");
        ArrayList arrayList = new ArrayList(obr.aC(set));
        for (String str : set) {
            arrayList.add(new ocb(str, new ojt()));
        }
        this.a = obr.F(arrayList);
        ArrayList arrayList2 = new ArrayList(obr.aC(set2));
        for (String str2 : set2) {
            arrayList2.add(new ocb(str2, new ojt()));
        }
        this.b = obr.F(arrayList2);
        ArrayList arrayList3 = new ArrayList(obr.aC(set3));
        for (String str3 : set3) {
            arrayList3.add(new ocb(str3, new ojt()));
        }
        this.c = obr.F(arrayList3);
        ArrayList arrayList4 = new ArrayList(obr.aC(set4));
        for (String str4 : set4) {
            arrayList4.add(new ocb(str4, new ojt()));
        }
        this.d = obr.F(arrayList4);
        ArrayList arrayList5 = new ArrayList(obr.aC(set5));
        for (String str5 : set5) {
            arrayList5.add(new ocb(str5, new ojt()));
        }
        this.e = obr.F(arrayList5);
    }
}
