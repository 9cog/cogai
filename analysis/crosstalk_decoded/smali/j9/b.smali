.class public Lj9/b;
.super Lj9/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj9/g<",
        "Lg9/l;",
        ">;"
    }
.end annotation


# static fields
.field public static k:Ljava/lang/String; = "NotificationSender"


# instance fields
.field private final b:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Lx8/d;

.field private final d:Lme/carda/awesome_notifications/core/services/ForegroundService$b;

.field private final e:Lme/carda/awesome_notifications/core/enumerators/o;

.field private final f:Lme/carda/awesome_notifications/core/enumerators/k;

.field private final g:Ly8/c;

.field private h:J

.field private i:J

.field private final j:Lk9/o;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lk9/o;Lme/carda/awesome_notifications/core/services/ForegroundService$b;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/k;Ly8/c;)V
    .locals 2

    invoke-direct {p0}, Lj9/g;-><init>()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lj9/b;->h:J

    iput-wide v0, p0, Lj9/b;->i:J

    if-eqz p3, :cond_0

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lj9/b;->b:Ljava/lang/ref/WeakReference;

    iput-object p3, p0, Lj9/b;->d:Lme/carda/awesome_notifications/core/services/ForegroundService$b;

    iput-object p6, p0, Lj9/b;->g:Ly8/c;

    iput-object p4, p0, Lj9/b;->c:Lx8/d;

    iput-object p5, p0, Lj9/b;->f:Lme/carda/awesome_notifications/core/enumerators/k;

    sget-object p1, Lme/carda/awesome_notifications/core/enumerators/o;->ForegroundService:Lme/carda/awesome_notifications/core/enumerators/o;

    iput-object p1, p0, Lj9/b;->e:Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide p3

    iput-wide p3, p0, Lj9/b;->h:J

    iput-object p2, p0, Lj9/b;->j:Lk9/o;

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    sget-object p2, Lj9/b;->k:Ljava/lang/String;

    const-string p3, "INVALID_ARGUMENTS"

    const-string p4, "Foreground service intent is invalid"

    const-string p5, "arguments.invalid.foreground.intent"

    invoke-virtual {p1, p2, p3, p4, p5}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public static l(Landroid/content/Context;Lx8/d;Lme/carda/awesome_notifications/core/services/ForegroundService$b;Lme/carda/awesome_notifications/core/enumerators/k;Ly8/c;)V
    .locals 8

    iget-object v0, p2, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->e:Lg9/l;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Lg9/l;->Q(Landroid/content/Context;)V

    new-instance v0, Lj9/b;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v3

    move-object v1, v0

    move-object v2, p0

    move-object v4, p2

    move-object v5, p1

    move-object v6, p3

    move-object v7, p4

    invoke-direct/range {v1 .. v7}, Lj9/b;-><init>(Landroid/content/Context;Lk9/o;Lme/carda/awesome_notifications/core/services/ForegroundService$b;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/k;Ly8/c;)V

    iget-object p0, p2, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->e:Lg9/l;

    invoke-virtual {v0, p0}, Lj9/g;->c(Lg9/l;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p0

    sget-object p1, Lj9/b;->k:Ljava/lang/String;

    const-string p2, "INVALID_ARGUMENTS"

    const-string p3, "Notification model is required"

    const-string p4, "arguments.invalid.foreground.notificationModel"

    invoke-virtual {p0, p1, p2, p3, p4}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method protected bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lj9/b;->i()Lg9/l;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lg9/l;

    invoke-virtual {p0, p1}, Lj9/b;->j(Lg9/l;)Lg9/l;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic h(Ljava/lang/Object;Lb9/a;)V
    .locals 0

    check-cast p1, Lg9/l;

    invoke-virtual {p0, p1, p2}, Lj9/b;->m(Lg9/l;Lb9/a;)V

    return-void
.end method

.method protected i()Lg9/l;
    .locals 5

    iget-object v0, p0, Lj9/b;->d:Lme/carda/awesome_notifications/core/services/ForegroundService$b;

    iget-object v0, v0, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->e:Lg9/l;

    iget-object v1, v0, Lg9/l;->k:Lg9/g;

    iget-object v2, p0, Lj9/b;->f:Lme/carda/awesome_notifications/core/enumerators/k;

    iget-object v3, p0, Lj9/b;->e:Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-virtual {v1, v2, v3}, Lg9/g;->V(Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;)Z

    iget-object v1, v0, Lg9/l;->k:Lg9/g;

    iget-object v2, p0, Lj9/b;->f:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {v1, v2}, Lg9/g;->W(Lme/carda/awesome_notifications/core/enumerators/k;)Z

    iget-object v1, p0, Lj9/b;->j:Lk9/o;

    iget-object v2, v0, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->m:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lj9/b;->j:Lk9/o;

    iget-object v2, v0, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->n:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    sget-object v1, Lj9/b;->k:Ljava/lang/String;

    const-string v2, "INVALID_ARGUMENTS"

    const-string v3, "A foreground service requires at least the title or body"

    const-string v4, "arguments.invalid.foreground.intent"

    invoke-virtual {v0, v1, v2, v3, v4}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object v0

    throw v0

    :cond_1
    :goto_0
    iget-object v1, p0, Lj9/b;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {p0, v1, v0}, Lj9/b;->k(Landroid/content/Context;Lg9/l;)Lg9/l;

    move-result-object v0

    return-object v0
.end method

.method protected j(Lg9/l;)Lg9/l;
    .locals 5

    if-eqz p1, :cond_1

    new-instance v0, Lh9/b;

    iget-object v1, p1, Lg9/l;->k:Lg9/g;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lh9/b;-><init>(Lg9/g;Landroid/content/Intent;)V

    iget-object v1, v0, Lg9/g;->c0:Lme/carda/awesome_notifications/core/enumerators/k;

    if-nez v1, :cond_0

    iget-object v1, p0, Lj9/b;->f:Lme/carda/awesome_notifications/core/enumerators/k;

    :cond_0
    iput-object v1, v0, Lg9/g;->c0:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object v1

    iget-object v2, p0, Lj9/b;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v1, v2, v0}, Lw8/a;->g(Landroid/content/Context;Lh9/b;)V

    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object v1

    iget-object v2, p0, Lj9/b;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v1, v2, v0}, Lw8/a;->i(Landroid/content/Context;Lh9/b;)V

    :cond_1
    iget-wide v0, p0, Lj9/b;->i:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_2

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Lj9/b;->i:J

    :cond_2
    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-wide v0, p0, Lj9/b;->i:J

    iget-wide v2, p0, Lj9/b;->h:J

    sub-long/2addr v0, v2

    const-wide/32 v2, 0xf4240

    div-long/2addr v0, v2

    sget-object v2, Lj9/b;->k:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Notification displayed in "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    return-object p1
.end method

.method public k(Landroid/content/Context;Lg9/l;)Lg9/l;
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Lt8/a;->D()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v1

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    if-eq v1, v2, :cond_1

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/k;->Foreground:Lme/carda/awesome_notifications/core/enumerators/k;

    if-ne v1, v2, :cond_0

    iget-object v2, p2, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->D:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_1

    :cond_0
    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/k;->Background:Lme/carda/awesome_notifications/core/enumerators/k;

    if-ne v1, v2, :cond_3

    iget-object v1, p2, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->E:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_3

    :cond_1
    iget-object v1, p0, Lj9/b;->c:Lx8/d;

    invoke-virtual {v1, p1, v0, p2}, Lx8/d;->e(Landroid/content/Context;Landroid/content/Intent;Lg9/l;)Landroid/app/Notification;

    move-result-object v1

    if-eqz v1, :cond_2

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_2

    iget-object v2, p0, Lj9/b;->d:Lme/carda/awesome_notifications/core/services/ForegroundService$b;

    iget-object v2, v2, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->g:Lme/carda/awesome_notifications/core/enumerators/c;

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/c;->none:Lme/carda/awesome_notifications/core/enumerators/c;

    if-eq v2, v3, :cond_2

    check-cast p1, Landroid/app/Service;

    iget-object v2, p2, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v3, p0, Lj9/b;->d:Lme/carda/awesome_notifications/core/services/ForegroundService$b;

    iget-object v3, v3, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->g:Lme/carda/awesome_notifications/core/enumerators/c;

    invoke-virtual {v3}, Lme/carda/awesome_notifications/core/enumerators/c;->k()I

    move-result v3

    invoke-static {p1, v2, v1, v3}, Lj9/a;->a(Landroid/app/Service;ILandroid/app/Notification;I)V

    goto :goto_0

    :cond_2
    check-cast p1, Landroid/app/Service;

    iget-object v2, p2, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {p1, v2, v1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_3
    :goto_0
    return-object p2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-object v0
.end method

.method protected m(Lg9/l;Lb9/a;)V
    .locals 1

    iget-object v0, p0, Lj9/b;->g:Ly8/c;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-interface {v0, p1, p2}, Ly8/c;->a(ZLb9/a;)V

    :cond_1
    return-void
.end method
