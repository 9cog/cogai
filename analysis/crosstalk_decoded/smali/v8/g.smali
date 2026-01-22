.class public abstract Lv8/g;
.super Lv8/a;
.source "SourceFile"


# static fields
.field static a:Ljava/lang/String; = "ScheduledNotificationReceiver"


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
    .locals 4

    const-string v0, "notificationJson"

    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    invoke-virtual {v1, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_2

    :try_start_0
    new-instance v1, Lg9/l;

    invoke-direct {v1}, Lg9/l;-><init>()V

    invoke-virtual {v1, v0}, Lg9/l;->W(Ljava/lang/String;)Lg9/l;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object v1

    invoke-static {}, Lt8/a;->D()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v0, v3}, Lj9/f;->l(Landroid/content/Context;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/k;Lg9/l;Ly8/c;)V

    iget-object v1, v0, Lg9/l;->l:Lg9/m;

    iget-object v1, v1, Lg9/m;->k:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {p1, v0, p2, v3}, Lj9/e;->t(Landroid/content/Context;Lg9/l;Landroid/content/Intent;Ly8/c;)V

    goto :goto_0

    :cond_1
    invoke-static {p1, v0}, Lj9/e;->l(Landroid/content/Context;Lg9/l;)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p1, Lv8/g;->a:Ljava/lang/String;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Schedule "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " finished since repeat option is off"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_2
    :goto_0
    return-void
.end method
