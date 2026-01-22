.class public final Lm6/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx6/a;
.implements Ly6/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm6/d$a;
    }
.end annotation


# static fields
.field public static final h:Lm6/d$a;


# instance fields
.field private e:Lm6/c;

.field private f:Ldev/fluttercommunity/plus/share/a;

.field private g:Lf7/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lm6/d$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lm6/d$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Lm6/d;->h:Lm6/d$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAttachedToActivity(Ly6/c;)V
    .locals 2

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lm6/d;->f:Ldev/fluttercommunity/plus/share/a;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const-string v0, "manager"

    invoke-static {v0}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    invoke-interface {p1, v0}, Ly6/c;->a(Lf7/m;)V

    iget-object v0, p0, Lm6/d;->e:Lm6/c;

    if-nez v0, :cond_1

    const-string v0, "share"

    invoke-static {v0}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {v1, p1}, Lm6/c;->l(Landroid/app/Activity;)V

    return-void
.end method

.method public onAttachedToEngine(Lx6/a$b;)V
    .locals 4

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lf7/k;

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object v1

    const-string v2, "dev.fluttercommunity.plus/share"

    invoke-direct {v0, v1, v2}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object v0, p0, Lm6/d;->g:Lf7/k;

    new-instance v0, Ldev/fluttercommunity/plus/share/a;

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getApplicationContext(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ldev/fluttercommunity/plus/share/a;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lm6/d;->f:Ldev/fluttercommunity/plus/share/a;

    new-instance v0, Lm6/c;

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, v2}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lm6/d;->f:Ldev/fluttercommunity/plus/share/a;

    const-string v2, "manager"

    const/4 v3, 0x0

    if-nez v1, :cond_0

    invoke-static {v2}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    move-object v1, v3

    :cond_0
    invoke-direct {v0, p1, v3, v1}, Lm6/c;-><init>(Landroid/content/Context;Landroid/app/Activity;Ldev/fluttercommunity/plus/share/a;)V

    iput-object v0, p0, Lm6/d;->e:Lm6/c;

    new-instance p1, Lm6/a;

    iget-object v1, p0, Lm6/d;->f:Ldev/fluttercommunity/plus/share/a;

    if-nez v1, :cond_1

    invoke-static {v2}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    move-object v1, v3

    :cond_1
    invoke-direct {p1, v0, v1}, Lm6/a;-><init>(Lm6/c;Ldev/fluttercommunity/plus/share/a;)V

    iget-object v0, p0, Lm6/d;->g:Lf7/k;

    if-nez v0, :cond_2

    const-string v0, "methodChannel"

    invoke-static {v0}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    move-object v3, v0

    :goto_0
    invoke-virtual {v3, p1}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method

.method public onDetachedFromActivity()V
    .locals 2

    iget-object v0, p0, Lm6/d;->e:Lm6/c;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const-string v0, "share"

    invoke-static {v0}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    invoke-virtual {v0, v1}, Lm6/c;->l(Landroid/app/Activity;)V

    return-void
.end method

.method public onDetachedFromActivityForConfigChanges()V
    .locals 0

    invoke-virtual {p0}, Lm6/d;->onDetachedFromActivity()V

    return-void
.end method

.method public onDetachedFromEngine(Lx6/a$b;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lm6/d;->g:Lf7/k;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const-string p1, "methodChannel"

    invoke-static {p1}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    move-object p1, v0

    :cond_0
    invoke-virtual {p1, v0}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method

.method public onReattachedToActivityForConfigChanges(Ly6/c;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lm6/d;->onAttachedToActivity(Ly6/c;)V

    return-void
.end method
