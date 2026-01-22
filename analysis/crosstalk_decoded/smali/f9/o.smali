.class public Lf9/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static f:Lf9/o;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lk9/o;

.field private final c:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Ly8/a;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lk9/o;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "PermissionManager"

    iput-object v0, p0, Lf9/o;->a:Ljava/lang/String;

    new-instance v0, Ljava/util/concurrent/LinkedBlockingDeque;

    invoke-direct {v0}, Ljava/util/concurrent/LinkedBlockingDeque;-><init>()V

    iput-object v0, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    new-instance v0, Lf9/o$a;

    invoke-direct {v0, p0}, Lf9/o$a;-><init>(Lf9/o;)V

    iput-object v0, p0, Lf9/o;->d:Ljava/util/List;

    new-instance v0, Lf9/o$b;

    invoke-direct {v0, p0}, Lf9/o$b;-><init>(Lf9/o;)V

    iput-object v0, p0, Lf9/o;->e:Ljava/util/List;

    iput-object p1, p0, Lf9/o;->b:Lk9/o;

    return-void
.end method

.method private B(Landroid/content/Context;Landroid/content/Intent;)Z
    .locals 3

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Activity permission action \'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' not found!"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "pageNotFound.permissionPage."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v1, "PermissionManager"

    const-string v2, "PAGE_NOT_FOUND"

    invoke-virtual {p1, v1, v2, v0, p2}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method private C(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/l;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v1

    invoke-virtual {v1, p1, p2}, Lf9/e;->g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;

    move-result-object p2

    if-nez p2, :cond_1

    return-void

    :cond_1
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lf9/o;->b:Lk9/o;

    invoke-virtual {v2, v0, v1}, Lk9/o;->b(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v2

    check-cast v2, Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-virtual {p0, p1, v2}, Lf9/o;->q(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/l;)Z

    move-result v2

    iget-object v3, p0, Lf9/o;->b:Lk9/o;

    invoke-virtual {v3, v0, v1}, Lk9/o;->b(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v1

    check-cast v1, Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-direct {p0, p2, v1, v2}, Lf9/o;->t(Lg9/f;Lme/carda/awesome_notifications/core/enumerators/l;Z)V

    goto :goto_0

    :cond_2
    :try_start_0
    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object p3

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p3, p1, p2, v0, v0}, Lf9/e;->o(Landroid/content/Context;Lg9/f;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lf9/e;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_1
    return-void
.end method

.method static synthetic a(Lf9/o;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lf9/o;->r(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V

    return-void
.end method

.method private d()V
    .locals 4

    iget-object v0, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "PermissionManager"

    const-string v1, "New permissions request found waiting for user response"

    invoke-static {v0, v1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const/4 v0, 0x3

    const/4 v1, 0x3

    :cond_2
    const/4 v2, 0x0

    :try_start_0
    iget-object v3, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v3}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ly8/a;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v2, v3

    goto :goto_0

    :catch_0
    add-int/lit8 v1, v1, -0x1

    :cond_3
    :goto_0
    if-eqz v2, :cond_4

    invoke-interface {v2}, Ly8/a;->a()V

    const/4 v1, 0x3

    :cond_4
    if-lez v1, :cond_5

    if-nez v2, :cond_2

    :cond_5
    return-void
.end method

.method public static e()Lf9/o;
    .locals 2

    sget-object v0, Lf9/o;->f:Lf9/o;

    if-nez v0, :cond_0

    new-instance v0, Lf9/o;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    invoke-direct {v0, v1}, Lf9/o;-><init>(Lk9/o;)V

    sput-object v0, Lf9/o;->f:Lf9/o;

    :cond_0
    sget-object v0, Lf9/o;->f:Lf9/o;

    return-object v0
.end method

.method private f(Lme/carda/awesome_notifications/core/enumerators/l;)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x0

    if-nez p1, :cond_1

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt p1, v1, :cond_0

    const-string p1, "android.permission.POST_NOTIFICATIONS"

    return-object p1

    :cond_0
    return-object v0

    :cond_1
    sget-object v1, Lf9/o$i;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_4

    const/4 v1, 0x6

    if-eq p1, v1, :cond_2

    return-object v0

    :cond_2
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt p1, v1, :cond_3

    const-string p1, "android.permission.USE_FULL_SCREEN_INTENT"

    return-object p1

    :cond_3
    return-object v0

    :cond_4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt p1, v1, :cond_5

    const-string p1, "android.permission.SCHEDULE_EXACT_ALARM"

    return-object p1

    :cond_5
    return-object v0
.end method

.method private g(Landroid/content/Context;)Z
    .locals 4

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const-string v2, "android.settings.APP_NOTIFICATION_SETTINGS"

    const/16 v3, 0x1a

    invoke-virtual {v0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    if-lt v1, v3, :cond_0

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "android.provider.extra.APP_PACKAGE"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "app_package"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    iget v1, v1, Landroid/content/pm/ApplicationInfo;->uid:I

    const-string v2, "app_uid"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    :goto_0
    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-direct {p0, p1, v0}, Lf9/o;->B(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result p1

    return p1
.end method

.method private h(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_2

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lf9/e;->d(Landroid/content/Context;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object v0

    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.settings.CHANNEL_NOTIFICATION_SETTINGS"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "android.provider.extra.APP_PACKAGE"

    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    const-string v2, "android.provider.extra.CHANNEL_ID"

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    move-result-object p2

    :goto_0
    invoke-virtual {v1, v2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lf9/o;->b:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    :goto_1
    const/high16 p2, 0x10000000

    invoke-virtual {v1, p2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-direct {p0, p1, v1}, Lf9/o;->B(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result p2

    if-eqz p2, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    invoke-direct {p0, p1}, Lf9/o;->g(Landroid/content/Context;)Z

    move-result p1

    return p1
.end method

.method private i(Landroid/content/Context;)Z
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-direct {p0, p1, v0}, Lf9/o;->B(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-direct {p0, p1}, Lf9/o;->g(Landroid/content/Context;)Z

    move-result p1

    return p1
.end method

.method private j(Landroid/content/Context;)Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v1, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "android.provider.extra.APP_PACKAGE"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "package:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-direct {p0, p1, v0}, Lf9/o;->B(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-direct {p0, p1}, Lf9/o;->g(Landroid/content/Context;)Z

    move-result p1

    return p1
.end method

.method private r(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ly8/d;",
            ")V"
        }
    .end annotation

    :try_start_0
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lf9/o;->b:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    move-object v0, p2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0, p1, v0, p3}, Lf9/o;->c(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Lf9/o;->C(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lf9/o;->c(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p3, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_2
    :goto_1
    invoke-interface {p4, p3}, Ly8/d;->a(Ljava/util/List;)V

    return-void
.end method

.method private t(Lg9/f;Lme/carda/awesome_notifications/core/enumerators/l;Z)V
    .locals 1

    sget-object v0, Lf9/o$i;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x2

    if-eq p2, v0, :cond_6

    const/4 v0, 0x3

    if-eq p2, v0, :cond_5

    const/4 v0, 0x5

    if-eq p2, v0, :cond_4

    const/4 v0, 0x7

    if-eq p2, v0, :cond_2

    const/16 v0, 0x8

    if-eq p2, v0, :cond_1

    const/16 v0, 0x9

    if-eq p2, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, p1, Lg9/f;->t:Ljava/lang/Boolean;

    goto :goto_0

    :cond_1
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, p1, Lg9/f;->r:Ljava/lang/Boolean;

    goto :goto_0

    :cond_2
    iget-object p2, p1, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p3, :cond_3

    sget-object p3, Lme/carda/awesome_notifications/core/enumerators/i;->High:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-ge p2, v0, :cond_7

    iput-object p3, p1, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    goto :goto_0

    :cond_3
    sget-object p3, Lme/carda/awesome_notifications/core/enumerators/i;->High:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    if-lt p2, p3, :cond_7

    sget-object p2, Lme/carda/awesome_notifications/core/enumerators/i;->Default:Lme/carda/awesome_notifications/core/enumerators/i;

    iput-object p2, p1, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    goto :goto_0

    :cond_4
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, p1, Lg9/f;->o:Ljava/lang/Boolean;

    goto :goto_0

    :cond_5
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, p1, Lg9/f;->l:Ljava/lang/Boolean;

    goto :goto_0

    :cond_6
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, p1, Lg9/f;->F:Ljava/lang/Boolean;

    :cond_7
    :goto_0
    return-void
.end method

.method private u(Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ly8/d;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ly8/d;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-interface {p5, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p5

    check-cast p5, [Ljava/lang/String;

    const/16 v0, 0x65

    invoke-static {p1, p5, v0}, Landroidx/core/app/c;->a(Landroid/app/Activity;[Ljava/lang/String;I)V

    iget-object p1, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    new-instance p5, Lf9/o$c;

    move-object v0, p5

    move-object v1, p0

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p6

    invoke-direct/range {v0 .. v5}, Lf9/o$c;-><init>(Lf9/o;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V

    invoke-interface {p1, p5}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private w(Landroid/content/Context;Ljava/lang/String;Lme/carda/awesome_notifications/core/enumerators/l;Ljava/util/List;Ly8/d;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Lme/carda/awesome_notifications/core/enumerators/l;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ly8/d;",
            ")V"
        }
    .end annotation

    if-nez p3, :cond_0

    :goto_0
    invoke-direct {p0, p1}, Lf9/o;->g(Landroid/content/Context;)Z

    move-result p3

    goto :goto_1

    :cond_0
    sget-object v0, Lf9/o$i;->a:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    aget p3, v0, p3

    packed-switch p3, :pswitch_data_0

    :pswitch_0
    goto :goto_0

    :pswitch_1
    invoke-direct {p0, p1}, Lf9/o;->i(Landroid/content/Context;)Z

    move-result p3

    goto :goto_1

    :pswitch_2
    invoke-direct {p0, p1, p2}, Lf9/o;->h(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p3

    goto :goto_1

    :pswitch_3
    invoke-direct {p0, p1}, Lf9/o;->j(Landroid/content/Context;)Z

    move-result p3

    :goto_1
    if-eqz p3, :cond_1

    iget-object p3, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    new-instance v6, Lf9/o$d;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lf9/o$d;-><init>(Lf9/o;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V

    invoke-interface {p3, v6}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_1
    invoke-direct {p0, p1, p2, p4, p5}, Lf9/o;->r(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V

    :goto_2
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method


# virtual methods
.method public A(Landroid/content/Context;Ly8/d;)V
    .locals 1

    invoke-direct {p0, p1}, Lf9/o;->j(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    new-instance v0, Lf9/o$g;

    invoke-direct {v0, p0, p2}, Lf9/o$g;-><init>(Lf9/o;Ly8/d;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2, p1}, Ly8/d;->a(Ljava/util/List;)V

    :goto_0
    return-void
.end method

.method public b(Landroid/content/Context;)Ljava/lang/Boolean;
    .locals 0

    invoke-static {p1}, Landroidx/core/app/c1;->f(Landroid/content/Context;)Landroidx/core/app/c1;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/core/app/c1;->a()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public c(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0, p1}, Lf9/o;->b(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_1
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lf9/o;->b:Lk9/o;

    const-class v3, Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-virtual {v2, v3, v1}, Lk9/o;->b(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v2

    check-cast v2, Lme/carda/awesome_notifications/core/enumerators/l;

    if-eqz v2, :cond_1

    invoke-virtual {p0, p1, v2}, Lf9/o;->q(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/l;)Z

    move-result v3

    if-eqz v3, :cond_1

    if-eqz p2, :cond_2

    invoke-virtual {p0, p1, p2, v2}, Lf9/o;->p(Landroid/content/Context;Ljava/lang/String;Lme/carda/awesome_notifications/core/enumerators/l;)Z

    move-result v2

    if-eqz v2, :cond_1

    :cond_2
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    return-object v0
.end method

.method public k(IILandroid/content/Intent;)Z
    .locals 0

    const/4 p2, 0x0

    const/16 p3, 0x65

    if-eq p1, p3, :cond_0

    return p2

    :cond_0
    invoke-direct {p0}, Lf9/o;->d()V

    return p2
.end method

.method public l(I[Ljava/lang/String;[I)Z
    .locals 0

    const/16 p2, 0x65

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-direct {p0}, Lf9/o;->d()V

    const/4 p1, 0x1

    return p1
.end method

.method public m(Landroid/content/Context;)Z
    .locals 3

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lf9/e;->f(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object p1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x1

    const/16 v2, 0x17

    if-lt v0, v2, :cond_1

    invoke-static {p1}, Lf9/n;->a(Landroid/app/NotificationManager;)I

    move-result p1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :cond_1
    :goto_0
    return v1
.end method

.method public n(Landroid/content/Context;)Z
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    const-string v0, "notification"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/NotificationManager;

    invoke-static {p1}, Lf9/m;->a(Landroid/app/NotificationManager;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public o(Landroid/content/Context;)Z
    .locals 1

    const-string v0, "notification"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/NotificationManager;

    invoke-static {p1}, Landroidx/core/app/a1;->a(Landroid/app/NotificationManager;)I

    move-result p1

    if-ltz p1, :cond_1

    const/4 v0, 0x3

    if-lt p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public p(Landroid/content/Context;Ljava/lang/String;Lme/carda/awesome_notifications/core/enumerators/l;)Z
    .locals 16

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x9

    const/16 v4, 0x8

    const/4 v5, 0x7

    const/4 v6, 0x5

    const/4 v7, 0x2

    const-string v8, "arguments.invalid.channel.key"

    const-string v9, " does not exist."

    const-string v10, "Channel "

    const-string v11, "INVALID_ARGUMENTS"

    const-string v12, "PermissionManager"

    const/4 v13, 0x3

    const/4 v15, 0x1

    const/16 v14, 0x1a

    if-lt v2, v14, :cond_a

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v2

    invoke-virtual {v2, v0, v1}, Lf9/e;->d(Landroid/content/Context;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/app/NotificationChannel;->getImportance()I

    move-result v1

    if-eqz v1, :cond_14

    sget-object v1, Lf9/o$i;->a:[I

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    if-eq v1, v7, :cond_8

    if-eq v1, v13, :cond_7

    if-eq v1, v6, :cond_5

    if-eq v1, v5, :cond_3

    if-eq v1, v4, :cond_1

    if-eq v1, v3, :cond_0

    return v15

    :cond_0
    invoke-virtual {v0}, Landroid/app/NotificationChannel;->shouldShowLights()Z

    move-result v0

    return v0

    :cond_1
    invoke-virtual {v0}, Landroid/app/NotificationChannel;->getImportance()I

    move-result v1

    if-lt v1, v13, :cond_2

    invoke-virtual {v0}, Landroid/app/NotificationChannel;->shouldVibrate()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v14, 0x1

    goto :goto_0

    :cond_2
    const/4 v14, 0x0

    :goto_0
    return v14

    :cond_3
    invoke-virtual {v0}, Landroid/app/NotificationChannel;->getImportance()I

    move-result v0

    const/4 v1, 0x4

    if-lt v0, v1, :cond_4

    const/4 v14, 0x1

    goto :goto_1

    :cond_4
    const/4 v14, 0x0

    :goto_1
    return v14

    :cond_5
    invoke-virtual {v0}, Landroid/app/NotificationChannel;->getImportance()I

    move-result v1

    if-lt v1, v13, :cond_6

    invoke-virtual {v0}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_6

    const/4 v14, 0x1

    goto :goto_2

    :cond_6
    const/4 v14, 0x0

    :goto_2
    return v14

    :cond_7
    invoke-virtual {v0}, Landroid/app/NotificationChannel;->canShowBadge()Z

    move-result v0

    return v0

    :cond_8
    invoke-virtual {v0}, Landroid/app/NotificationChannel;->canBypassDnd()Z

    move-result v0

    return v0

    :cond_9
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v12, v11, v1, v8}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object v0

    throw v0

    :cond_a
    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v2

    invoke-virtual {v2, v0, v1}, Lf9/e;->g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;

    move-result-object v0

    if-eqz v0, :cond_15

    iget-object v1, v0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/i;->None:Lme/carda/awesome_notifications/core/enumerators/i;

    if-eq v1, v2, :cond_14

    sget-object v1, Lf9/o$i;->a:[I

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    if-eq v1, v7, :cond_13

    if-eq v1, v13, :cond_12

    if-eq v1, v6, :cond_10

    if-eq v1, v5, :cond_e

    if-eq v1, v4, :cond_c

    if-eq v1, v3, :cond_b

    return v15

    :cond_b
    iget-object v0, v0, Lg9/f;->t:Ljava/lang/Boolean;

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_c
    iget-object v1, v0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/i;->Default:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-lt v1, v2, :cond_d

    iget-object v0, v0, Lg9/f;->r:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_d

    const/4 v14, 0x1

    goto :goto_4

    :cond_d
    const/4 v14, 0x0

    :goto_4
    return v14

    :cond_e
    iget-object v0, v0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/i;->High:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-lt v0, v1, :cond_f

    const/4 v14, 0x1

    goto :goto_5

    :cond_f
    const/4 v14, 0x0

    :goto_5
    return v14

    :cond_10
    iget-object v1, v0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/i;->Default:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-lt v1, v2, :cond_11

    iget-object v0, v0, Lg9/f;->o:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_11

    const/4 v14, 0x1

    goto :goto_6

    :cond_11
    const/4 v14, 0x0

    :goto_6
    return v14

    :cond_12
    iget-object v0, v0, Lg9/f;->l:Ljava/lang/Boolean;

    goto :goto_3

    :cond_13
    iget-object v0, v0, Lg9/f;->F:Ljava/lang/Boolean;

    goto :goto_3

    :cond_14
    const/4 v0, 0x0

    return v0

    :cond_15
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v12, v11, v1, v8}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object v0

    throw v0
.end method

.method public q(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/l;)Z
    .locals 3

    sget-object v0, Lf9/o$i;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_7

    const/4 v2, 0x2

    if-eq v0, v2, :cond_6

    const/4 v2, 0x3

    if-eq v0, v2, :cond_5

    const/4 v2, 0x4

    if-eq v0, v2, :cond_4

    const/4 v2, 0x5

    if-eq v0, v2, :cond_0

    goto :goto_0

    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x18

    if-lt v0, v2, :cond_1

    invoke-virtual {p0, p1}, Lf9/o;->o(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    invoke-direct {p0, p2}, Lf9/o;->f(Lme/carda/awesome_notifications/core/enumerators/l;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_2

    return v1

    :cond_2
    invoke-static {p1, p2}, Landroidx/core/content/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    :goto_1
    return v1

    :cond_4
    invoke-virtual {p0, p1}, Lf9/o;->n(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_5
    invoke-static {}, Lf9/b;->c()Lf9/b;

    invoke-static {}, Lf9/b;->c()Lf9/b;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/b;->g(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_6
    invoke-virtual {p0, p1}, Lf9/o;->m(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_7
    invoke-static {p1}, Lf9/r;->j(Landroid/content/Context;)Z

    move-result p1

    return p1
.end method

.method public s(Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ly8/d;",
            ")V"
        }
    .end annotation

    move-object v7, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v4, p4

    invoke-interface/range {p4 .. p4}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {p0, p2}, Lf9/o;->b(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x21

    if-lt v0, v5, :cond_0

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lf9/o;->f(Lme/carda/awesome_notifications/core/enumerators/l;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroidx/core/app/d;->a(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_0

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v4, p4

    move-object/from16 v6, p5

    invoke-direct/range {v0 .. v6}, Lf9/o;->u(Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ly8/d;)V

    return-void

    :cond_0
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p2

    move-object v2, p3

    move-object v3, v5

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Lf9/o;->w(Landroid/content/Context;Ljava/lang/String;Lme/carda/awesome_notifications/core/enumerators/l;Ljava/util/List;Ly8/d;)V

    return-void

    :cond_1
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p0, p2, p3, v5}, Lf9/o;->c(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v5, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    invoke-virtual {p0, p2, p3, v5}, Lf9/o;->v(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    iget-object v9, v7, Lf9/o;->b:Lk9/o;

    const-class v10, Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-virtual {v9, v10, v8}, Lk9/o;->b(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v8

    check-cast v8, Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-direct {p0, v8}, Lf9/o;->f(Lme/carda/awesome_notifications/core/enumerators/l;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_3

    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v11, 0x17

    if-lt v10, v11, :cond_3

    if-eqz v1, :cond_2

    invoke-static {p1, v9}, Landroidx/core/app/d;->a(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_2

    goto :goto_1

    :cond_2
    invoke-interface {v6, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    :goto_1
    move-object v0, p0

    move-object v1, p2

    move-object v2, p3

    move-object v3, v8

    move-object v4, v5

    move-object/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Lf9/o;->w(Landroid/content/Context;Ljava/lang/String;Lme/carda/awesome_notifications/core/enumerators/l;Ljava/util/List;Ly8/d;)V

    return-void

    :cond_4
    if-eqz v1, :cond_5

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, v5

    move-object v5, v6

    move-object/from16 v6, p5

    invoke-direct/range {v0 .. v6}, Lf9/o;->u(Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ly8/d;)V

    return-void

    :cond_5
    move-object/from16 v0, p5

    invoke-direct {p0, p2, p3, v4, v0}, Lf9/o;->r(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V

    return-void
.end method

.method public v(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lf9/o;->b(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    return-object p3

    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_1

    iget-object v0, p0, Lf9/o;->e:Ljava/util/List;

    invoke-interface {p3, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    invoke-virtual {p0, p1, p2, p3}, Lf9/o;->c(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p3, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, p0, Lf9/o;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {p3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    const/4 p3, 0x0

    invoke-virtual {p0, p1, p3, p2}, Lf9/o;->c(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    move-object p3, p2

    :goto_1
    return-object p3
.end method

.method public x(Landroid/content/Context;Ljava/lang/String;Ly8/d;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lf9/o;->h(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    new-instance p2, Lf9/o$f;

    invoke-direct {p2, p0, p3}, Lf9/o$f;-><init>(Lf9/o;Ly8/d;)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p3, p1}, Ly8/d;->a(Ljava/util/List;)V

    :goto_0
    return-void
.end method

.method public y(Landroid/content/Context;Ly8/d;)V
    .locals 1

    invoke-direct {p0, p1}, Lf9/o;->i(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    new-instance v0, Lf9/o$h;

    invoke-direct {v0, p0, p2}, Lf9/o$h;-><init>(Lf9/o;Ly8/d;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2, p1}, Ly8/d;->a(Ljava/util/List;)V

    :goto_0
    return-void
.end method

.method public z(Landroid/content/Context;Ly8/d;)V
    .locals 1

    invoke-direct {p0, p1}, Lf9/o;->g(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lf9/o;->c:Ljava/util/concurrent/BlockingQueue;

    new-instance v0, Lf9/o$e;

    invoke-direct {v0, p0, p2}, Lf9/o$e;-><init>(Lf9/o;Ly8/d;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2, p1}, Ly8/d;->a(Ljava/util/List;)V

    :goto_0
    return-void
.end method
