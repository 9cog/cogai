.class public Lme/carda/awesome_notifications/core/services/ForegroundService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lme/carda/awesome_notifications/core/services/ForegroundService$b;
    }
.end annotation


# static fields
.field private static final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lme/carda/awesome_notifications/core/services/ForegroundService;",
            ">;"
        }
    .end annotation
.end field

.field private static final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lme/carda/awesome_notifications/core/services/ForegroundService$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lme/carda/awesome_notifications/core/services/ForegroundService;->e:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lme/carda/awesome_notifications/core/services/ForegroundService;->f:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    return-void
.end method

.method static synthetic a()Ljava/util/Map;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/services/ForegroundService;->e:Ljava/util/Map;

    return-object v0
.end method

.method public static b(Landroid/content/Context;Lg9/l;Lme/carda/awesome_notifications/core/enumerators/d;Lme/carda/awesome_notifications/core/enumerators/c;)V
    .locals 1

    new-instance v0, Lme/carda/awesome_notifications/core/services/ForegroundService$b;

    invoke-direct {v0, p1, p2, p3}, Lme/carda/awesome_notifications/core/services/ForegroundService$b;-><init>(Lg9/l;Lme/carda/awesome_notifications/core/enumerators/d;Lme/carda/awesome_notifications/core/enumerators/c;)V

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    sget-object p2, Lme/carda/awesome_notifications/core/services/ForegroundService;->f:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p2, p3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Landroid/content/Intent;

    const-class p3, Lme/carda/awesome_notifications/core/services/ForegroundService;

    invoke-direct {p2, p0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p3, "me.carda.awesome_notifications.notifications.system.services.ForegroundService$StartParameter"

    invoke-virtual {p2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p3, 0x1a

    if-lt p1, p3, :cond_0

    invoke-static {p0, p2}, Landroidx/core/content/e;->a(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    :goto_0
    return-void
.end method

.method public static c(Ljava/lang/Integer;)V
    .locals 3

    sget-object v0, Lme/carda/awesome_notifications/core/services/ForegroundService;->e:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lme/carda/awesome_notifications/core/services/ForegroundService;

    const-string v1, "Foreground service "

    const-string v2, "ForegroundService"

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V

    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " id stopped"

    goto :goto_0

    :cond_0
    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " id not found"

    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 2

    const-string p2, "me.carda.awesome_notifications.notifications.system.services.ForegroundService$StartParameter"

    const/4 p3, -0x1

    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p1

    sget-object p2, Lme/carda/awesome_notifications/core/services/ForegroundService;->f:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lme/carda/awesome_notifications/core/services/ForegroundService$b;

    if-eq p1, p3, :cond_1

    if-eqz p2, :cond_1

    iget-object p1, p2, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->e:Lg9/l;

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    sget-object p3, Lme/carda/awesome_notifications/core/services/ForegroundService;->e:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p3, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lme/carda/awesome_notifications/core/services/ForegroundService;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V

    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p3, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object p3

    invoke-static {}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->a()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v0

    new-instance v1, Lme/carda/awesome_notifications/core/services/ForegroundService$a;

    invoke-direct {v1, p0, p1}, Lme/carda/awesome_notifications/core/services/ForegroundService$a;-><init>(Lme/carda/awesome_notifications/core/services/ForegroundService;I)V

    invoke-static {p0, p3, p2, v0, v1}, Lj9/b;->l(Landroid/content/Context;Lx8/d;Lme/carda/awesome_notifications/core/services/ForegroundService$b;Lme/carda/awesome_notifications/core/enumerators/k;Ly8/c;)V

    iget-object p1, p2, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->f:Lme/carda/awesome_notifications/core/enumerators/d;

    invoke-virtual {p1}, Lme/carda/awesome_notifications/core/enumerators/d;->k()I

    move-result p1
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    :cond_1
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    sget-object p1, Lme/carda/awesome_notifications/core/enumerators/d;->notStick:Lme/carda/awesome_notifications/core/enumerators/d;

    invoke-virtual {p1}, Lme/carda/awesome_notifications/core/enumerators/d;->k()I

    move-result p1

    return p1
.end method
