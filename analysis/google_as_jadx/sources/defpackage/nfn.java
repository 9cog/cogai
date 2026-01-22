package defpackage;
/* compiled from: PG */
/* renamed from: nfn  reason: default package */
/* loaded from: classes.dex */
public final class nfn implements jio {
    private final jin a;
    private nfo b = new nfo();

    public nfn(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nfo nfoVar = this.b;
        this.b = new nfo();
        return nfoVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "VisualCortex";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"VisualCortex__add_child_list_to_visual_node_info", "VisualCortex__disabled_feature_list", "VisualCortex__disabled_packages", "VisualCortex__enable", "VisualCortex__enable_control_system", "VisualCortex__enable_fast_view_hierarchy_parse", "VisualCortex__enable_vc_v2", "VisualCortex__enabled_packages_for_latency_improvement", "VisualCortex__enabled_packages_for_vc_v2", "VisualCortex__killswitch_screen_content_provider", "VisualCortex__should_enable_for_common_packages", "VisualCortex__trim_visual_property_set", "VisualCortex__view_tree_event_delay_in_mills"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("VisualCortex__add_child_list_to_visual_node_info", false);
        jin jinVar2 = this.a;
        nfo nfoVar = this.b;
        nfoVar.b = jinVar2.e("VisualCortex__disabled_feature_list", "");
        String str = nfoVar.b;
        jin jinVar3 = this.a;
        nfo nfoVar2 = this.b;
        nfoVar2.c = jinVar3.e("VisualCortex__disabled_packages", "");
        String str2 = nfoVar2.c;
        jin jinVar4 = this.a;
        this.b.d = jinVar4.b("VisualCortex__enable", true);
        jin jinVar5 = this.a;
        this.b.e = jinVar5.b("VisualCortex__enable_control_system", true);
        jin jinVar6 = this.a;
        this.b.f = jinVar6.b("VisualCortex__enable_fast_view_hierarchy_parse", true);
        jin jinVar7 = this.a;
        this.b.g = jinVar7.b("VisualCortex__enable_vc_v2", false);
        jin jinVar8 = this.a;
        nfo nfoVar3 = this.b;
        nfoVar3.h = jinVar8.e("VisualCortex__enabled_packages_for_latency_improvement", "");
        String str3 = nfoVar3.h;
        jin jinVar9 = this.a;
        nfo nfoVar4 = this.b;
        nfoVar4.i = jinVar9.e("VisualCortex__enabled_packages_for_vc_v2", "");
        String str4 = nfoVar4.i;
        jin jinVar10 = this.a;
        this.b.j = jinVar10.b("VisualCortex__killswitch_screen_content_provider", false);
        jin jinVar11 = this.a;
        this.b.k = jinVar11.b("VisualCortex__should_enable_for_common_packages", false);
        jin jinVar12 = this.a;
        this.b.l = jinVar12.b("VisualCortex__trim_visual_property_set", false);
        jin jinVar13 = this.a;
        this.b.m = jinVar13.d("VisualCortex__view_tree_event_delay_in_mills", 100L);
    }
}
