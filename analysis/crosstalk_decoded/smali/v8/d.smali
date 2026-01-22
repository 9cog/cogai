.class public abstract Lv8/d;
.super Lv8/a;
.source "SourceFile"


# static fields
.field static a:Ljava/lang/String; = "DismissedNotificationReceiver"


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


# virtual methods
.method public b(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v1, "DISMISSED_NOTIFICATION"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {}, Lt8/a;->D()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object v2

    invoke-virtual {v2, p1, p2, v0}, Lx8/d;->a(Landroid/content/Context;Landroid/content/Intent;Lme/carda/awesome_notifications/core/enumerators/k;)Lh9/a;

    move-result-object v1
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    if-nez v1, :cond_1

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lv8/d;->a:Ljava/lang/String;

    const-string p2, "The action received do not contain any awesome notification data and was discarded"

    invoke-static {p1, p2}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void

    :cond_1
    invoke-virtual {v1, v0}, Lh9/a;->f0(Lme/carda/awesome_notifications/core/enumerators/k;)V

    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object p2

    iget-object v0, v1, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p2, p1, v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->E(Landroid/content/Context;I)V

    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p2

    invoke-virtual {p2, p1, v1}, Lw8/a;->h(Landroid/content/Context;Lh9/a;)V

    :cond_2
    return-void
.end method
