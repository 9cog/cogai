package defpackage;

import android.content.Context;
import android.os.RemoteException;
import j$.util.Optional;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: csz  reason: default package */
/* loaded from: classes.dex */
public final class csz implements crk {
    public static final lph a = flc.a;
    public final Context b;
    public final cly c;
    public final cji d;
    public final Optional e;
    public final maq g;
    public final ihp f = ihp.a(csx.class);
    public final Map h = new HashMap();
    public final Map i = new HashMap();
    private final Map j = new HashMap();

    public csz(Context context, Optional optional, cly clyVar, cji cjiVar, maq maqVar) {
        this.b = context;
        this.e = optional;
        this.c = clyVar;
        this.d = cjiVar;
        this.g = new hsx(maqVar);
    }

    private final man s(final String str, final String str2) {
        return lys.h(u(), new lzc() { // from class: csj
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v2, types: [iwa, java.lang.Object] */
            @Override // defpackage.lzc
            public final man a(Object obj) {
                String str3 = str;
                try {
                    return mgb.I(csz.this.q(((csx) obj).b, str3, str2, true));
                } catch (IOException e) {
                    return mgb.H(e);
                }
            }
        }, this.g);
    }

    private final man t(String str, String str2) {
        return lys.g(maf.q(s(str, str2)), new csm(1), this.g);
    }

    private final man u() {
        return lys.h(this.f.b(new cso(this)), new csi(this, 2), this.g);
    }

    private final man v() {
        return ((crl) this.e.get()).e();
    }

    private final csy w(iwa iwaVar, String str, String str2) {
        ins a2;
        int i;
        try {
            inv r = r(iwaVar, str);
            if (r != null) {
                lnq it = r.e().iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (str3.contains(str2) && (a2 = r.a(str3)) != null) {
                        inc incVar = r.a;
                        if (incVar != null) {
                            i = incVar.a();
                        } else {
                            i = -1;
                        }
                        return new csy(a2.b, i);
                    }
                }
            }
            throw new IOException(String.format(Locale.US, "Could not find model on device for suerpacks: '%s', pack: '%s'", str, str2));
        } catch (RemoteException e) {
            throw new IOException(String.format("Remote error opening superpack %s packs", str), e);
        }
    }

    @Override // defpackage.crk
    public final man a(Set set) {
        return lys.h(u(), new csp(this, set, 0), this.g);
    }

    @Override // defpackage.crk
    public final man b() {
        int i = ctc.b;
        return t("captions_i18n_v0_mandatory", "emotion");
    }

    @Override // defpackage.crk
    public final synchronized man c(Locale locale) {
        return t(ctc.a(locale), "punctuation");
    }

    @Override // defpackage.crk
    public final synchronized man d(Locale locale) {
        return t(ctc.a(locale), "input_predictions");
    }

    @Override // defpackage.crk
    public final man e() {
        int i = ctc.b;
        return t("captions_i18n_v0_mandatory", "sound");
    }

    @Override // defpackage.crk
    public final void f(crj crjVar) {
        if (this.d.aj()) {
            csv csvVar = new csv(this, crjVar);
            if (((crl) this.e.get()).b()) {
                this.j.put(crjVar, csvVar);
            } else {
                ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "addListener", 393, "CaptionsResourceManagerImpl.java")).s("addListener(): trying to add listener to aiaiModelManager failed");
            }
        }
        mgb.Q(lys.h(maf.q(u()), new csp(this, crjVar, 1), this.g), new csq(), this.g);
    }

    @Override // defpackage.crk
    public final void g() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "closeResources", 309, "CaptionsResourceManagerImpl.java")).v("closeResources(%s)", "LIVE_CAPTION");
        mgb.Q(lys.h(maf.q(u()), new csi(this, 3), this.g), new csr(this, 1), this.g);
    }

    @Override // defpackage.crk
    public final void h(crj crjVar) {
        if (this.d.aj()) {
            if (((csv) this.j.remove(crjVar)) != null) {
                if (!((crl) this.e.get()).h()) {
                    ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "removeListener", 430, "CaptionsResourceManagerImpl.java")).s("removeListener(): Called with a asrListener in aiaiModelManager that wasn't added or already removed");
                }
            } else {
                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "removeListener", 435, "CaptionsResourceManagerImpl.java")).s("removeListener(): Called with a asrListener that wasn't added or already removed");
            }
        }
        iwc iwcVar = (iwc) this.i.get(crjVar);
        if (iwcVar == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "removeListener", 442, "CaptionsResourceManagerImpl.java")).s("removeListener(): Called with a listener that wasn't added or already removed");
        } else {
            mgb.Q(lys.h(maf.q(u()), new csi(iwcVar, 1), this.g), new csr(this, crjVar, 0), this.g);
        }
    }

    public final dzn i(csy csyVar) {
        boolean z;
        dzm dzmVar = new dzm();
        dzmVar.d(csyVar.a);
        boolean z2 = true;
        if (csyVar.b >= this.d.h()) {
            z = true;
        } else {
            z = false;
        }
        dzmVar.c(z);
        if (csyVar.b < this.d.g()) {
            z2 = false;
        }
        dzmVar.b(z2);
        return dzmVar.a();
    }

    @Override // defpackage.dzo
    public final man j(Locale locale) {
        if (this.d.aj()) {
            return lys.g(maf.q(v()), new csm(0), this.g);
        }
        return lys.g(maf.q(s(ctc.a(locale), "asr")), new csn(this, 1), this.g);
    }

    @Override // defpackage.dzo
    public final man k(Locale locale) {
        if (this.d.aj()) {
            return v();
        }
        return t(ctc.a(locale), "asr");
    }

    @Override // defpackage.dzo
    public final man l() {
        if (!this.d.aj()) {
            return lys.g(maf.q(s(ctc.a(Locale.US), "asr")), new csn(this, 2), this.g);
        }
        throw new UnsupportedOperationException("We cannot yet get the path from aiai");
    }

    public final void m(crj crjVar) {
        mgb.Q(lys.h(maf.q(crjVar.a()), new csi(this, 0), this.g), new csw(crjVar), this.g);
    }

    public final boolean n(iwa iwaVar, boolean z) {
        int i = ctc.b;
        return o(iwaVar, "captions_i18n_v0_mandatory", "sound", z);
    }

    public final boolean o(iwa iwaVar, String str, String str2, boolean z) {
        try {
            q(iwaVar, str, str2, z);
            return true;
        } catch (IOException unused) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "isResourceAvailable", 769, "CaptionsResourceManagerImpl.java")).v("isResourceAvailable(): pack %s, is not available on device", str2);
            return false;
        }
    }

    public final boolean p(iwa iwaVar, Locale locale, boolean z) {
        return o(iwaVar, ctc.a(locale), "asr", z);
    }

    public final csy q(iwa iwaVar, String str, String str2, boolean z) {
        try {
            return w(iwaVar, str, str2);
        } catch (IOException e) {
            if (z) {
                int i = ctc.b;
                if ("captions_i18n_v0_mandatory".equals(str) || ctc.a(Locale.US).equals(str)) {
                    ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "getResource", 546, "CaptionsResourceManagerImpl.java")).G("getResource(): Could not find pack: '%s' in superpack: '%s', trying legacy Superpack.", str2, str);
                    csy w = this.w(iwaVar, "captions_v1", str2);
                    String str3 = w.a;
                    String str4 = File.separator;
                    return new csy(str3 + str4 + ((String) ctc.a.get(str2)), w.b);
                }
            }
            throw e;
        }
    }

    public final inv r(iwa iwaVar, String str) {
        Set set = (Set) this.h.get("LIVE_CAPTION");
        if (set == null) {
            set = new HashSet();
            this.h.put("LIVE_CAPTION", set);
        }
        set.add(str);
        return iwaVar.f(str, "LIVE_CAPTION");
    }
}
