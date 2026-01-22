.class public Landroidx/webkit/internal/m1;
.super Landroid/webkit/WebViewRenderProcessClient;
.source "SourceFile"


# instance fields
.field private a:Lb2/v;


# direct methods
.method public constructor <init>(Lb2/v;)V
    .locals 0

    invoke-direct {p0}, Landroid/webkit/WebViewRenderProcessClient;-><init>()V

    iput-object p1, p0, Landroidx/webkit/internal/m1;->a:Lb2/v;

    return-void
.end method


# virtual methods
.method public onRenderProcessResponsive(Landroid/webkit/WebView;Landroid/webkit/WebViewRenderProcess;)V
    .locals 1

    iget-object v0, p0, Landroidx/webkit/internal/m1;->a:Lb2/v;

    invoke-static {p2}, Landroidx/webkit/internal/n1;->b(Landroid/webkit/WebViewRenderProcess;)Landroidx/webkit/internal/n1;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lb2/v;->onRenderProcessResponsive(Landroid/webkit/WebView;Lb2/u;)V

    return-void
.end method

.method public onRenderProcessUnresponsive(Landroid/webkit/WebView;Landroid/webkit/WebViewRenderProcess;)V
    .locals 1

    iget-object v0, p0, Landroidx/webkit/internal/m1;->a:Lb2/v;

    invoke-static {p2}, Landroidx/webkit/internal/n1;->b(Landroid/webkit/WebViewRenderProcess;)Landroidx/webkit/internal/n1;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lb2/v;->onRenderProcessUnresponsive(Landroid/webkit/WebView;Lb2/u;)V

    return-void
.end method
