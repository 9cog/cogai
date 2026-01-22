package defpackage;
/* compiled from: PG */
/* renamed from: nd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nd implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ nd(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                try {
                    super/*ch*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (ogo.i(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        return;
                    }
                    throw e;
                } catch (NullPointerException e2) {
                    if (!ogo.i(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            }
            ((ni) this.a).invalidateOptionsMenu();
            return;
        }
        ne neVar = (ne) this.a;
        Runnable runnable = neVar.a;
        if (runnable != null) {
            runnable.run();
            neVar.a = null;
        }
    }
}
