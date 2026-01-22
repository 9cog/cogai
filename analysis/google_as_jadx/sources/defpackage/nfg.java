package defpackage;
/* compiled from: PG */
/* renamed from: nfg  reason: default package */
/* loaded from: classes.dex */
public final class nfg implements jio {
    private final jin a;
    private nku b = new nku(null);

    public nfg(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nku nkuVar = this.b;
        this.b = new nku(null);
        return nkuVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "PluginApplication";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"PluginApplication__enable_plugin_application"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("PluginApplication__enable_plugin_application", false);
    }
}
