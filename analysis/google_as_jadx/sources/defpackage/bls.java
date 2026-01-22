package defpackage;
/* compiled from: PG */
/* renamed from: bls  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bls implements oft {
    private final /* synthetic */ int a;

    @Override // defpackage.oft
    public final Object a(Object obj) {
        aih l;
        if (this.a != 0) {
            l = ((bdx) obj).l("SELECT COUNT(*) FROM actions WHERE is_random = 1 AND (vertical='' OR vertical = 'PHONE_NUMBER')");
            try {
                int i = 0;
                if (l.m()) {
                    i = (int) l.c(0);
                }
                return Integer.valueOf(i);
            } finally {
            }
        }
        l = ((bdx) obj).l("DELETE FROM actions");
        try {
            l.m();
            l.j();
            return null;
        } finally {
        }
    }
}
