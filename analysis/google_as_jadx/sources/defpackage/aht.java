package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: PG */
/* renamed from: aht  reason: default package */
/* loaded from: classes.dex */
public final class aht {
    public static final /* synthetic */ int g = 0;
    private static final String[] h = {"INSERT", "UPDATE", "DELETE"};
    public final agp a;
    public final Map b;
    public final agf d;
    public final bdx f;
    private final Map i;
    private final oft j;
    private final String[] k;
    private final oiz l = new oiz(false, ojd.a);
    public ofi e = ahn.a;
    public final Map c = new LinkedHashMap();

    public aht(agp agpVar, Map map, Map map2, String[] strArr, oft oftVar) {
        String str;
        this.a = agpVar;
        this.i = map;
        this.b = map2;
        this.j = oftVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.ROOT);
            ogo.d(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            this.c.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) this.i.get(strArr[i]);
            if (str2 != null) {
                str = str2.toLowerCase(Locale.ROOT);
                ogo.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i] = lowerCase;
        }
        this.k = strArr2;
        for (Map.Entry entry : this.i.entrySet()) {
            String lowerCase2 = ((String) entry.getValue()).toLowerCase(Locale.ROOT);
            ogo.d(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (this.c.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
                ogo.d(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                Map map3 = this.c;
                Object obj = map3.get(lowerCase2);
                if (obj == null && !map3.containsKey(lowerCase2)) {
                    throw new NoSuchElementException(a.al(lowerCase2, "Key ", " is missing in the map."));
                }
                map3.put(lowerCase3, obj);
            }
        }
        this.d = new agf(this.k.length);
        this.f = new bdx(this.k.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(agh aghVar, oei oeiVar) {
        ahf ahfVar;
        int i;
        Set set;
        if (oeiVar instanceof ahf) {
            ahfVar = (ahf) oeiVar;
            int i2 = ahfVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ahfVar.d = i2 - Integer.MIN_VALUE;
                Object obj = ahfVar.b;
                oeq oeqVar = oeq.a;
                i = ahfVar.d;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            Set set2 = (Set) ahfVar.a;
                            obr.k(obj);
                            return set2;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aghVar = (agh) ahfVar.a;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    ahg ahgVar = ahg.a;
                    ahfVar.a = aghVar;
                    ahfVar.d = 1;
                    obj = aghVar.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", ahgVar, ahfVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                set = (Set) obj;
                if (!set.isEmpty()) {
                    ahfVar.a = set;
                    ahfVar.d = 2;
                    if (yf.e(aghVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", ahfVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                return set;
            }
        }
        ahfVar = new ahf(this, oeiVar);
        Object obj2 = ahfVar.b;
        oeq oeqVar2 = oeq.a;
        i = ahfVar.d;
        if (i == 0) {
        }
        set = (Set) obj2;
        if (!set.isEmpty()) {
        }
        return set;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086 A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:32:0x007e, B:34:0x0086, B:49:0x00c8, B:37:0x0094, B:38:0x0096, B:40:0x00a6, B:42:0x00b0, B:44:0x00b6, B:43:0x00b4, B:46:0x00bd, B:47:0x00bf, B:20:0x0048, B:22:0x0050, B:25:0x0056, B:27:0x0064, B:30:0x006a), top: B:61:0x0048 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(oei oeiVar) {
        ahl ahlVar;
        int i;
        csx csxVar;
        Throwable th;
        csx csxVar2;
        Object x;
        Set set;
        Object c;
        int[] iArr;
        int i2;
        if (oeiVar instanceof ahl) {
            ahlVar = (ahl) oeiVar;
            int i3 = ahlVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ahlVar.c = i3 - Integer.MIN_VALUE;
                Object obj = ahlVar.a;
                oeq oeqVar = oeq.a;
                i = ahlVar.c;
                if (i == 0) {
                    if (i == 1) {
                        csxVar2 = ahlVar.e;
                        aht ahtVar = ahlVar.d;
                        try {
                            obr.k(obj);
                            csxVar = csxVar2;
                            this = ahtVar;
                            x = obj;
                        } catch (Throwable th2) {
                            th = th2;
                            csxVar2.e();
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    csxVar = this.a.l;
                    if (csxVar.f()) {
                        try {
                            if (!this.l.a(true, false)) {
                                ode odeVar = ode.a;
                                csxVar.e();
                                return odeVar;
                            } else if (!((Boolean) this.e.a()).booleanValue()) {
                                ode odeVar2 = ode.a;
                                csxVar.e();
                                return odeVar2;
                            } else {
                                agp agpVar = this.a;
                                ahm ahmVar = new ahm(this, null, 0);
                                ahlVar.d = this;
                                ahlVar.e = csxVar;
                                ahlVar.c = 1;
                                x = agpVar.x(ahmVar, ahlVar);
                                if (x == oeqVar) {
                                    return oeqVar;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            csxVar2 = csxVar;
                            csxVar2.e();
                            throw th;
                        }
                    } else {
                        return ode.a;
                    }
                }
                set = (Set) x;
                if (!set.isEmpty()) {
                    bdx bdxVar = this.f;
                    ogo.e(set, "tableIds");
                    if (!set.isEmpty()) {
                        Object obj2 = bdxVar.a;
                        do {
                            c = ((ope) obj2).c();
                            int[] iArr2 = (int[]) c;
                            int length = iArr2.length;
                            iArr = new int[length];
                            for (int i4 = 0; i4 < length; i4++) {
                                if (set.contains(Integer.valueOf(i4))) {
                                    i2 = iArr2[i4] + 1;
                                } else {
                                    i2 = iArr2[i4];
                                }
                                iArr[i4] = i2;
                            }
                            if (c == null) {
                                c = oqb.a;
                            }
                        } while (!((ope) obj2).f(c, iArr));
                    }
                    this.j.a(set);
                }
                csxVar.e();
                return set;
            }
        }
        ahlVar = new ahl(this, oeiVar);
        Object obj3 = ahlVar.a;
        oeq oeqVar2 = oeq.a;
        i = ahlVar.c;
        if (i == 0) {
        }
        set = (Set) x;
        if (!set.isEmpty()) {
        }
        csxVar.e();
        return set;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00bd -> B:23:0x00c0). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(agh aghVar, int i, oei oeiVar) {
        ahp ahpVar;
        int i2;
        agh aghVar2;
        int i3;
        String str;
        int i4;
        String[] strArr;
        if (oeiVar instanceof ahp) {
            ahpVar = (ahp) oeiVar;
            int i5 = ahpVar.h;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ahpVar.h = i5 - Integer.MIN_VALUE;
                Object obj = ahpVar.f;
                oeq oeqVar = oeq.a;
                i2 = ahpVar.h;
                if (i2 == 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            i4 = ahpVar.e;
                            i3 = ahpVar.d;
                            i = ahpVar.c;
                            strArr = ahpVar.i;
                            str = (String) ahpVar.b;
                            aghVar2 = (agh) ahpVar.a;
                            obr.k(obj);
                            i3++;
                            if (i3 >= i4) {
                                String str2 = strArr[i3];
                                String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS `" + aaw.b(str, str2) + "` AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i + " AND invalidated = 0; END";
                                ahpVar.a = aghVar2;
                                ahpVar.b = str;
                                ahpVar.i = strArr;
                                ahpVar.c = i;
                                ahpVar.d = i3;
                                ahpVar.e = i4;
                                ahpVar.h = 2;
                                if (yf.e(aghVar2, str3, ahpVar) == oeqVar) {
                                    return oeqVar;
                                }
                                i3++;
                                if (i3 >= i4) {
                                    return ocn.a;
                                }
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        i = ahpVar.c;
                        aghVar = (agh) ahpVar.b;
                        this = (aht) ahpVar.a;
                        obr.k(obj);
                    }
                } else {
                    obr.k(obj);
                    String ar = a.ar(i, "INSERT OR IGNORE INTO room_table_modification_log VALUES(", ", 0)");
                    ahpVar.a = this;
                    ahpVar.b = aghVar;
                    ahpVar.c = i;
                    ahpVar.h = 1;
                    if (yf.e(aghVar, ar, ahpVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                aghVar2 = aghVar;
                i3 = 0;
                str = this.k[i];
                i4 = 3;
                strArr = h;
                if (i3 >= i4) {
                }
            }
        }
        ahpVar = new ahp(this, oeiVar);
        Object obj2 = ahpVar.f;
        oeq oeqVar2 = oeq.a;
        i2 = ahpVar.h;
        if (i2 == 0) {
        }
        aghVar2 = aghVar;
        i3 = 0;
        str = this.k[i];
        i4 = 3;
        strArr = h;
        if (i3 >= i4) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007a -> B:19:0x007d). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(agh aghVar, int i, oei oeiVar) {
        ahq ahqVar;
        int i2;
        String str;
        int i3;
        String[] strArr;
        aid aidVar;
        int i4;
        if (oeiVar instanceof ahq) {
            ahqVar = (ahq) oeiVar;
            int i5 = ahqVar.e;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ahqVar.e = i5 - Integer.MIN_VALUE;
                Object obj = ahqVar.c;
                oeq oeqVar = oeq.a;
                i2 = ahqVar.e;
                if (i2 == 0) {
                    if (i2 == 1) {
                        i3 = ahqVar.b;
                        i4 = ahqVar.a;
                        String[] strArr2 = ahqVar.g;
                        str = ahqVar.f;
                        aid aidVar2 = ahqVar.h;
                        obr.k(obj);
                        strArr = strArr2;
                        aidVar = aidVar2;
                        i4++;
                        if (i4 < i3) {
                            String str2 = "DROP TRIGGER IF EXISTS `" + aaw.b(str, strArr[i4]) + '`';
                            ahqVar.h = (aid) aidVar;
                            ahqVar.f = str;
                            ahqVar.g = strArr;
                            ahqVar.a = i4;
                            ahqVar.b = i3;
                            ahqVar.e = 1;
                            if (yf.e(aidVar, str2, ahqVar) == oeqVar) {
                                return oeqVar;
                            }
                            i4++;
                            if (i4 < i3) {
                                return ocn.a;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    str = this.k[i];
                    i3 = 3;
                    strArr = h;
                    aidVar = aghVar;
                    i4 = 0;
                    if (i4 < i3) {
                    }
                }
            }
        }
        ahqVar = new ahq(this, oeiVar);
        Object obj2 = ahqVar.c;
        oeq oeqVar2 = oeq.a;
        i2 = ahqVar.e;
        if (i2 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(oei oeiVar) {
        ahr ahrVar;
        int i;
        Throwable th;
        csx csxVar;
        if (oeiVar instanceof ahr) {
            ahrVar = (ahr) oeiVar;
            int i2 = ahrVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ahrVar.c = i2 - Integer.MIN_VALUE;
                Object obj = ahrVar.a;
                oeq oeqVar = oeq.a;
                i = ahrVar.c;
                if (i == 0) {
                    if (i == 1) {
                        csxVar = ahrVar.d;
                        try {
                            obr.k(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            csxVar.e();
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    csx csxVar2 = this.a.l;
                    if (csxVar2.f()) {
                        try {
                            agp agpVar = this.a;
                            ahm ahmVar = new ahm(this, (oei) null, 2, (char[]) null);
                            ahrVar.d = csxVar2;
                            ahrVar.c = 1;
                            if (agpVar.x(ahmVar, ahrVar) != oeqVar) {
                                csxVar = csxVar2;
                            } else {
                                return oeqVar;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            csxVar = csxVar2;
                            csxVar.e();
                            throw th;
                        }
                    }
                    return ocn.a;
                }
                csxVar.e();
                return ocn.a;
            }
        }
        ahrVar = new ahr(this, oeiVar);
        Object obj2 = ahrVar.a;
        oeq oeqVar2 = oeq.a;
        i = ahrVar.c;
        if (i == 0) {
        }
        csxVar.e();
        return ocn.a;
    }

    public final void f(ofi ofiVar, ofi ofiVar2) {
        ogo.e(ofiVar, "onRefreshScheduled");
        ogo.e(ofiVar2, "onRefreshCompleted");
        if (this.l.a(false, true)) {
            ogl.s(this.a.m(), new okg("Room Invalidation Tracker Refresh"), null, new aho(this, ofiVar2, null), 2);
        }
    }
}
