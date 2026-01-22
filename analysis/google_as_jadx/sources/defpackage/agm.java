package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: agm  reason: default package */
/* loaded from: classes.dex */
public final class agm {
    public final List a;
    public Executor b;
    public ajq c;
    public boolean d;
    private final ohn e;
    private final Context f;
    private final String g;
    private final List h;
    private Executor i;
    private final agn j;
    private final Set k;
    private final Set l;
    private final List m;
    private boolean n;
    private boolean o;
    private final bdx p;

    public agm(Context context, Class cls, String str) {
        ogo.e(context, "context");
        this.a = new ArrayList();
        this.h = new ArrayList();
        this.j = agn.AUTOMATIC;
        this.p = new bdx((byte[]) null, (byte[]) null);
        this.k = new LinkedHashSet();
        this.l = new LinkedHashSet();
        this.m = new ArrayList();
        this.n = true;
        this.e = ogl.A(cls);
        this.f = context;
        this.g = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0320 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0322  */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.Map, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final agp a() {
        agu aguVar;
        jbg jbgVar;
        ActivityManager activityManager;
        Executor executor = this.b;
        if (executor == null && this.i == null) {
            Executor executor2 = ou.a;
            this.i = executor2;
            this.b = executor2;
        } else if (executor != null && this.i == null) {
            this.i = executor;
        } else if (executor == null) {
            this.b = this.i;
        }
        Set<Number> set = this.l;
        Set set2 = this.k;
        if (!set.isEmpty()) {
            for (Number number : set) {
                int intValue = number.intValue();
                if (set2.contains(Integer.valueOf(intValue))) {
                    throw new IllegalArgumentException(a.ak(intValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                }
            }
        }
        ajq ajqVar = this.c;
        if (ajqVar == null) {
            ajqVar = new ake();
        }
        ajq ajqVar2 = ajqVar;
        Context context = this.f;
        String str = this.g;
        bdx bdxVar = this.p;
        List list = this.a;
        boolean z = this.d;
        agn agnVar = this.j;
        ogo.e(context, "context");
        if (agnVar == agn.AUTOMATIC) {
            Object systemService = context.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            } else {
                activityManager = null;
            }
            if (activityManager != null && !activityManager.isLowRamDevice()) {
                agnVar = agn.WRITE_AHEAD_LOGGING;
            } else {
                agnVar = agn.TRUNCATE;
            }
        }
        agn agnVar2 = agnVar;
        Executor executor3 = this.b;
        if (executor3 != null) {
            Executor executor4 = this.i;
            if (executor4 != null) {
                afn afnVar = new afn(context, str, ajqVar2, bdxVar, list, z, agnVar2, executor3, executor4, this.n, this.o, this.k, this.h, this.m);
                agp agpVar = (agp) wl.l(ogl.y(this.e));
                try {
                    aguVar = agpVar.c();
                } catch (oca unused) {
                    aguVar = null;
                }
                if (aguVar == null) {
                    jbgVar = new jbg(afnVar, new ago(agpVar));
                } else {
                    jbgVar = new jbg(afnVar, (agt) aguVar);
                }
                agpVar.j = jbgVar;
                agpVar.f = agpVar.a();
                if (agpVar == null) {
                    ogo.g("<this>");
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set j = agpVar.j();
                int size = j.size();
                boolean[] zArr = new boolean[size];
                Iterator it = j.iterator();
                while (true) {
                    int i = -1;
                    if (it.hasNext()) {
                        ohn ohnVar = (ohn) it.next();
                        int size2 = afnVar.m.size() - 1;
                        if (size2 >= 0) {
                            while (true) {
                                int i2 = size2 - 1;
                                if (ohnVar.d(afnVar.m.get(size2))) {
                                    zArr[size2] = true;
                                    i = size2;
                                    break;
                                } else if (i2 < 0) {
                                    break;
                                } else {
                                    size2 = i2;
                                }
                            }
                        }
                        if (i >= 0) {
                            linkedHashMap.put(ohnVar, afnVar.m.get(i));
                        } else {
                            throw new IllegalArgumentException("A required auto migration spec (" + ohnVar.b() + ") is missing in the database configuration.");
                        }
                    } else {
                        int size3 = afnVar.m.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i3 = size3 - 1;
                                if (size3 >= size || !zArr[size3]) {
                                    break;
                                } else if (i3 < 0) {
                                    break;
                                } else {
                                    size3 = i3;
                                }
                            }
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        for (aij aijVar : agpVar.g(linkedHashMap)) {
                            bdx bdxVar2 = afnVar.n;
                            int i4 = aijVar.a;
                            int i5 = aijVar.b;
                            Integer valueOf = Integer.valueOf(i4);
                            ?? r5 = bdxVar2.a;
                            if (r5.containsKey(valueOf)) {
                                Map map = (Map) r5.get(valueOf);
                                if (map == null) {
                                    map = odd.a;
                                }
                                if (!map.containsKey(Integer.valueOf(i5))) {
                                }
                            }
                            afnVar.n.m(aijVar);
                        }
                        if (agpVar == null) {
                            ogo.g("<this>");
                        }
                        Map h = agpVar.h();
                        boolean[] zArr2 = new boolean[h.size()];
                        for (Map.Entry entry : h.entrySet()) {
                            ohn ohnVar2 = (ohn) entry.getKey();
                            for (ohn ohnVar3 : (List) entry.getValue()) {
                                int size4 = afnVar.l.size() - 1;
                                if (size4 >= 0) {
                                    while (true) {
                                        int i6 = size4 - 1;
                                        if (ohnVar3.d(afnVar.l.get(size4))) {
                                            zArr2[size4] = true;
                                            break;
                                        } else if (i6 < 0) {
                                            break;
                                        } else {
                                            size4 = i6;
                                        }
                                    }
                                }
                                size4 = -1;
                                if (size4 >= 0) {
                                    Object obj = afnVar.l.get(size4);
                                    ogo.e(ohnVar3, "kclass");
                                    ogo.e(obj, "converter");
                                    agpVar.i.put(ohnVar3, obj);
                                } else {
                                    throw new IllegalArgumentException("A required type converter (" + ohnVar3.b() + ") for " + ohnVar2.b() + " is missing in the database configuration.");
                                }
                            }
                        }
                        int size5 = afnVar.l.size() - 1;
                        if (size5 >= 0) {
                            while (true) {
                                int i7 = size5 - 1;
                                if (zArr2[size5]) {
                                    if (i7 < 0) {
                                        break;
                                    }
                                    size5 = i7;
                                } else {
                                    throw new IllegalArgumentException("Unexpected type converter " + afnVar.l.get(size5) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                }
                            }
                        }
                        agpVar.d = afnVar.g;
                        agpVar.e = new ahc(afnVar.h);
                        Executor executor5 = agpVar.d;
                        if (executor5 == null) {
                            ogo.h("internalQueryExecutor");
                            executor5 = null;
                        }
                        agpVar.b = ogy.U(okl.p(executor5).plus(new omf()));
                        okh okhVar = agpVar.b;
                        if (okhVar == null) {
                            ogo.h("coroutineScope");
                            okhVar = null;
                        }
                        Executor executor6 = agpVar.e;
                        if (executor6 == null) {
                            ogo.h("internalTransactionExecutor");
                            executor6 = null;
                        }
                        agpVar.c = ((oqt) okhVar).a.plus(okl.p(executor6));
                        agpVar.g = afnVar.e;
                        jbg jbgVar2 = agpVar.j;
                        if (jbgVar2 == null) {
                            ogo.h("connectionManager");
                            jbgVar2 = null;
                        }
                        ajr a = jbgVar2.a();
                        if (a != null) {
                            while (!(a instanceof ail)) {
                                if (a instanceof afo) {
                                    a = ((afo) a).a();
                                }
                            }
                            if (((ail) a) != null) {
                                jbg jbgVar3 = agpVar.j;
                                if (jbgVar3 == null) {
                                    ogo.h("connectionManager");
                                    jbgVar3 = null;
                                }
                                ajr a2 = jbgVar3.a();
                                if (a2 != null) {
                                    while (!(a2 instanceof aik)) {
                                        if (a2 instanceof afo) {
                                            a2 = ((afo) a2).a();
                                        }
                                    }
                                    if (((aik) a2) != null) {
                                        return agpVar;
                                    }
                                    throw null;
                                }
                                a2 = null;
                                if (((aik) a2) != null) {
                                }
                            } else {
                                throw null;
                            }
                        }
                        a = null;
                        if (((ail) a) != null) {
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException("Required value was null.");
            }
        } else {
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    public final void b(aij... aijVarArr) {
        ogo.e(aijVarArr, "migrations");
        for (aij aijVar : aijVarArr) {
            this.l.add(Integer.valueOf(aijVar.a));
            this.l.add(Integer.valueOf(aijVar.b));
        }
        bdx bdxVar = this.p;
        aij[] aijVarArr2 = (aij[]) Arrays.copyOf(aijVarArr, aijVarArr.length);
        ogo.e(aijVarArr2, "migrations");
        for (aij aijVar2 : aijVarArr2) {
            bdxVar.m(aijVar2);
        }
    }

    public final void c() {
        this.n = false;
        this.o = true;
    }
}
