package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mcb  reason: default package */
/* loaded from: classes.dex */
public final class mcb extends nhf {
    private final Map b;
    private final Object c = new Object();
    private final Map d = new HashMap();
    private final Map e = new HashMap();
    private final ConcurrentHashMap f = new ConcurrentHashMap();
    private static final lob a = lob.m("com/google/frameworks/client/data/android/server/LazyServicesHandlerRegistry");
    private static final par h = new par((Object) null, (Object) null, (byte[]) null);
    private static final par g = nxl.S("not_found", null, new HashMap());

    public mcb(Map map) {
        this.b = map;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.nhf
    public final par a(String str) {
        int indexOf;
        par parVar = (par) this.f.get(str);
        if (parVar == null && (indexOf = str.indexOf(47)) > 0) {
            String substring = str.substring(0, indexOf);
            synchronized (this.c) {
                par parVar2 = (par) this.e.get(substring);
                if (parVar2 == null) {
                    obt obtVar = (obt) this.b.get(substring);
                    if (obtVar != null) {
                        nft nftVar = (nft) obtVar.a();
                        this.d.put(substring, nftVar);
                        parVar2 = nftVar.f();
                    } else {
                        ((lnz) ((lnz) a.h()).j("com/google/frameworks/client/data/android/server/LazyServicesHandlerRegistry", "initService", 113, "LazyServicesHandlerRegistry.java")).v("No factory available for service %s.", substring);
                        parVar2 = g;
                    }
                    this.e.put(substring, parVar2);
                }
                if (parVar2 != g) {
                    parVar = (par) parVar2.a.get(str);
                } else {
                    parVar = null;
                }
                if (parVar == null) {
                    parVar = h;
                }
                this.f.put(str, parVar);
            }
        }
        if (parVar == h) {
            return null;
        }
        return parVar;
    }
}
