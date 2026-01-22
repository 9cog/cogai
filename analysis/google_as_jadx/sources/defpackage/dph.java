package defpackage;

import android.app.Application;
import android.content.Context;
import android.provider.Settings;
import android.view.autofill.AutofillValue;
import j$.time.Instant;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: dph */
/* loaded from: classes.dex */
public final class dph {
    public /* synthetic */ dph() {
    }

    public static final void a(Runnable runnable) {
        lph lphVar = dwy.a;
        dwy.c(runnable, dvl.a, "chronicle");
    }

    public static boolean b(Context context) {
        if (Settings.Global.getInt(((Context) Objects.requireNonNull(context)).getContentResolver(), "repair_mode_active", 0) <= 0) {
            return false;
        }
        return true;
    }

    public static boolean c() {
        return Application.getProcessName().equals("com.google.android.as:captions");
    }

    public static boolean d() {
        return Application.getProcessName().equals("com.google.android.as");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String e(lsf lsfVar) {
        int i;
        String str;
        lse lseVar = lse.a;
        double d = lsfVar.a;
        double cos = Math.cos(d);
        double d2 = lsfVar.b;
        lsg lsgVar = new lsg(Math.cos(d2) * cos, cos * Math.sin(d2), Math.sin(d));
        lsn[] lsnVarArr = lso.a;
        double d3 = lsgVar.a;
        double d4 = lsgVar.b;
        double d5 = lsgVar.c;
        double abs = Math.abs(d3);
        double abs2 = Math.abs(d4);
        int i2 = (abs > abs2 ? 1 : (abs == abs2 ? 0 : -1));
        double abs3 = Math.abs(d5);
        if (i2 > 0) {
            if (abs > abs3) {
                if (d3 < 0.0d) {
                    i = 3;
                } else {
                    i = 0;
                }
            }
            if (d5 >= 0.0d) {
                i = 5;
            } else {
                i = 2;
            }
        } else {
            if (abs2 > abs3) {
                if (d4 < 0.0d) {
                    i = 4;
                } else {
                    i = 1;
                }
            }
            if (d5 >= 0.0d) {
            }
        }
        lsn lsnVar = lso.a[i];
        int b = lso.b(lso.a(lsnVar.a(lsgVar.a, lsgVar.b, lsgVar.c)));
        int b2 = lso.b(lso.a(lsnVar.b(lsgVar.a, lsgVar.b, lsgVar.c)));
        int i3 = i & 1;
        long j = i << 28;
        for (int i4 = 7; i4 >= 4; i4--) {
            int a = lse.a(b, b2, i4, i3);
            j = lse.d(j, i4, a);
            i3 = lse.b(a);
        }
        long j2 = 0;
        for (int i5 = 3; i5 >= 0; i5--) {
            int a2 = lse.a(b, b2, i5, i3);
            j2 = lse.d(j2, i5, a2);
            i3 = lse.b(a2);
        }
        long j3 = (j << 32) + j2;
        long j4 = new lse(j3 + j3 + 1).d;
        long c = lse.c(16);
        long j5 = new lse((j4 & (-c)) | c).d;
        if (j5 == lse.a.d) {
            str = "X";
        } else {
            String s = knj.s(Long.toHexString(j5));
            hgz.at(s);
            if (s.length() < 16) {
                StringBuilder sb = new StringBuilder(16);
                for (int length = s.length(); length < 16; length++) {
                    sb.append('0');
                }
                sb.append(s);
                s = sb.toString();
            }
            kyt kytVar = lse.c;
            int length2 = s.length();
            while (true) {
                length2--;
                if (length2 >= 0) {
                    if (!kytVar.b(s.charAt(length2))) {
                        str = s.subSequence(0, length2 + 1).toString();
                        break;
                    }
                } else {
                    str = "";
                    break;
                }
            }
        }
        ogo.d(str, "toToken(...)");
        ogo.e(str, "query");
        return "https://supermario.corp.google.com/s2viewer?q=".concat(String.valueOf(str));
    }

    public static /* synthetic */ Object f(okn oknVar, ofx ofxVar, oei oeiVar) {
        return ogo.u(oeiVar.e(), new eft(ofxVar, oknVar, null), oeiVar);
    }

    public static final edq g(ekz ekzVar, edn ednVar, edk edkVar) {
        ogo.e(ekzVar, "settingsReader");
        ogo.e(edkVar, "merger");
        final edq edqVar = new edq(ekzVar, ednVar, edkVar);
        edqVar.f();
        edqVar.a.c().a(new edp(edqVar));
        edqVar.b.g(new hel() { // from class: edo
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                edq.this.d();
            }
        });
        return edqVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x004d, code lost:
        if (r9 != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008f, code lost:
        if (r7 != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object h(eum eumVar, oft oftVar, oei oeiVar) {
        eul eulVar;
        int i;
        Object o;
        if (oeiVar instanceof eul) {
            eulVar = (eul) oeiVar;
            int i2 = eulVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eulVar.b = i2 - Integer.MIN_VALUE;
                Object obj = eulVar.a;
                oeq oeqVar = oeq.a;
                i = eulVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eumVar = eulVar.c;
                    oftVar = eulVar.e;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    eulVar.e = (esg) oftVar;
                    eulVar.c = (euq) eumVar;
                    eulVar.b = 1;
                    obj = eumVar.b(eulVar);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (((Boolean) oftVar.a(obj2)).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                eulVar.e = null;
                eulVar.c = null;
                eulVar.b = 2;
                euq euqVar = (euq) eumVar;
                o = wl.o(euqVar.a, false, true, new euo(euqVar, arrayList), eulVar);
                if (o != oeq.a) {
                    o = ocn.a;
                }
            }
        }
        eulVar = new eul(eumVar, oeiVar);
        Object obj3 = eulVar.a;
        oeq oeqVar2 = oeq.a;
        i = eulVar.b;
        if (i == 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r9.hasNext()) {
        }
        eulVar.e = null;
        eulVar.c = null;
        eulVar.b = 2;
        euq euqVar2 = (euq) eumVar;
        o = wl.o(euqVar2.a, false, true, new euo(euqVar2, arrayList2), eulVar);
        if (o != oeq.a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x004d, code lost:
        if (r9 != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008f, code lost:
        if (r7 != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object i(euc eucVar, oft oftVar, oei oeiVar) {
        eua euaVar;
        int i;
        Object o;
        if (oeiVar instanceof eua) {
            euaVar = (eua) oeiVar;
            int i2 = euaVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                euaVar.b = i2 - Integer.MIN_VALUE;
                Object obj = euaVar.a;
                oeq oeqVar = oeq.a;
                i = euaVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    oftVar = euaVar.e;
                    eucVar = euaVar.c;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    euaVar.c = (euj) eucVar;
                    euaVar.e = (esj) oftVar;
                    euaVar.b = 1;
                    obj = eucVar.b(euaVar);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (((Boolean) oftVar.a(obj2)).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                euaVar.c = null;
                euaVar.e = null;
                euaVar.b = 2;
                euj eujVar = (euj) eucVar;
                o = wl.o(eujVar.a, false, true, new euh(eujVar, arrayList, 1), euaVar);
                if (o != oeq.a) {
                    o = ocn.a;
                }
            }
        }
        euaVar = new eua(eucVar, oeiVar);
        Object obj3 = euaVar.a;
        oeq oeqVar2 = oeq.a;
        i = euaVar.b;
        if (i == 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r9.hasNext()) {
        }
        euaVar.c = null;
        euaVar.e = null;
        euaVar.b = 2;
        euj eujVar2 = (euj) eucVar;
        o = wl.o(eujVar2.a, false, true, new euh(eujVar2, arrayList2, 1), euaVar);
        if (o != oeq.a) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006f A[PHI: r10 
      PHI: (r10v6 java.lang.Object) = (r10v5 java.lang.Object), (r10v1 java.lang.Object) binds: [B:46:0x006c, B:37:0x0027] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object j(euc eucVar, List list, int i, oei oeiVar) {
        eub eubVar;
        Object obj;
        oeq oeqVar;
        int i2;
        if (oeiVar instanceof eub) {
            eubVar = (eub) oeiVar;
            int i3 = eubVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eubVar.c = i3 - Integer.MIN_VALUE;
                obj = eubVar.b;
                oeqVar = oeq.a;
                i2 = eubVar.c;
                if (i2 == 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            obr.k(obj);
                            return obj;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = eubVar.a;
                    eucVar = eubVar.d;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    euj eujVar = (euj) eucVar;
                    eubVar.d = eujVar;
                    eubVar.a = i;
                    eubVar.c = 1;
                    Object o = wl.o(eujVar.a, false, true, new euh(eujVar, list, 0), eubVar);
                    if (o != oeq.a) {
                        o = ocn.a;
                    }
                    if (o == oeqVar) {
                        return oeqVar;
                    }
                }
                eubVar.d = null;
                eubVar.c = 2;
                obj = wl.o(((euj) eucVar).a, false, true, new euf(i), eubVar);
                if (obj != oeqVar) {
                    return oeqVar;
                }
                return obj;
            }
        }
        eubVar = new eub(eucVar, oeiVar);
        obj = eubVar.b;
        oeqVar = oeq.a;
        i2 = eubVar.c;
        if (i2 == 0) {
        }
        eubVar.d = null;
        eubVar.c = 2;
        obj = wl.o(((euj) eucVar).a, false, true, new euf(i), eubVar);
        if (obj != oeqVar) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x004d, code lost:
        if (r9 != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008f, code lost:
        if (r7 != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object k(etu etuVar, oft oftVar, oei oeiVar) {
        ett ettVar;
        int i;
        Object o;
        if (oeiVar instanceof ett) {
            ettVar = (ett) oeiVar;
            int i2 = ettVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ettVar.b = i2 - Integer.MIN_VALUE;
                Object obj = ettVar.a;
                oeq oeqVar = oeq.a;
                i = ettVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    etuVar = ettVar.c;
                    oftVar = ettVar.e;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    ettVar.e = (esj) oftVar;
                    ettVar.c = (ety) etuVar;
                    ettVar.b = 1;
                    obj = etuVar.b(ettVar);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (((Boolean) oftVar.a(obj2)).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                ettVar.e = null;
                ettVar.c = null;
                ettVar.b = 2;
                ety etyVar = (ety) etuVar;
                o = wl.o(etyVar.a, false, true, new etw(etyVar, arrayList), ettVar);
                if (o != oeq.a) {
                    o = ocn.a;
                }
            }
        }
        ettVar = new ett(etuVar, oeiVar);
        Object obj3 = ettVar.a;
        oeq oeqVar2 = oeq.a;
        i = ettVar.b;
        if (i == 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r9.hasNext()) {
        }
        ettVar.e = null;
        ettVar.c = null;
        ettVar.b = 2;
        ety etyVar2 = (ety) etuVar;
        o = wl.o(etyVar2.a, false, true, new etw(etyVar2, arrayList2), ettVar);
        if (o != oeq.a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x004d, code lost:
        if (r9 != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008f, code lost:
        if (r7 != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object l(etn etnVar, oft oftVar, oei oeiVar) {
        etm etmVar;
        int i;
        Object o;
        if (oeiVar instanceof etm) {
            etmVar = (etm) oeiVar;
            int i2 = etmVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                etmVar.b = i2 - Integer.MIN_VALUE;
                Object obj = etmVar.a;
                oeq oeqVar = oeq.a;
                i = etmVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    etnVar = etmVar.c;
                    oftVar = etmVar.e;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    etmVar.e = (esg) oftVar;
                    etmVar.c = (etr) etnVar;
                    etmVar.b = 1;
                    obj = etnVar.b(etmVar);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (((Boolean) oftVar.a(obj2)).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                etmVar.e = null;
                etmVar.c = null;
                etmVar.b = 2;
                etr etrVar = (etr) etnVar;
                o = wl.o(etrVar.a, false, true, new etp(etrVar, arrayList), etmVar);
                if (o != oeq.a) {
                    o = ocn.a;
                }
            }
        }
        etmVar = new etm(etnVar, oeiVar);
        Object obj3 = etmVar.a;
        oeq oeqVar2 = oeq.a;
        i = etmVar.b;
        if (i == 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r9.hasNext()) {
        }
        etmVar.e = null;
        etmVar.c = null;
        etmVar.b = 2;
        etr etrVar2 = (etr) etnVar;
        o = wl.o(etrVar2.a, false, true, new etp(etrVar2, arrayList2), etmVar);
        if (o != oeq.a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x004d, code lost:
        if (r9 != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008f, code lost:
        if (r7 != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object m(etg etgVar, oft oftVar, oei oeiVar) {
        etf etfVar;
        int i;
        Object o;
        if (oeiVar instanceof etf) {
            etfVar = (etf) oeiVar;
            int i2 = etfVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                etfVar.b = i2 - Integer.MIN_VALUE;
                Object obj = etfVar.a;
                oeq oeqVar = oeq.a;
                i = etfVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    etgVar = etfVar.c;
                    oftVar = etfVar.e;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    etfVar.e = (esg) oftVar;
                    etfVar.c = (etk) etgVar;
                    etfVar.b = 1;
                    obj = etgVar.b(etfVar);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (((Boolean) oftVar.a(obj2)).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                etfVar.e = null;
                etfVar.c = null;
                etfVar.b = 2;
                etk etkVar = (etk) etgVar;
                o = wl.o(etkVar.a, false, true, new eti(etkVar, arrayList), etfVar);
                if (o != oeq.a) {
                    o = ocn.a;
                }
            }
        }
        etfVar = new etf(etgVar, oeiVar);
        Object obj3 = etfVar.a;
        oeq oeqVar2 = oeq.a;
        i = etfVar.b;
        if (i == 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r9.hasNext()) {
        }
        etfVar.e = null;
        etfVar.c = null;
        etfVar.b = 2;
        etk etkVar2 = (etk) etgVar;
        o = wl.o(etkVar2.a, false, true, new eti(etkVar2, arrayList2), etfVar);
        if (o != oeq.a) {
        }
    }

    public static String n(AutofillValue autofillValue, int i) {
        if (autofillValue != null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return "";
                        }
                        return Long.toString(autofillValue.getDateValue());
                    }
                    return Integer.toString(autofillValue.getListValue());
                }
                return Boolean.toString(autofillValue.getToggleValue());
            }
            return autofillValue.getTextValue().toString();
        }
        return "";
    }

    public dph(String str, String str2, String str3, String str4, String str5, Instant instant) {
        ogo.e(str, "eventId");
        ogo.e(str2, "packageName");
        ogo.e(str3, "dataSource");
        ogo.e(str4, "userActivity");
        ogo.e(str5, "isNew");
        ogo.e(instant, "timestamp");
    }
}
