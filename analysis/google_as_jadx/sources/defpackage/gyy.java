package defpackage;

import android.text.TextUtils;
import j$.time.Instant;
import j$.util.Optional;
import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: gyy  reason: default package */
/* loaded from: classes.dex */
public final class gyy implements brk {
    private static final lph a = flh.a;
    private final lhz b;
    private final Set c = new HashSet();
    private final gzc d;

    public gyy(Set set, gzc gzcVar) {
        this.b = lhz.G(set);
        this.d = gzcVar;
    }

    private final void c(gvp gvpVar, String str) {
        synchronized (this.c) {
            this.c.add(gvpVar.b);
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageActivityBroadcaster", "onConversationEntered", 167, "MessageActivityBroadcaster.java")).K("[MessageActivityBroadcaster][component=%s][sessionId=%s][taskLocusId=%s] Enter Conversation", gvpVar.a, gvpVar.b, str);
        lnq it = this.b.iterator();
        while (it.hasNext()) {
            ((gvu) it.next()).e(gvpVar);
        }
    }

    private final void d(gvp gvpVar, gvw gvwVar, boolean z) {
        synchronized (this.c) {
            this.c.remove(gvpVar.b);
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageActivityBroadcaster", "onConversationExited", 181, "MessageActivityBroadcaster.java")).L("[MessageActivityBroadcaster][component=%s][sessionId=%s][exitReason=%s][requiresDeletion=%s] Exit Conversation", gvpVar.a, gvpVar.b, gvwVar, Boolean.valueOf(z));
        lnq it = this.b.iterator();
        while (it.hasNext()) {
            ((gvu) it.next()).f(gvpVar, gvwVar, z);
        }
    }

    private final boolean e(String str) {
        boolean contains;
        synchronized (this.c) {
            contains = this.c.contains(str);
        }
        return contains;
    }

    private static final boolean f(String str, Optional optional) {
        if (optional.isPresent() && str.equals(optional.get())) {
            return true;
        }
        return false;
    }

    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        Optional empty;
        Optional empty2;
        boolean z;
        gza gzaVar = (gza) bqqVar.b(gza.a);
        String packageName = bqqVar.a().d().b.getPackageName();
        String className = bqqVar.a().d().b.getClassName();
        String k = bqqVar.a().k();
        if (gzaVar != null && !TextUtils.isEmpty(packageName) && !TextUtils.isEmpty(k)) {
            bqx bqxVar = (bqx) bqjVar;
            bqw bqwVar = bqxVar.a;
            if (gzaVar.b.equals(mfe.CONVERSATION_VIEW)) {
                if (bqx.b(bqwVar) || bqwVar.equals(bqw.CONTEXT_UPDATED)) {
                    mfp mfpVar = (mfp) this.d.c(packageName, className).orElse(null);
                    if (mfpVar == null) {
                        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageActivityBroadcaster", "annotate", 71, "MessageActivityBroadcaster.java")).G("[MessageActivityBroadcaster] No rules match package %s, activity %s.", packageName, className);
                        return;
                    }
                    gvp a2 = gvp.a(bqqVar.a(), Instant.ofEpochMilli(bqxVar.b), false, false, mfpVar.i);
                    String a3 = gzg.a(bqqVar);
                    if ((mfpVar.b & 32) != 0) {
                        empty = Optional.of(mfpVar.i);
                    } else {
                        empty = Optional.empty();
                    }
                    if ((mfpVar.b & 131072) != 0) {
                        mfi mfiVar = mfpVar.t;
                        if (mfiVar == null) {
                            mfiVar = mfi.a;
                        }
                        empty2 = Optional.of(mfiVar);
                    } else {
                        empty2 = Optional.empty();
                    }
                    if ((mfpVar.b & 32768) != 0 && mfpVar.q) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (empty2.isPresent()) {
                        mfi mfiVar2 = (mfi) empty2.get();
                        if ((mfiVar2.b & 1) != 0 && a3.startsWith(mfiVar2.c)) {
                            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageActivityBroadcaster", "annotate", 99, "MessageActivityBroadcaster.java")).v("[MessageActivityBroadcaster] Ignore deletionLocus %s", a3);
                            return;
                        }
                    }
                    if (!bqwVar.equals(bqw.SESSION_CREATED) && !bqwVar.equals(bqw.SESSION_RESUMED)) {
                        if (bqwVar.equals(bqw.SESSION_PAUSED) || bqwVar.equals(bqw.SESSION_DESTROYED)) {
                            if ((e(k) && bqwVar.equals(bqw.SESSION_DESTROYED)) || (!e(k) && z && bqwVar.equals(bqw.SESSION_DESTROYED))) {
                                d(a2, gvw.ACTIVITY_DESTROY, z);
                                return;
                            } else if (e(k)) {
                                d(a2, gvw.DEFAULT, false);
                                return;
                            }
                        }
                        if (bqwVar.equals(bqw.CONTEXT_UPDATED)) {
                            if (!e(k) && !TextUtils.isEmpty(a3) && !f(a3, empty)) {
                                c(a2, a3);
                            }
                            if (f(a3, empty)) {
                                d(a2, gvw.LOCUS_ID, z);
                            }
                        }
                    } else if (!e(k)) {
                        c(a2, a3);
                    }
                }
            }
        }
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
