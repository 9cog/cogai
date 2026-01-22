package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: ibl  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibl implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ ibl(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        hvy hvyVar;
        hvy hvyVar2;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        hwa hwaVar = (hwa) obj;
                        int i2 = iey.a;
                        mns builder = hwaVar.toBuilder();
                        Object obj2 = this.a;
                        for (String str : DesugarCollections.unmodifiableMap(hwaVar.b).keySet()) {
                            try {
                                hvw D = gsc.D(str, ((ibn) obj2).a);
                                str.getClass();
                                mpf mpfVar = hwaVar.b;
                                if (mpfVar.containsKey(str)) {
                                    hvyVar2 = (hvy) mpfVar.get(str);
                                } else {
                                    hvyVar2 = null;
                                }
                                builder.W(str);
                                if (hvyVar2 == null) {
                                    iey.d("%s: Unable to read sharedFile from ProtoDataStore.", "ProtoDataStoreSharedFilesMetadata");
                                } else {
                                    builder.V(gsc.C(D), hvyVar2);
                                }
                            } catch (ign unused) {
                                iey.e("%s Failed to deserialize file key %s, remove and continue.", "ProtoDataStoreSharedFilesMetadata", str);
                                builder.W(str);
                            }
                        }
                        return (hwa) builder.m();
                    }
                    Void r11 = (Void) obj;
                    return (List) ((AtomicReference) this.a).get();
                }
                hwa hwaVar2 = (hwa) obj;
                int i3 = iey.a;
                mns builder2 = hwaVar2.toBuilder();
                Object obj3 = this.a;
                for (String str2 : DesugarCollections.unmodifiableMap(hwaVar2.b).keySet()) {
                    try {
                        hvw D2 = gsc.D(str2, ((ibn) obj3).a);
                        str2.getClass();
                        mpf mpfVar2 = hwaVar2.b;
                        if (mpfVar2.containsKey(str2)) {
                            hvyVar = (hvy) mpfVar2.get(str2);
                        } else {
                            hvyVar = null;
                        }
                        builder2.W(str2);
                        if (hvyVar == null) {
                            iey.d("%s: Unable to read sharedFile from ProtoDataStore.", "ProtoDataStoreSharedFilesMetadata");
                        } else {
                            builder2.V(gsc.B(D2), hvyVar);
                        }
                    } catch (ign unused2) {
                        iey.e("%s Failed to deserialize file key %s, remove and continue.", "ProtoDataStoreSharedFilesMetadata", str2);
                        builder2.W(str2);
                    }
                }
                return (hwa) builder2.m();
            }
            return (hvy) ((lgy) obj).get(this.a);
        }
        mns builder3 = ((hwa) obj).toBuilder();
        builder3.W((String) this.a);
        return (hwa) builder3.m();
    }
}
