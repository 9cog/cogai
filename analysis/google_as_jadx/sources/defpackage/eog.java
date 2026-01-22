package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: eog  reason: default package */
/* loaded from: classes.dex */
public final class eog implements eob {
    private static final Pattern b = Pattern.compile("langpack-domain_([^_]*)_([0-9]+)_zipfile__([0-9]+)");
    public final hdy a;
    private final eoj c;
    private final HashMap d;
    private final obx e;

    public eog(hdy hdyVar, eoj eojVar) {
        ogo.e(hdyVar, "configReader");
        this.a = hdyVar;
        this.c = eojVar;
        this.d = new HashMap();
        this.e = new ocf(new eoc(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(eog eogVar, String str, String str2, oei oeiVar) {
        eod eodVar;
        int i;
        String str3;
        Object obj;
        if (oeiVar instanceof eod) {
            eodVar = (eod) oeiVar;
            int i2 = eodVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eodVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = eodVar.a;
                Object obj3 = oeq.a;
                i = eodVar.b;
                if (i == 0) {
                    if (i == 1) {
                        str = eodVar.d;
                        eogVar = eodVar.c;
                        obr.k(obj2);
                        obj = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    eoj eojVar = eogVar.c;
                    if (eoj.d(str, str2)) {
                        eoj eojVar2 = eogVar.c;
                        eodVar.c = eogVar;
                        eodVar.d = str;
                        eodVar.b = 1;
                        Object a = eoj.a(eojVar2, str, str2, eodVar);
                        obj = a;
                        if (a == obj3) {
                            return obj3;
                        }
                    } else {
                        str3 = str;
                        if (str == null) {
                            str = "mdd_error";
                        } else if (!((Set) eogVar.e.a()).contains(str) && !b.matcher(str).matches()) {
                            str = "unknown";
                        }
                        eogVar.d.put(str3, str);
                        return str;
                    }
                }
                str3 = str;
                str = (String) obj;
                if (str == null) {
                }
                eogVar.d.put(str3, str);
                return str;
            }
        }
        eodVar = new eod(oeiVar);
        Object obj22 = eodVar.a;
        Object obj32 = oeq.a;
        i = eodVar.b;
        if (i == 0) {
        }
        str3 = str;
        str = (String) obj;
        if (str == null) {
        }
        eogVar.d.put(str3, str);
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0087 -> B:25:0x008c). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, oei oeiVar) {
        eoe eoeVar;
        int i;
        ArrayList arrayList;
        String str2;
        Iterator it;
        if (oeiVar instanceof eoe) {
            eoeVar = (eoe) oeiVar;
            int i2 = eoeVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eoeVar.f = i2 - Integer.MIN_VALUE;
                Object obj = eoeVar.d;
                oeq oeqVar = oeq.a;
                i = eoeVar.f;
                if (i == 0) {
                    if (i == 1) {
                        Object obj2 = eoeVar.c;
                        Object obj3 = eoeVar.b;
                        Object obj4 = eoeVar.a;
                        String str3 = eoeVar.h;
                        eog eogVar = eoeVar.g;
                        obr.k(obj);
                        ArrayList arrayList2 = obj4;
                        ArrayList arrayList3 = obj2;
                        Iterator it2 = obj3;
                        arrayList3.add((String) obj);
                        str2 = str3;
                        this = eogVar;
                        arrayList = arrayList2;
                        it = it2;
                        if (it.hasNext()) {
                            String str4 = (String) it.next();
                            eoeVar.g = this;
                            eoeVar.h = str2;
                            eoeVar.a = arrayList;
                            eoeVar.b = it;
                            eoeVar.c = arrayList;
                            eoeVar.f = 1;
                            boolean v = ogy.v(str4);
                            String str5 = str4;
                            if (!v) {
                                String str6 = (String) this.d.get(str4);
                                if (str6 == null) {
                                    str5 = a(this, str4, str2, eoeVar);
                                } else {
                                    str5 = str6;
                                }
                            }
                            if (str5 != oeqVar) {
                                eogVar = this;
                                ArrayList arrayList4 = arrayList;
                                str3 = str2;
                                obj = str5;
                                arrayList2 = arrayList4;
                                arrayList3 = arrayList4;
                                it2 = it;
                                arrayList3.add((String) obj);
                                str2 = str3;
                                this = eogVar;
                                arrayList = arrayList2;
                                it = it2;
                                if (it.hasNext()) {
                                    return obr.aE(arrayList, "/", null, null, 0, null, null, 62);
                                }
                            } else {
                                return oeqVar;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    List O = ogy.O(str, new String[]{"/"});
                    ArrayList arrayList5 = new ArrayList(obr.aC(O));
                    Iterator it3 = O.iterator();
                    arrayList = arrayList5;
                    str2 = str;
                    it = it3;
                    if (it.hasNext()) {
                    }
                }
            }
        }
        eoeVar = new eoe(this, oeiVar);
        Object obj5 = eoeVar.d;
        oeq oeqVar2 = oeq.a;
        i = eoeVar.f;
        if (i == 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0073 -> B:23:0x0078). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0088 -> B:25:0x008b). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(enw enwVar, oei oeiVar) {
        eof eofVar;
        int i;
        enw enwVar2;
        Iterator it;
        ArrayList arrayList;
        if (oeiVar instanceof eof) {
            eofVar = (eof) oeiVar;
            int i2 = eofVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eofVar.e = i2 - Integer.MIN_VALUE;
                Object obj = eofVar.c;
                oeq oeqVar = oeq.a;
                i = eofVar.e;
                if (i == 0) {
                    if (i == 1) {
                        env envVar = eofVar.h;
                        Object obj2 = eofVar.b;
                        Object obj3 = eofVar.a;
                        enw enwVar3 = eofVar.g;
                        eog eogVar = eofVar.f;
                        obr.k(obj);
                        ArrayList arrayList2 = obj3;
                        Iterator it2 = obj2;
                        String str = (String) obj;
                        long j = envVar.b;
                        ogo.e(str, "relativePath");
                        env envVar2 = new env(str, j);
                        enwVar2 = enwVar3;
                        ArrayList arrayList3 = arrayList2;
                        Iterator it3 = it2;
                        if (envVar2 != null) {
                            arrayList3.add(envVar2);
                        }
                        this = eogVar;
                        arrayList = arrayList3;
                        it = it3;
                        if (!it.hasNext()) {
                            env envVar3 = (env) it.next();
                            if (envVar3.c > 0) {
                                String str2 = envVar3.a;
                                eofVar.f = this;
                                eofVar.g = enwVar2;
                                eofVar.a = arrayList;
                                eofVar.b = it;
                                eofVar.h = envVar3;
                                eofVar.e = 1;
                                Object b2 = this.b(str2, eofVar);
                                if (b2 == oeqVar) {
                                    return oeqVar;
                                }
                                eogVar = this;
                                envVar = envVar3;
                                enwVar3 = enwVar2;
                                obj = b2;
                                arrayList2 = arrayList;
                                it2 = it;
                                String str3 = (String) obj;
                                long j2 = envVar.b;
                                ogo.e(str3, "relativePath");
                                env envVar22 = new env(str3, j2);
                                enwVar2 = enwVar3;
                                ArrayList arrayList32 = arrayList2;
                                Iterator it32 = it2;
                                if (envVar22 != null) {
                                }
                                this = eogVar;
                                arrayList = arrayList32;
                                it = it32;
                                if (!it.hasNext()) {
                                    ogo.e(arrayList, "directoryStatsList");
                                    return new enw(arrayList);
                                }
                            } else {
                                eogVar = this;
                                envVar22 = null;
                                arrayList32 = arrayList;
                                it32 = it;
                                if (envVar22 != null) {
                                }
                                this = eogVar;
                                arrayList = arrayList32;
                                it = it32;
                                if (!it.hasNext()) {
                                }
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    List list = enwVar.a;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it4 = list.iterator();
                    enwVar2 = enwVar;
                    it = it4;
                    arrayList = arrayList4;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
        eofVar = new eof(this, oeiVar);
        Object obj4 = eofVar.c;
        oeq oeqVar2 = oeq.a;
        i = eofVar.e;
        if (i == 0) {
        }
    }
}
