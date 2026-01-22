.class public abstract Lv8/e;
.super Lv8/a;
.source "SourceFile"


# static fields
.field public static a:Ljava/lang/String; = "NotificationActionReceiver"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lv8/a;-><init>()V

    return-void
.end method

.method public static c(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Lv8/e;->d(Landroid/content/Context;Landroid/content/Intent;Z)V

    return-void
.end method

.method public static d(Landroid/content/Context;Landroid/content/Intent;Z)V
    .locals 6

    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lv8/e;->a:Ljava/lang/String;

    const-string v1, "New action received"

    invoke-static {v0, v1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object v0

    invoke-static {}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->a()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {v0, p0, p1, v1}, Lx8/d;->a(Landroid/content/Context;Landroid/content/Intent;Lme/carda/awesome_notifications/core/enumerators/k;)Lh9/a;

    move-result-object v2
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    invoke-virtual {v3}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    if-nez v2, :cond_2

    sget-object p0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_1

    sget-object p0, Lv8/e;->a:Ljava/lang/String;

    const-string p1, "The action received do not contain any awesome notification data and was discarded"

    invoke-static {p0, p1}, Le9/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void

    :cond_2
    iget-object v3, v2, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v4, Lme/carda/awesome_notifications/core/enumerators/a;->DismissAction:Lme/carda/awesome_notifications/core/enumerators/a;

    if-ne v3, v4, :cond_3

    invoke-virtual {v2, v1}, Lh9/a;->f0(Lme/carda/awesome_notifications/core/enumerators/k;)V

    goto :goto_1

    :cond_3
    invoke-virtual {v2, v1}, Lh9/a;->g0(Lme/carda/awesome_notifications/core/enumerators/k;)V

    :goto_1
    iget-object v3, v2, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    const/4 v5, 0x1

    if-eq v3, v4, :cond_5

    invoke-virtual {v0, v2}, Lx8/d;->r(Lh9/a;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    const/4 v0, 0x0

    goto :goto_3

    :cond_5
    :goto_2
    const/4 v0, 0x1

    :goto_3
    if-eqz v0, :cond_7

    iget-object v0, v2, Lg9/g;->Z:Lme/carda/awesome_notifications/core/enumerators/o;

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/o;->ForegroundService:Lme/carda/awesome_notifications/core/enumerators/o;

    if-ne v0, v3, :cond_6

    iget-object v0, v2, Lg9/g;->k:Ljava/lang/Integer;

    invoke-static {v0}, Lme/carda/awesome_notifications/core/services/ForegroundService;->c(Ljava/lang/Integer;)V

    goto :goto_4

    :cond_6
    invoke-static {p0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v0

    iget-object v3, v2, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v0, p0, v3}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->d(Landroid/content/Context;Ljava/lang/Integer;)V

    goto :goto_4

    :cond_7
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v0

    iget-object v3, v2, Lh9/a;->h0:Ljava/lang/String;

    invoke-virtual {v0, v3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, v2, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/a;->KeepOnTop:Lme/carda/awesome_notifications/core/enumerators/a;

    if-eq v0, v3, :cond_8

    invoke-static {p0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->b(Landroid/content/Context;)V

    :cond_8
    :goto_4
    :try_start_1
    sget-object v0, Lv8/e$a;->a:[I

    iget-object v3, v2, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v0, v0, v3

    if-eq v0, v5, :cond_f

    const/4 p2, 0x2

    if-eq v0, p2, :cond_d

    const/4 p2, 0x3

    if-eq v0, p2, :cond_b

    const/4 p2, 0x4

    if-eq v0, p2, :cond_a

    const/4 p1, 0x5

    if-eq v0, p1, :cond_9

    goto :goto_6

    :cond_9
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p1

    invoke-virtual {p1, p0, v2}, Lw8/a;->h(Landroid/content/Context;Lh9/a;)V

    goto :goto_6

    :cond_a
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p2

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, p0, v0, v2, p1}, Lw8/a;->b(Landroid/content/Context;Ljava/lang/String;Lh9/a;Landroid/content/Intent;)V

    goto :goto_6

    :cond_b
    sget-object p2, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    if-eq v1, p2, :cond_c

    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p1

    invoke-virtual {p1, p0, v2}, Lw8/a;->j(Landroid/content/Context;Lh9/a;)V

    goto :goto_6

    :cond_c
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p2

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    :goto_5
    invoke-virtual {p2, p0, v0, v2, p1}, Lw8/a;->a(Landroid/content/Context;Ljava/lang/String;Lh9/a;Landroid/content/Intent;)V

    goto :goto_6

    :cond_d
    sget-object p2, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    if-eq v1, p2, :cond_e

    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p1

    invoke-virtual {p1, p0, v2}, Lw8/a;->e(Landroid/content/Context;Lh9/a;)V

    goto :goto_6

    :cond_e
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p2

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    goto :goto_5

    :cond_f
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p1

    invoke-virtual {p1, p0, v2, p2}, Lw8/a;->f(Landroid/content/Context;Lh9/a;Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_6

    :catch_1
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_6
    return-void
.end method


# virtual methods
.method public b(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    invoke-static {p1, p2}, Lv8/e;->c(Landroid/content/Context;Landroid/content/Intent;)V

    return-void
.end method
