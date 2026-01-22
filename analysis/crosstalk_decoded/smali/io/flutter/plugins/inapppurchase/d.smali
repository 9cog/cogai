.class public Lio/flutter/plugins/inapppurchase/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx6/a;
.implements Ly6/a;


# instance fields
.field private e:Lio/flutter/plugins/inapppurchase/g0;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private a(Lf7/c;Landroid/content/Context;)V
    .locals 4

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$d;

    invoke-direct {v0, p1}, Lio/flutter/plugins/inapppurchase/e$d;-><init>(Lf7/c;)V

    new-instance v1, Lio/flutter/plugins/inapppurchase/g0;

    new-instance v2, Lio/flutter/plugins/inapppurchase/c;

    invoke-direct {v2}, Lio/flutter/plugins/inapppurchase/c;-><init>()V

    const/4 v3, 0x0

    invoke-direct {v1, v3, p2, v0, v2}, Lio/flutter/plugins/inapppurchase/g0;-><init>(Landroid/app/Activity;Landroid/content/Context;Lio/flutter/plugins/inapppurchase/e$d;Lio/flutter/plugins/inapppurchase/a;)V

    iput-object v1, p0, Lio/flutter/plugins/inapppurchase/d;->e:Lio/flutter/plugins/inapppurchase/g0;

    invoke-static {p1, v1}, Lio/flutter/plugins/inapppurchase/t;->p(Lf7/c;Lio/flutter/plugins/inapppurchase/e$b;)V

    return-void
.end method

.method private b(Lf7/c;)V
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lio/flutter/plugins/inapppurchase/t;->p(Lf7/c;Lio/flutter/plugins/inapppurchase/e$b;)V

    iput-object v0, p0, Lio/flutter/plugins/inapppurchase/d;->e:Lio/flutter/plugins/inapppurchase/g0;

    return-void
.end method


# virtual methods
.method public onAttachedToActivity(Ly6/c;)V
    .locals 3

    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "PROXY_PACKAGE"

    const-string v2, "io.flutter.plugins.inapppurchase"

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/d;->e:Lio/flutter/plugins/inapppurchase/g0;

    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {v0, p1}, Lio/flutter/plugins/inapppurchase/g0;->J(Landroid/app/Activity;)V

    return-void
.end method

.method public onAttachedToEngine(Lx6/a$b;)V
    .locals 1

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object v0

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, v0, p1}, Lio/flutter/plugins/inapppurchase/d;->a(Lf7/c;Landroid/content/Context;)V

    return-void
.end method

.method public onDetachedFromActivity()V
    .locals 2

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/d;->e:Lio/flutter/plugins/inapppurchase/g0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/g0;->J(Landroid/app/Activity;)V

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/d;->e:Lio/flutter/plugins/inapppurchase/g0;

    invoke-virtual {v0}, Lio/flutter/plugins/inapppurchase/g0;->I()V

    return-void
.end method

.method public onDetachedFromActivityForConfigChanges()V
    .locals 2

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/d;->e:Lio/flutter/plugins/inapppurchase/g0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/g0;->J(Landroid/app/Activity;)V

    return-void
.end method

.method public onDetachedFromEngine(Lx6/a$b;)V
    .locals 0

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object p1

    invoke-direct {p0, p1}, Lio/flutter/plugins/inapppurchase/d;->b(Lf7/c;)V

    return-void
.end method

.method public onReattachedToActivityForConfigChanges(Ly6/c;)V
    .locals 0

    invoke-virtual {p0, p1}, Lio/flutter/plugins/inapppurchase/d;->onAttachedToActivity(Ly6/c;)V

    return-void
.end method
