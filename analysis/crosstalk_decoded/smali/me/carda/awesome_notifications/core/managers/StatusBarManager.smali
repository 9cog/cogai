.class public Lme/carda/awesome_notifications/core/managers/StatusBarManager;
.super Landroid/service/notification/NotificationListenerService;
.source "SourceFile"


# static fields
.field private static i:Lme/carda/awesome_notifications/core/managers/StatusBarManager;


# instance fields
.field private final e:Lk9/o;

.field private final f:Landroid/content/SharedPreferences;

.field public final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/service/notification/NotificationListenerService;-><init>()V

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v0

    iput-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->e:Lk9/o;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "CancellationManager"

    invoke-virtual {v0, v2}, Lk9/o;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    const-string v0, "group"

    invoke-direct {p0, v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->q(Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    const-string v0, "channel"

    invoke-direct {p0, v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->q(Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lk9/o;)V
    .locals 2

    invoke-direct {p0}, Landroid/service/notification/NotificationListenerService;-><init>()V

    iput-object p2, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->e:Lk9/o;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "CancellationManager"

    invoke-virtual {p2, v1}, Lk9/o;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    iput-object p1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    const-string p1, "group"

    invoke-direct {p0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->q(Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    const-string p1, "channel"

    invoke-direct {p0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->q(Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    return-void
.end method

.method private A(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "cl:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    return-void
.end method

.method private C(Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->e:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_4

    iget-object v1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const/4 v2, 0x0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-direct {p0, v4}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, ""

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1

    iget-object v6, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    if-eqz v6, :cond_1

    const/4 v2, 0x1

    invoke-interface {v6, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_0

    iget-object v6, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v6, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_0
    iget-object v5, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v5, p1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    :goto_1
    invoke-direct {p0, v1, v4}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->t(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    const-string v3, "channel"

    invoke-direct {p0, v1, v3, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->F(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;)V

    if-eqz v2, :cond_3

    iget-object p1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    const-string v2, "group"

    invoke-direct {p0, v1, v2, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->F(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;)V

    :cond_3
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-object v0

    :cond_4
    const/4 p1, 0x0

    return-object p1
.end method

.method private F(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/SharedPreferences$Editor;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    new-instance v0, Lk5/e;

    invoke-direct {v0}, Lk5/e;-><init>()V

    invoke-virtual {v0, p3}, Lk5/e;->q(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    invoke-interface {p1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    return-void
.end method

.method private a()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const-string v0, "notification"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    invoke-static {v0}, Lf9/s;->a(Landroid/app/NotificationManager;)[Landroid/service/notification/StatusBarNotification;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v0, v3

    invoke-virtual {v4}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method private g(Landroid/content/Context;)Landroidx/core/app/c1;
    .locals 6

    :try_start_0
    invoke-static {p1}, Landroidx/core/app/c1;->f(Landroid/content/Context;)Landroidx/core/app/c1;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception v5

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    const-string v1, "CancellationManager"

    const-string v2, "MISSING_ARGUMENTS"

    const-string v3, "Notification Manager is not available"

    const-string v4, "arguments.required.notificationManager"

    invoke-virtual/range {v0 .. v5}, Lb9/b;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private i(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ic:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, ""

    invoke-interface {v0, p1, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private j(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ig:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, ""

    invoke-interface {v0, p1, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public static k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;
    .locals 2

    sget-object v0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->i:Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    if-nez v0, :cond_0

    new-instance v0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;-><init>(Landroid/content/Context;Lk9/o;)V

    sput-object v0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->i:Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    :cond_0
    sget-object p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->i:Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    return-object p0
.end method

.method private l(I)Z
    .locals 5

    const-string v0, "notification"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    invoke-static {v0}, Lf9/s;->a(Landroid/app/NotificationManager;)[Landroid/service/notification/StatusBarNotification;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v4, v0, v3

    invoke-virtual {v4}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v4

    if-ne v4, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return v2
.end method

.method private m(Landroid/content/Context;)Landroid/app/NotificationManager;
    .locals 6

    :try_start_0
    const-string v0, "notification"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/NotificationManager;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    move-object v5, p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    const-string v1, "CancellationManager"

    const-string v2, "MISSING_ARGUMENTS"

    const-string v3, "Notification Service is not available"

    const-string v4, "arguments.required.notificationService"

    invoke-virtual/range {v0 .. v5}, Lb9/b;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private o(Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "cl:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    invoke-interface {v0, p1, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    return p1
.end method

.method private q(Ljava/lang/String;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    const/4 v1, 0x0

    invoke-interface {v0, p1, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    return-object p1

    :cond_0
    new-instance v0, Lk5/e;

    invoke-direct {v0}, Lk5/e;-><init>()V

    new-instance v1, Lme/carda/awesome_notifications/core/managers/StatusBarManager$a;

    invoke-direct {v1, p0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager$a;-><init>(Lme/carda/awesome_notifications/core/managers/StatusBarManager;)V

    invoke-virtual {v1}, Lr5/a;->d()Ljava/lang/reflect/Type;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lk5/e;->h(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    return-object p1
.end method

.method private r(Lg9/l;I)V
    .locals 10

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->e:Lk9/o;

    iget-object v1, p1, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->s:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v6, ""

    if-nez v0, :cond_0

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->s:Ljava/lang/String;

    move-object v7, v0

    goto :goto_0

    :cond_0
    move-object v7, v6

    :goto_0
    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->e:Lk9/o;

    iget-object v1, p1, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->l:Ljava/lang/String;

    move-object v8, v0

    goto :goto_1

    :cond_1
    move-object v8, v6

    :goto_1
    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v9

    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v3, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    const-string v2, "channel"

    move-object v0, p0

    move-object v1, v9

    move-object v4, v8

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->s(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, v9, p2, v8}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->y(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v3, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    const-string v2, "group"

    move-object v0, p0

    move-object v1, v9

    move-object v4, v7

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->s(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, v9, p2, v7}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->z(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/j;->Default:Lme/carda/awesome_notifications/core/enumerators/j;

    if-eq p1, v0, :cond_4

    const/4 p1, 0x1

    goto :goto_2

    :cond_4
    const/4 p1, 0x0

    :goto_2
    invoke-direct {p0, v9, p2, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->A(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    invoke-interface {v9}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method private s(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/SharedPreferences$Editor;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-interface {p3, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :cond_0
    invoke-interface {v0, p5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v0, p5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    invoke-interface {p3, p4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0, p1, p2, p3}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->F(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method private t(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->u(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->v(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->w(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V

    return-void
.end method

.method private u(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "ic:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    return-void
.end method

.method private v(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "ig:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    return-void
.end method

.method private w(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "cl:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    return-void
.end method

.method private x()V
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    return-void
.end method

.method private y(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "ic:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    move-object v5, p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    const-string v1, "CancellationManager"

    const-string v2, "MISSING_ARGUMENTS"

    const-string v3, "Shared preferences is not available"

    const-string v4, "arguments.required.sharedPreferences"

    invoke-virtual/range {v0 .. v5}, Lb9/b;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private z(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "ig:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    return-void
.end method


# virtual methods
.method public B(Landroid/content/Context;Lg9/l;Landroid/app/Notification;)V
    .locals 2

    iget-object v0, p2, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-direct {p0, p2, v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->r(Lg9/l;I)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    invoke-direct {p0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->m(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object p1

    iget-object p2, p2, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p1, p2, p3}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g(Landroid/content/Context;)Landroidx/core/app/c1;

    move-result-object p1

    iget-object v0, p2, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->k:Ljava/lang/Integer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    iget-object p2, p2, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p1, v0, p2, p3}, Landroidx/core/app/c1;->i(Ljava/lang/String;ILandroid/app/Notification;)V

    :goto_0
    return-void
.end method

.method public D(Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->e:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_4

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-direct {p0, v3}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->i(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, ""

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    iget-object v5, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    if-eqz v5, :cond_1

    const/4 v1, 0x1

    invoke-interface {v5, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_0

    iget-object v5, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    invoke-interface {v5, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_0
    iget-object v6, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    invoke-interface {v6, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    :goto_1
    invoke-direct {p0, v0, v3}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->t(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    iget-object v2, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    const-string v3, "group"

    invoke-direct {p0, v0, v3, v2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->F(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;)V

    if-eqz v1, :cond_3

    iget-object v1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    const-string v2, "channel"

    invoke-direct {p0, v0, v2, v1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->F(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;)V

    :cond_3
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-object p1

    :cond_4
    const/4 p1, 0x0

    return-object p1
.end method

.method public E(Landroid/content/Context;I)V
    .locals 6

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    iget-object v3, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_1

    invoke-interface {v3, p2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object v4, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v4, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v4, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v4, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    iget-object v4, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    const-string v5, "group"

    invoke-direct {p0, v0, v5, v4}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->F(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;)V

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x18

    if-lt v4, v5, :cond_1

    invoke-direct {p0, v1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->o(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v1

    const/4 v4, 0x1

    if-ne v1, v4, :cond_1

    const/4 v1, 0x0

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p0, p1, v1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->d(Landroid/content/Context;Ljava/lang/Integer;)V

    :cond_1
    invoke-direct {p0, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->i(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_3

    invoke-interface {v1, p2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    iget-object v2, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    invoke-interface {v2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    iget-object p1, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h:Ljava/util/Map;

    const-string v1, "channel"

    invoke-direct {p0, v0, v1, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->F(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/util/Map;)V

    :cond_3
    invoke-direct {p0, v0, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->t(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public b(Landroid/content/Context;)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-ge v0, v1, :cond_0

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.CLOSE_SYSTEM_DIALOGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    :cond_0
    return-void
.end method

.method public c(Landroid/content/Context;)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    invoke-direct {p0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g(Landroid/content/Context;)Landroidx/core/app/c1;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/core/app/c1;->d()V

    goto :goto_0

    :cond_0
    const-string v0, "notification"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/NotificationManager;

    invoke-virtual {p1}, Landroid/app/NotificationManager;->cancelAll()V

    :goto_0
    invoke-direct {p0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->x()V

    return-void
.end method

.method public d(Landroid/content/Context;Ljava/lang/Integer;)V
    .locals 4

    invoke-virtual {p2}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-lt v2, v3, :cond_0

    invoke-direct {p0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->m(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object v2

    invoke-virtual {v2, v0, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    invoke-virtual {v2, v1}, Landroid/app/NotificationManager;->cancel(I)V

    invoke-direct {p0, v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :try_start_0
    invoke-virtual {p0, p1, v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->f(Landroid/content/Context;Ljava/lang/String;)Z
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g(Landroid/content/Context;)Landroidx/core/app/c1;

    move-result-object v2

    invoke-virtual {v2, v0, v1}, Landroidx/core/app/c1;->c(Ljava/lang/String;I)V

    invoke-virtual {v2, v1}, Landroidx/core/app/c1;->b(I)V

    :catch_0
    :cond_1
    :goto_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->E(Landroid/content/Context;I)V

    return-void
.end method

.method public e(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 2

    invoke-direct {p0, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->C(Ljava/lang/String;)Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p0, p1, v1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->d(Landroid/content/Context;Ljava/lang/Integer;)V

    goto :goto_0

    :cond_0
    if-eqz p2, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method public f(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 2

    invoke-virtual {p0, p2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->D(Ljava/lang/String;)Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p0, p1, v1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->d(Landroid/content/Context;Ljava/lang/Integer;)V

    goto :goto_0

    :cond_0
    if-eqz p2, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method public h()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    invoke-direct {p0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->a()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-static {p0}, Lz8/g;->n(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    const-string v1, "activeNotificationIds"

    invoke-virtual {v0, p0, v1}, Lz8/g;->h(Landroid/content/Context;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    return-object v0
.end method

.method public n(Ljava/lang/String;)Z
    .locals 2

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->e:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    return v1
.end method

.method public onNotificationPosted(Landroid/service/notification/StatusBarNotification;)V
    .locals 3

    invoke-static {p0}, Lz8/g;->n(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    invoke-virtual {p1}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object p1

    iget-object p1, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v1, "id"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "activeNotificationIds"

    invoke-virtual {v0, p0, v2, v1, p1}, Lz8/g;->K(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)Z

    return-void
.end method

.method public onNotificationRemoved(Landroid/service/notification/StatusBarNotification;)V
    .locals 2

    invoke-static {p0}, Lz8/g;->n(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    invoke-virtual {p1}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object p1

    iget-object p1, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v1, "id"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    const-string v1, "activeNotificationIds"

    invoke-virtual {v0, p0, v1, p1}, Lz8/g;->G(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public p(I)Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    invoke-direct {p0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->l(I)Z

    move-result p1

    return p1

    :cond_0
    invoke-static {p0}, Lz8/g;->n(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    const/4 v1, -0x1

    const-string v2, "activeNotificationIds"

    invoke-virtual {v0, p0, v2, p1, v1}, Lz8/g;->p(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I

    move-result p1

    if-ltz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
