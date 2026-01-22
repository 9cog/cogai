.class public Lw8/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lw8/a;


# direct methods
.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static c()Lw8/a;
    .locals 1

    sget-object v0, Lw8/a;->a:Lw8/a;

    if-nez v0, :cond_0

    new-instance v0, Lw8/a;

    invoke-direct {v0}, Lw8/a;-><init>()V

    sput-object v0, Lw8/a;->a:Lw8/a;

    :cond_0
    sget-object v0, Lw8/a;->a:Lw8/a;

    return-object v0
.end method

.method private d()Z
    .locals 2

    invoke-static {}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->a()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v0

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    if-eq v0, v1, :cond_1

    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object v0

    invoke-virtual {v0}, Lv8/b;->d()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object v0

    invoke-virtual {v0}, Lv8/b;->e()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method


# virtual methods
.method public a(Landroid/content/Context;Ljava/lang/String;Lh9/a;Landroid/content/Intent;)V
    .locals 7

    sget-object v0, Lt8/a;->l:Ljava/lang/Class;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object v1

    sget-object v6, Lt8/a;->l:Ljava/lang/Class;

    move-object v2, p1

    move-object v3, p4

    move-object v4, p2

    move-object v5, p3

    invoke-virtual/range {v1 .. v6}, Lx8/d;->b(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lh9/a;Ljava/lang/Class;)Landroid/content/Intent;

    move-result-object p2

    sget-object p3, Lt8/a;->l:Ljava/lang/Class;

    const/16 p4, 0x2a

    invoke-static {p1, p3, p4, p2}, Landroidx/core/app/p;->d(Landroid/content/Context;Ljava/lang/Class;ILandroid/content/Intent;)V

    return-void
.end method

.method public b(Landroid/content/Context;Ljava/lang/String;Lh9/a;Landroid/content/Intent;)V
    .locals 6

    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object v0

    sget-object v5, Lt8/a;->l:Ljava/lang/Class;

    move-object v1, p1

    move-object v2, p4

    move-object v3, p2

    move-object v4, p3

    invoke-virtual/range {v0 .. v5}, Lx8/d;->b(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lh9/a;Ljava/lang/Class;)Landroid/content/Intent;

    move-result-object p2

    sget-object p3, Lt8/a;->l:Ljava/lang/Class;

    const/16 p4, 0x2a

    invoke-static {p1, p3, p4, p2}, Landroidx/core/app/p;->d(Landroid/content/Context;Ljava/lang/Class;ILandroid/content/Intent;)V

    return-void
.end method

.method public e(Landroid/content/Context;Lh9/a;)V
    .locals 2

    if-nez p2, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object v0

    const-string v1, "broadcast.awesome_notifications.BACKGROUND_ACTION"

    invoke-virtual {v0, p1, v1, p2}, Lv8/b;->a(Landroid/content/Context;Ljava/lang/String;Lh9/a;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public f(Landroid/content/Context;Lh9/a;Z)V
    .locals 1

    if-nez p2, :cond_0

    return-void

    :cond_0
    if-eqz p3, :cond_1

    :try_start_0
    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object p3

    invoke-virtual {p3, p1, p2}, Lf9/a;->k(Landroid/content/Context;Lh9/a;)V

    :cond_1
    invoke-direct {p0}, Lw8/a;->d()Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object p3

    invoke-virtual {p3, p1, p2}, Lf9/a;->j(Landroid/content/Context;Lh9/a;)Z

    goto :goto_0

    :cond_2
    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object p3

    const-string v0, "broadcast.awesome_notifications.DEFAULT_ACTION"

    invoke-virtual {p3, p1, v0, p2}, Lv8/b;->a(Landroid/content/Context;Ljava/lang/String;Lh9/a;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public g(Landroid/content/Context;Lh9/b;)V
    .locals 2

    if-nez p2, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-direct {p0}, Lw8/a;->d()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lf9/l;->b()Lf9/l;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lf9/l;->h(Landroid/content/Context;Lh9/b;)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object v0

    const-string v1, "broadcast.awesome_notifications.CREATED_NOTIFICATION"

    invoke-virtual {v0, p1, v1, p2}, Lv8/b;->b(Landroid/content/Context;Ljava/lang/String;Lh9/b;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public h(Landroid/content/Context;Lh9/a;)V
    .locals 2

    if-nez p2, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-direct {p0}, Lw8/a;->d()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lf9/l;->b()Lf9/l;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lf9/l;->i(Landroid/content/Context;Lh9/a;)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object v0

    const-string v1, "broadcast.awesome_notifications.DISMISSED_NOTIFICATION"

    invoke-virtual {v0, p1, v1, p2}, Lv8/b;->a(Landroid/content/Context;Ljava/lang/String;Lh9/a;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public i(Landroid/content/Context;Lh9/b;)V
    .locals 2

    if-nez p2, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-direct {p0}, Lw8/a;->d()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lf9/l;->b()Lf9/l;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lf9/l;->j(Landroid/content/Context;Lh9/b;)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object v0

    const-string v1, "broadcast.awesome_notifications.DISPLAYED_NOTIFICATION"

    invoke-virtual {v0, p1, v1, p2}, Lv8/b;->b(Landroid/content/Context;Ljava/lang/String;Lh9/b;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public j(Landroid/content/Context;Lh9/a;)V
    .locals 2

    if-nez p2, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object v0

    const-string v1, "broadcast.awesome_notifications.SILENT_ACTION"

    invoke-virtual {v0, p1, v1, p2}, Lv8/b;->a(Landroid/content/Context;Ljava/lang/String;Lh9/a;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method
