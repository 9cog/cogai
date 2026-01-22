.class public final Ln6/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx6/a;
.implements Ly6/a;


# instance fields
.field private e:Ly6/c;

.field private f:Lx6/a$b;

.field private g:Ln6/v;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAttachedToActivity(Ly6/c;)V
    .locals 8

    const-string v0, "activityPluginBinding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ln6/b0;->f:Lx6/a$b;

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lx6/a$b;->b()Lf7/c;

    move-result-object v4

    const-string v0, "getBinaryMessenger(...)"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ln6/v;

    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object v2

    const-string v1, "getActivity(...)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Ln6/d;

    invoke-direct {v3, v4}, Ln6/d;-><init>(Lf7/c;)V

    new-instance v5, Ln6/z;

    invoke-direct {v5}, Ln6/z;-><init>()V

    new-instance v6, Ln6/b0$a;

    invoke-direct {v6, p1}, Ln6/b0$a;-><init>(Ljava/lang/Object;)V

    iget-object v1, p0, Ln6/b0;->f:Lx6/a$b;

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lx6/a$b;->e()Lio/flutter/view/TextureRegistry;

    move-result-object v7

    const-string v1, "getTextureRegistry(...)"

    invoke-static {v7, v1}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v0

    invoke-direct/range {v1 .. v7}, Ln6/v;-><init>(Landroid/app/Activity;Ln6/d;Lf7/c;Ln6/z;Ly7/l;Lio/flutter/view/TextureRegistry;)V

    iput-object v0, p0, Ln6/b0;->g:Ln6/v;

    iput-object p1, p0, Ln6/b0;->e:Ly6/c;

    return-void
.end method

.method public onAttachedToEngine(Lx6/a$b;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Ln6/b0;->f:Lx6/a$b;

    return-void
.end method

.method public onDetachedFromActivity()V
    .locals 2

    iget-object v0, p0, Ln6/b0;->g:Ln6/v;

    if-eqz v0, :cond_0

    iget-object v1, p0, Ln6/b0;->e:Ly6/c;

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ln6/v;->e(Ly6/c;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Ln6/b0;->g:Ln6/v;

    iput-object v0, p0, Ln6/b0;->e:Ly6/c;

    return-void
.end method

.method public onDetachedFromActivityForConfigChanges()V
    .locals 0

    invoke-virtual {p0}, Ln6/b0;->onDetachedFromActivity()V

    return-void
.end method

.method public onDetachedFromEngine(Lx6/a$b;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    iput-object p1, p0, Ln6/b0;->f:Lx6/a$b;

    return-void
.end method

.method public onReattachedToActivityForConfigChanges(Ly6/c;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ln6/b0;->onAttachedToActivity(Ly6/c;)V

    return-void
.end method
