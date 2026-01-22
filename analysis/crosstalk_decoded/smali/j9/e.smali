.class public Lj9/e;
.super Lj9/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj9/g<",
        "Ljava/util/Calendar;",
        ">;"
    }
.end annotation


# static fields
.field public static m:Ljava/lang/String; = "NotificationScheduler"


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

.field private final c:Lme/carda/awesome_notifications/core/enumerators/o;

.field private final d:Lme/carda/awesome_notifications/core/enumerators/k;

.field private e:Lg9/l;

.field private final f:Landroid/content/Intent;

.field private g:Ljava/lang/Boolean;

.field private h:Ljava/lang/Boolean;

.field private i:J

.field private j:J

.field private final k:Ljava/util/Calendar;

.field private final l:Ly8/c;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;Lg9/l;Landroid/content/Intent;ZLy8/c;)V
    .locals 2

    invoke-direct {p0}, Lj9/g;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, p0, Lj9/e;->g:Ljava/lang/Boolean;

    iput-object v0, p0, Lj9/e;->h:Ljava/lang/Boolean;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lj9/e;->i:J

    iput-wide v0, p0, Lj9/e;->j:J

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Lj9/e;->h:Ljava/lang/Boolean;

    iput-object p3, p0, Lj9/e;->c:Lme/carda/awesome_notifications/core/enumerators/o;

    iput-object p2, p0, Lj9/e;->d:Lme/carda/awesome_notifications/core/enumerators/k;

    iput-object p4, p0, Lj9/e;->e:Lg9/l;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide p1

    iput-wide p1, p0, Lj9/e;->i:J

    iput-object p5, p0, Lj9/e;->f:Landroid/content/Intent;

    iput-object p7, p0, Lj9/e;->l:Ly8/c;

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object p1

    iget-object p2, p4, Lg9/l;->l:Lg9/m;

    iget-object p2, p2, Lg9/m;->i:Ljava/util/TimeZone;

    invoke-virtual {p1, p2}, Lk9/d;->f(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    iput-object p1, p0, Lj9/e;->k:Ljava/util/Calendar;

    iget-object p1, p4, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->k:Ljava/lang/Integer;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-gez p1, :cond_1

    :cond_0
    iget-object p1, p4, Lg9/l;->k:Lg9/g;

    invoke-static {}, Lk9/i;->c()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iput-object p2, p1, Lg9/g;->k:Ljava/lang/Integer;

    :cond_1
    return-void
.end method

.method private static i(Landroid/content/Context;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lf9/r;->g(Landroid/content/Context;)Landroid/app/AlarmManager;

    move-result-object v0

    new-instance v1, Landroid/content/Intent;

    sget-object v2, Lt8/a;->k:Ljava/lang/Class;

    invoke-direct {v1, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    if-lt v2, v3, :cond_0

    const/high16 v2, 0xa000000

    goto :goto_0

    :cond_0
    const/high16 v2, 0x8000000

    :goto_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {p0, v3, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method private static j(Landroid/content/Context;Ljava/lang/Integer;)V
    .locals 3

    new-instance v0, Landroid/content/Intent;

    sget-object v1, Lt8/a;->k:Ljava/lang/Class;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt v1, v2, :cond_0

    const/high16 v1, 0xa000000

    goto :goto_0

    :cond_0
    const/high16 v1, 0x8000000

    :goto_0
    invoke-static {p0, p1, v0, v1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p1

    invoke-static {p0}, Lf9/r;->g(Landroid/content/Context;)Landroid/app/AlarmManager;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    return-void
.end method

.method public static k(Landroid/content/Context;)V
    .locals 1

    invoke-static {p0}, Lf9/r;->k(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    invoke-static {p0, v0}, Lj9/e;->i(Landroid/content/Context;Ljava/util/List;)V

    invoke-static {p0}, Lf9/r;->b(Landroid/content/Context;)V

    invoke-static {p0}, Lf9/r;->f(Landroid/content/Context;)V

    return-void
.end method

.method public static l(Landroid/content/Context;Lg9/l;)V
    .locals 1

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->k:Ljava/lang/Integer;

    invoke-static {p0, v0}, Lj9/e;->j(Landroid/content/Context;Ljava/lang/Integer;)V

    invoke-static {p0, p1}, Lf9/r;->p(Landroid/content/Context;Lg9/l;)Ljava/lang/Boolean;

    invoke-static {p0}, Lf9/r;->f(Landroid/content/Context;)V

    return-void
.end method

.method public static m(Landroid/content/Context;Ljava/lang/Integer;)V
    .locals 0

    invoke-static {p0, p1}, Lj9/e;->j(Landroid/content/Context;Ljava/lang/Integer;)V

    invoke-static {p0, p1}, Lf9/r;->c(Landroid/content/Context;Ljava/lang/Integer;)V

    invoke-static {p0}, Lf9/r;->f(Landroid/content/Context;)V

    return-void
.end method

.method public static n(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    invoke-static {p0, p1}, Lf9/r;->l(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    invoke-static {p0, v0}, Lj9/e;->i(Landroid/content/Context;Ljava/util/List;)V

    invoke-static {p0, p1}, Lf9/r;->d(Landroid/content/Context;Ljava/lang/String;)V

    invoke-static {p0}, Lf9/r;->f(Landroid/content/Context;)V

    return-void
.end method

.method public static o(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    invoke-static {p0, p1}, Lf9/r;->m(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    invoke-static {p0, v0}, Lj9/e;->i(Landroid/content/Context;Ljava/util/List;)V

    invoke-static {p0, p1}, Lf9/r;->e(Landroid/content/Context;Ljava/lang/String;)V

    invoke-static {p0}, Lf9/r;->f(Landroid/content/Context;)V

    return-void
.end method

.method public static q(Landroid/content/Context;Ljava/lang/Integer;)Z
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ltz v0, :cond_2

    new-instance v0, Landroid/content/Intent;

    sget-object v1, Lt8/a;->k:Ljava/lang/Class;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt v1, v2, :cond_0

    const/high16 v1, 0x22000000

    goto :goto_0

    :cond_0
    const/high16 v1, 0x20000000

    :goto_0
    invoke-static {p0, p1, v0, v1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    if-eqz p0, :cond_1

    const/4 p0, 0x1

    goto :goto_1

    :cond_1
    const/4 p0, 0x0

    :goto_1
    return p0

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p0

    sget-object p1, Lj9/e;->m:Ljava/lang/String;

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Scheduled notification Id is invalid"

    const-string v2, "arguments.invalid.notificationId"

    invoke-virtual {p0, p1, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p0

    throw p0
.end method

.method public static s(Landroid/content/Context;)V
    .locals 3

    invoke-static {p0}, Lf9/r;->k(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-static {p0, v1}, Lj9/e;->q(Landroid/content/Context;Ljava/lang/Integer;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p0, v1}, Lf9/r;->h(Landroid/content/Context;Ljava/lang/Integer;)Lg9/l;

    move-result-object v2

    if-nez v2, :cond_2

    invoke-static {p0, v1}, Lf9/r;->c(Landroid/content/Context;Ljava/lang/Integer;)V

    goto :goto_0

    :cond_2
    iget-object v1, v2, Lg9/l;->l:Lg9/m;

    invoke-virtual {v1}, Lg9/m;->U()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_3

    const/4 v1, 0x0

    invoke-static {p0, v2, v1, v1}, Lj9/e;->t(Landroid/content/Context;Lg9/l;Landroid/content/Intent;Ly8/c;)V

    goto :goto_0

    :cond_3
    invoke-static {p0, v2}, Lf9/r;->p(Landroid/content/Context;Lg9/l;)Ljava/lang/Boolean;

    goto :goto_0

    :cond_4
    return-void
.end method

.method public static t(Landroid/content/Context;Lg9/l;Landroid/content/Intent;Ly8/c;)V
    .locals 9

    if-eqz p1, :cond_0

    invoke-virtual {p1, p0}, Lg9/l;->Q(Landroid/content/Context;)V

    new-instance v8, Lj9/e;

    invoke-static {}, Lt8/a;->D()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v2

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v3, v0, Lg9/g;->Z:Lme/carda/awesome_notifications/core/enumerators/o;

    const/4 v6, 0x1

    move-object v0, v8

    move-object v1, p0

    move-object v4, p1

    move-object v5, p2

    move-object v7, p3

    invoke-direct/range {v0 .. v7}, Lj9/e;-><init>(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;Lg9/l;Landroid/content/Intent;ZLy8/c;)V

    invoke-virtual {v8, p1}, Lj9/g;->c(Lg9/l;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p0

    sget-object p1, Lj9/e;->m:Ljava/lang/String;

    const-string p2, "INVALID_ARGUMENTS"

    const-string p3, "Invalid notification content"

    const-string v0, "arguments.invalid.notificationModel"

    invoke-virtual {p0, p1, p2, p3, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p0

    throw p0
.end method

.method public static u(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/o;Lg9/l;Ly8/c;)V
    .locals 9

    if-eqz p2, :cond_0

    invoke-virtual {p2, p0}, Lg9/l;->Q(Landroid/content/Context;)V

    new-instance v8, Lj9/e;

    invoke-static {}, Lt8/a;->D()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v2

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, v8

    move-object v1, p0

    move-object v3, p1

    move-object v4, p2

    move-object v7, p3

    invoke-direct/range {v0 .. v7}, Lj9/e;-><init>(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;Lg9/l;Landroid/content/Intent;ZLy8/c;)V

    invoke-virtual {v8, p2}, Lj9/g;->c(Lg9/l;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p0

    sget-object p1, Lj9/e;->m:Ljava/lang/String;

    const-string p2, "INVALID_ARGUMENTS"

    const-string p3, "Invalid notification content"

    const-string v0, "arguments.invalid.notificationModel"

    invoke-virtual {p0, p1, p2, p3, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p0

    throw p0
.end method

.method private v(Landroid/content/Context;Lg9/l;Ljava/util/Calendar;)Lg9/l;
    .locals 4

    if-eqz p3, :cond_1

    invoke-virtual {p2}, Lg9/l;->O()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Landroid/content/Intent;

    sget-object v2, Lt8/a;->k:Ljava/lang/Class;

    invoke-direct {v1, p1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v2, p2, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->k:Ljava/lang/Integer;

    const-string v3, "id"

    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v2, "notificationJson"

    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p2, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    if-lt v2, v3, :cond_0

    const/high16 v2, 0xa000000

    goto :goto_0

    :cond_0
    const/high16 v2, 0x8000000

    :goto_0
    invoke-static {p1, v0, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v0

    invoke-direct {p0, p1, p2, p3, v0}, Lj9/e;->w(Landroid/content/Context;Lg9/l;Ljava/util/Calendar;Landroid/app/PendingIntent;)V

    return-object p2

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private w(Landroid/content/Context;Lg9/l;Ljava/util/Calendar;Landroid/app/PendingIntent;)V
    .locals 8

    iget-object v0, p2, Lg9/l;->l:Lg9/m;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {p1}, Lf9/r;->g(Landroid/content/Context;)Landroid/app/AlarmManager;

    move-result-object v1

    invoke-virtual {p3}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v3

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p1

    iget-object p3, p2, Lg9/l;->l:Lg9/m;

    iget-object p3, p3, Lg9/m;->m:Ljava/lang/Boolean;

    invoke-virtual {p1, p3}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    const/16 p3, 0x17

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    invoke-static {v1}, Lf9/r;->i(Landroid/app/AlarmManager;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p2, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->e0:Lme/carda/awesome_notifications/core/enumerators/h;

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/h;->Alarm:Lme/carda/awesome_notifications/core/enumerators/h;

    if-ne p1, v2, :cond_1

    new-instance p1, Landroid/app/AlarmManager$AlarmClockInfo;

    invoke-direct {p1, v3, v4, p4}, Landroid/app/AlarmManager$AlarmClockInfo;-><init>(JLandroid/app/PendingIntent;)V

    invoke-virtual {v1, p1, p4}, Landroid/app/AlarmManager;->setAlarmClock(Landroid/app/AlarmManager$AlarmClockInfo;Landroid/app/PendingIntent;)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p1

    iget-object p2, p2, Lg9/l;->l:Lg9/m;

    iget-object p2, p2, Lg9/m;->l:Ljava/lang/Boolean;

    invoke-virtual {p1, p2}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    if-eqz p1, :cond_2

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt p1, p3, :cond_2

    invoke-static {v1, v0, v3, v4, p4}, Lj9/c;->a(Landroid/app/AlarmManager;IJLandroid/app/PendingIntent;)V

    return-void

    :cond_2
    invoke-virtual {v1, v0, v3, v4, p4}, Landroid/app/AlarmManager;->setExact(IJLandroid/app/PendingIntent;)V

    :goto_0
    return-void

    :cond_3
    iget-object p1, p2, Lg9/l;->l:Lg9/m;

    iget-object v2, p1, Lg9/m;->n:Ljava/lang/Integer;

    if-nez v2, :cond_4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, p1, Lg9/m;->n:Ljava/lang/Integer;

    :cond_4
    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p1

    iget-object v2, p2, Lg9/l;->l:Lg9/m;

    iget-object v2, v2, Lg9/m;->l:Ljava/lang/Boolean;

    invoke-virtual {p1, v2}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    if-eqz p1, :cond_5

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt p1, p3, :cond_5

    invoke-static {v1, v0, v3, v4, p4}, Lj9/d;->a(Landroid/app/AlarmManager;IJLandroid/app/PendingIntent;)V

    return-void

    :cond_5
    const/4 v2, 0x1

    iget-object p1, p2, Lg9/l;->l:Lg9/m;

    iget-object p1, p1, Lg9/m;->n:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    int-to-long v5, p1

    move-object v7, p4

    invoke-virtual/range {v1 .. v7}, Landroid/app/AlarmManager;->setWindow(IJJLandroid/app/PendingIntent;)V

    return-void
.end method


# virtual methods
.method protected bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lj9/e;->p()Ljava/util/Calendar;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/util/Calendar;

    invoke-virtual {p0, p1}, Lj9/e;->r(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic h(Ljava/lang/Object;Lb9/a;)V
    .locals 0

    check-cast p1, Ljava/util/Calendar;

    invoke-virtual {p0, p1, p2}, Lj9/e;->x(Ljava/util/Calendar;Lb9/a;)V

    return-void
.end method

.method protected p()Ljava/util/Calendar;
    .locals 5

    iget-object v0, p0, Lj9/e;->e:Lg9/l;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    iget-object v2, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    iget-object v3, p0, Lj9/e;->e:Lg9/l;

    iget-object v3, v3, Lg9/l;->k:Lg9/g;

    iget-object v3, v3, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v0, v2, v3}, Lf9/e;->i(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lj9/e;->e:Lg9/l;

    iget-object v2, v0, Lg9/l;->l:Lg9/m;

    if-nez v2, :cond_0

    return-object v1

    :cond_0
    iget-object v0, v0, Lg9/l;->k:Lg9/g;

    iget-object v2, p0, Lj9/e;->d:Lme/carda/awesome_notifications/core/enumerators/k;

    iget-object v3, p0, Lj9/e;->c:Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-virtual {v0, v2, v3}, Lg9/g;->V(Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lj9/e;->g:Ljava/lang/Boolean;

    iget-object v0, p0, Lj9/e;->e:Lg9/l;

    iget-object v0, v0, Lg9/l;->l:Lg9/m;

    iget-object v2, p0, Lj9/e;->k:Ljava/util/Calendar;

    invoke-virtual {v0, v2}, Lg9/m;->S(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v1, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    iget-object v2, p0, Lj9/e;->e:Lg9/l;

    invoke-direct {p0, v1, v2, v0}, Lj9/e;->v(Landroid/content/Context;Lg9/l;Ljava/util/Calendar;)Lg9/l;

    move-result-object v1

    iput-object v1, p0, Lj9/e;->e:Lg9/l;

    if-eqz v1, :cond_1

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v1, p0, Lj9/e;->g:Ljava/lang/Boolean;

    :cond_1
    return-object v0

    :cond_2
    iget-object v0, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v2, p0, Lj9/e;->e:Lg9/l;

    invoke-static {v0, v2}, Lj9/e;->l(Landroid/content/Context;Lg9/l;)V

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-virtual {v0}, Lk9/d;->j()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Date is not more valid. ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v2, Lj9/e;->m:Ljava/lang/String;

    invoke-static {v2, v0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    sget-object v1, Lj9/e;->m:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Channel \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lj9/e;->e:Lg9/l;

    iget-object v3, v3, Lg9/l;->k:Lg9/g;

    iget-object v3, v3, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\' do not exist or is disabled"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "insufficientPermissions.channel."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Lj9/e;->e:Lg9/l;

    iget-object v4, v4, Lg9/l;->k:Lg9/g;

    iget-object v4, v4, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "INVALID_ARGUMENTS"

    invoke-virtual {v0, v1, v4, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object v0

    throw v0

    :cond_4
    :goto_0
    return-object v1
.end method

.method protected r(Ljava/util/Calendar;)Ljava/util/Calendar;
    .locals 10

    iget-object v0, p0, Lj9/e;->e:Lg9/l;

    const-string v1, "ms"

    const-wide/32 v2, 0xf4240

    const-wide/16 v4, 0x0

    if-eqz v0, :cond_5

    if-eqz p1, :cond_4

    iget-object v0, p0, Lj9/e;->g:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v6, p0, Lj9/e;->e:Lg9/l;

    invoke-static {v0, v6}, Lf9/r;->q(Landroid/content/Context;Lg9/l;)Ljava/lang/Boolean;

    iget-object v0, p0, Lj9/e;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object v0

    iget-object v6, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v6}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/content/Context;

    new-instance v7, Lh9/b;

    iget-object v8, p0, Lj9/e;->e:Lg9/l;

    iget-object v8, v8, Lg9/l;->k:Lg9/g;

    iget-object v9, p0, Lj9/e;->f:Landroid/content/Intent;

    invoke-direct {v7, v8, v9}, Lh9/b;-><init>(Lg9/g;Landroid/content/Intent;)V

    invoke-virtual {v0, v6, v7}, Lw8/a;->g(Landroid/content/Context;Lh9/b;)V

    sget-object v0, Lj9/e;->m:Ljava/lang/String;

    const-string v6, "Scheduled created"

    invoke-static {v0, v6}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lf9/r;->f(Landroid/content/Context;)V

    iget-wide v6, p0, Lj9/e;->j:J

    cmp-long v0, v6, v4

    if-nez v0, :cond_1

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v4

    iput-wide v4, p0, Lj9/e;->j:J

    :cond_1
    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-wide v4, p0, Lj9/e;->j:J

    iget-wide v6, p0, Lj9/e;->i:J

    sub-long/2addr v4, v6

    div-long/2addr v4, v2

    sget-object v0, Lj9/e;->m:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Notification "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lj9/e;->h:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    const-string v3, "rescheduled"

    goto :goto_0

    :cond_2
    const-string v3, "scheduled"

    :goto_0
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " in "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    return-object p1

    :cond_4
    iget-object p1, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iget-object v0, p0, Lj9/e;->e:Lg9/l;

    invoke-static {p1, v0}, Lf9/r;->p(Landroid/content/Context;Lg9/l;)Ljava/lang/Boolean;

    iget-object p1, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iget-object v0, p0, Lj9/e;->e:Lg9/l;

    iget-object v0, v0, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->k:Ljava/lang/Integer;

    invoke-static {p1, v0}, Lj9/e;->j(Landroid/content/Context;Ljava/lang/Integer;)V

    sget-object p1, Lj9/e;->m:Ljava/lang/String;

    const-string v0, "Scheduled removed"

    invoke-static {p1, v0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lj9/e;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-static {p1}, Lf9/r;->f(Landroid/content/Context;)V

    :cond_5
    iget-wide v6, p0, Lj9/e;->j:J

    cmp-long p1, v6, v4

    if-nez p1, :cond_6

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v4

    iput-wide v4, p0, Lj9/e;->j:J

    :cond_6
    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_7

    iget-wide v4, p0, Lj9/e;->j:J

    iget-wide v6, p0, Lj9/e;->i:J

    sub-long/2addr v4, v6

    div-long/2addr v4, v2

    sget-object p1, Lj9/e;->m:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Notification schedule removed in "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_7
    const/4 p1, 0x0

    return-object p1
.end method

.method protected x(Ljava/util/Calendar;Lb9/a;)V
    .locals 1

    iget-object p1, p0, Lj9/e;->l:Ly8/c;

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-interface {p1, v0, p2}, Ly8/c;->a(ZLb9/a;)V

    :cond_1
    return-void
.end method
