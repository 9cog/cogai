.class public Lg9/h;
.super Lg9/m;
.source "SourceFile"


# instance fields
.field public o:Ljava/util/Calendar;

.field public p:Ljava/util/Calendar;

.field public q:Ljava/lang/String;

.field public r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Calendar;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lg9/m;-><init>()V

    return-void
.end method

.method private Y(Ljava/util/Calendar;)Ljava/util/Calendar;
    .locals 4

    invoke-virtual {p1}, Ljava/util/Calendar;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Calendar;

    const/16 v0, 0xd

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Ljava/util/Calendar;->add(II)V

    const/16 v0, 0xe

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Ljava/util/Calendar;->set(II)V

    iget-object v0, p0, Lg9/h;->r:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Calendar;

    iget-object v3, p0, Lg9/h;->o:Ljava/util/Calendar;

    if-eqz v3, :cond_1

    invoke-virtual {v2, v3}, Ljava/util/Calendar;->before(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v2, p1}, Ljava/util/Calendar;->before(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_0

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {v2, v1}, Ljava/util/Calendar;->before(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    :cond_3
    move-object v1, v2

    goto :goto_0

    :cond_4
    return-object v1
.end method


# virtual methods
.method public O()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lg9/a;->N()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public P()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-super {p0}, Lg9/m;->P()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lg9/h;->o:Ljava/util/Calendar;

    const-string v2, "initialDateTime"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->H(Ljava/lang/String;Ljava/util/Map;Ljava/util/Calendar;)V

    iget-object v1, p0, Lg9/h;->p:Ljava/util/Calendar;

    const-string v2, "expirationDateTime"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->H(Ljava/lang/String;Ljava/util/Map;Ljava/util/Calendar;)V

    iget-object v1, p0, Lg9/h;->q:Ljava/lang/String;

    const-string v2, "crontabExpression"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/h;->r:Ljava/util/List;

    const-string v2, "preciseSchedules"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->I(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V

    return-object v0
.end method

.method public Q(Landroid/content/Context;)V
    .locals 4

    iget-object p1, p0, Lg9/a;->f:Lk9/o;

    iget-object v0, p0, Lg9/h;->q:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "NotificationCrontabModel"

    if-eqz p1, :cond_1

    iget-object p1, p0, Lg9/h;->r:Ljava/util/List;

    invoke-static {p1}, Lk9/k;->a(Ljava/util/List;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v2, "At least one schedule parameter is required"

    const-string v3, "arguments.required"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    :goto_0
    :try_start_0
    iget-object p1, p0, Lg9/h;->o:Ljava/util/Calendar;

    if-eqz p1, :cond_3

    iget-object v2, p0, Lg9/h;->p:Ljava/util/Calendar;

    if-eqz v2, :cond_3

    invoke-virtual {p1, v2}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lg9/h;->o:Ljava/util/Calendar;

    iget-object v2, p0, Lg9/h;->p:Ljava/util/Calendar;

    invoke-virtual {p1, v2}, Ljava/util/Calendar;->after(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v2, "Expiration date must be greater than initial date"

    const-string v3, "arguments.invalid.periodOrder"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_3
    :goto_1
    iget-object p1, p0, Lg9/h;->q:Ljava/lang/String;

    if-eqz p1, :cond_5

    invoke-static {p1}, Lc9/a;->w(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v2, "Schedule cron expression is invalid"

    const-string v3, "arguments.invalid.crontabExpression"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_5
    :goto_2
    return-void

    :catch_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v2, "Schedule time is invalid"

    const-string v3, "arguments.invalid.scheduleTime"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :catch_1
    move-exception p1

    throw p1
.end method

.method public S(Ljava/util/Calendar;)Ljava/util/Calendar;
    .locals 4

    :try_start_0
    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    if-nez p1, :cond_0

    iget-object p1, p0, Lg9/m;->i:Ljava/util/TimeZone;

    invoke-virtual {v0, p1}, Lk9/d;->f(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    :cond_0
    iget-object v0, p0, Lg9/h;->p:Ljava/util/Calendar;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p1, v0}, Ljava/util/Calendar;->after(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    iget-object v0, p0, Lg9/h;->p:Ljava/util/Calendar;

    invoke-virtual {p1, v0}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    return-object v1

    :cond_3
    iget-object v0, p0, Lg9/h;->r:Ljava/util/List;

    invoke-static {v0}, Lk9/k;->a(Ljava/util/List;)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-direct {p0, p1}, Lg9/h;->Y(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v0

    goto :goto_0

    :cond_4
    move-object v0, v1

    :goto_0
    iget-object v2, p0, Lg9/a;->f:Lk9/o;

    iget-object v3, p0, Lg9/h;->q:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_6

    iget-object v1, p0, Lg9/h;->o:Ljava/util/Calendar;

    if-eqz v1, :cond_5

    move-object p1, v1

    :cond_5
    iget-object v1, p0, Lg9/h;->q:Ljava/lang/String;

    iget-object v2, p0, Lg9/m;->i:Ljava/util/TimeZone;

    invoke-static {p1, v1, v2}, Lk9/f;->b(Ljava/util/Calendar;Ljava/lang/String;Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object v1

    :cond_6
    if-nez v0, :cond_7

    return-object v1

    :cond_7
    if-nez v1, :cond_8

    return-object v0

    :cond_8
    invoke-virtual {v0, v1}, Ljava/util/Calendar;->before(Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_9

    return-object v0

    :cond_9
    return-object v1

    :catch_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "NotificationCrontabModel"

    const-string v1, "INVALID_ARGUMENTS"

    const-string v2, "Schedule time is invalid"

    const-string v3, "arguments.invalid.notificationCrontab"

    invoke-virtual {p1, v0, v1, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :catch_1
    move-exception p1

    throw p1
.end method

.method public W(Ljava/lang/String;)Lg9/d;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/d;

    return-object p1
.end method

.method public X(Ljava/util/Map;)Lg9/h;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/h;"
        }
    .end annotation

    invoke-super {p0, p1}, Lg9/m;->R(Ljava/util/Map;)Lg9/m;

    const-class v0, Ljava/util/Calendar;

    const-string v1, "initialDateTime"

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->k(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, Lg9/h;->o:Ljava/util/Calendar;

    const-class v0, Ljava/util/Calendar;

    const-string v1, "expirationDateTime"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->k(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, Lg9/h;->p:Ljava/util/Calendar;

    const-class v0, Ljava/lang/String;

    const-string v1, "crontabExpression"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lg9/h;->q:Ljava/lang/String;

    const-string v0, "preciseSchedules"

    invoke-virtual {p0, p1, v0, v2}, Lg9/a;->C(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lg9/h;->r:Ljava/util/List;

    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/h;->W(Ljava/lang/String;)Lg9/d;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/h;->X(Ljava/util/Map;)Lg9/h;

    move-result-object p1

    return-object p1
.end method
