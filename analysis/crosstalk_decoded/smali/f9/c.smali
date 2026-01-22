.class public Lf9/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field protected static b:Lf9/c;


# instance fields
.field private final a:Lk9/o;


# direct methods
.method protected constructor <init>(Lk9/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf9/c;->a:Lk9/o;

    return-void
.end method

.method public static m()Lf9/c;
    .locals 2

    sget-object v0, Lf9/c;->b:Lf9/c;

    if-nez v0, :cond_0

    new-instance v0, Lf9/c;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    invoke-direct {v0, v1}, Lf9/c;-><init>(Lk9/o;)V

    sput-object v0, Lf9/c;->b:Lf9/c;

    :cond_0
    sget-object v0, Lf9/c;->b:Lf9/c;

    return-object v0
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .locals 0

    invoke-virtual {p0, p1}, Lf9/c;->i(Landroid/content/Context;)V

    invoke-virtual {p0, p1}, Lf9/c;->b(Landroid/content/Context;)V

    return-void
.end method

.method public b(Landroid/content/Context;)V
    .locals 0

    invoke-static {p1}, Lj9/e;->k(Landroid/content/Context;)V

    return-void
.end method

.method public c(Landroid/content/Context;Ljava/lang/Integer;)Z
    .locals 3

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ltz v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lf9/c;->f(Landroid/content/Context;Ljava/lang/Integer;)Z

    invoke-virtual {p0, p1, p2}, Lf9/c;->j(Landroid/content/Context;Ljava/lang/Integer;)Z

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid notification id"

    const-string v2, "arguments.invalid.notificationId"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public d(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lf9/c;->a:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lf9/c;->k(Landroid/content/Context;Ljava/lang/String;)Z

    invoke-virtual {p0, p1, p2}, Lf9/c;->g(Landroid/content/Context;Ljava/lang/String;)Z

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid channel key"

    const-string v2, "arguments.invalid.channelKey"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public e(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lf9/c;->a:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lf9/c;->l(Landroid/content/Context;Ljava/lang/String;)Z

    invoke-virtual {p0, p1, p2}, Lf9/c;->h(Landroid/content/Context;Ljava/lang/String;)Z

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid group key"

    const-string v2, "arguments.invalid.groupKey"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public f(Landroid/content/Context;Ljava/lang/Integer;)Z
    .locals 3

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ltz v0, :cond_0

    invoke-static {p1, p2}, Lj9/e;->m(Landroid/content/Context;Ljava/lang/Integer;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid notification id"

    const-string v2, "arguments.invalid.notificationId"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public g(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lf9/c;->a:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1, p2}, Lj9/e;->n(Landroid/content/Context;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid channel key"

    const-string v2, "arguments.invalid.channelKey"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public h(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lf9/c;->a:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1, p2}, Lj9/e;->o(Landroid/content/Context;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid group key"

    const-string v2, "arguments.invalid.groupKey"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public i(Landroid/content/Context;)V
    .locals 1

    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->c(Landroid/content/Context;)V

    return-void
.end method

.method public j(Landroid/content/Context;Ljava/lang/Integer;)Z
    .locals 3

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ltz v0, :cond_0

    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->d(Landroid/content/Context;Ljava/lang/Integer;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid notification id"

    const-string v2, "arguments.invalid.notificationId"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public k(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lf9/c;->a:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->e(Landroid/content/Context;Ljava/lang/String;)Z

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid channel key"

    const-string v2, "arguments.invalid.channelKey"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public l(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lf9/c;->a:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f(Landroid/content/Context;Ljava/lang/String;)Z

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "CancellationManager"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid group key"

    const-string v2, "arguments.invalid.groupKey"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method
