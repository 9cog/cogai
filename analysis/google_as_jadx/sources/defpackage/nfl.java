package defpackage;
/* compiled from: PG */
/* renamed from: nfl  reason: default package */
/* loaded from: classes.dex */
public final class nfl implements jio {
    private final jin a;
    private nfm b = new nfm();

    public nfl(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nfm nfmVar = this.b;
        this.b = new nfm();
        return nfmVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "ViewSemantics";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"ViewSemantics__app_blocklist", "ViewSemantics__enable_contact_name_from_content_desc", "ViewSemantics__enable_debug_heuristic_labeling", "ViewSemantics__enable_heuristic_labeling", "ViewSemantics__memory_reduction", "ViewSemantics__model_version"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        nfm nfmVar = this.b;
        nfmVar.a = jinVar.e("ViewSemantics__app_blocklist", "");
        String str = nfmVar.a;
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("ViewSemantics__enable_contact_name_from_content_desc", false);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.b("ViewSemantics__enable_debug_heuristic_labeling", false);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.b("ViewSemantics__enable_heuristic_labeling", false);
        jin jinVar5 = this.a;
        this.b.e = jinVar5.b("ViewSemantics__memory_reduction", false);
        jin jinVar6 = this.a;
        this.b.f = jinVar6.d("ViewSemantics__model_version", 1000L);
    }
}
