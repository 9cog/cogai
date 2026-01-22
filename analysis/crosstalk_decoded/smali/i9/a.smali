.class public abstract Li9/a;
.super Landroidx/core/app/p;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroidx/core/app/p;-><init>()V

    return-void
.end method

.method public static j(Landroid/content/Context;)Ljava/lang/Long;
    .locals 1

    invoke-static {p0}, Lf9/g;->f(Landroid/content/Context;)Lf9/g;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf9/g;->b(Landroid/content/Context;)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method public static k(Landroid/content/Context;)Ljava/lang/Long;
    .locals 1

    invoke-static {p0}, Lf9/g;->f(Landroid/content/Context;)Lf9/g;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf9/g;->c(Landroid/content/Context;)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method protected g(Landroid/content/Intent;)V
    .locals 9

    const-string v0, "BackgroundService"

    const-string v1, "A new Dart background service has started"

    invoke-static {v0, v1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0, p0}, Li9/a;->l(Landroid/content/Context;)V

    invoke-static {p0}, Lt8/a;->N(Landroid/content/Context;)V

    invoke-static {p0}, Li9/a;->k(Landroid/content/Context;)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v4, "BACKGROUND_EXECUTION_EXCEPTION"

    const-wide/16 v5, 0x0

    cmp-long v7, v2, v5

    if-nez v7, :cond_0

    :try_start_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v1, "A background message could not be handled in Dart because there is no onActionReceivedMethod handler registered."

    const-string v2, "arguments.invalid.dartCallback"

    invoke-virtual {p1, v0, v4, v1, v2}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {p0}, Li9/a;->j(Landroid/content/Context;)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    cmp-long v3, v7, v5

    if-nez v3, :cond_1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v1, "An action background message could not be handled in Dart because there is no silent dart background handler registered."

    const-string v2, "arguments.invalid.actionCallback"

    invoke-virtual {p1, v0, v4, v1, v2}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-static {p0, p1, v1, v2}, Lu8/a;->c(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Long;Ljava/lang/Long;)V
    :try_end_1
    .catch Lb9/a; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    move-object v5, p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    const-string v1, "BackgroundService"

    const-string v2, "BACKGROUND_EXECUTION_EXCEPTION"

    const-string v3, "A new Dart background service could not be executed"

    const-string v4, "arguments.invalid"

    invoke-virtual/range {v0 .. v5}, Lb9/b;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :catch_1
    :goto_0
    return-void
.end method

.method public abstract l(Landroid/content/Context;)V
.end method
