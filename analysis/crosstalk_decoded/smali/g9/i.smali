.class public Lg9/i;
.super Lg9/m;
.source "SourceFile"


# instance fields
.field public o:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lg9/m;-><init>()V

    return-void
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

    iget-object v1, p0, Lg9/i;->o:Ljava/lang/Integer;

    const-string v2, "interval"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public Q(Landroid/content/Context;)V
    .locals 4

    iget-object p1, p0, Lg9/i;->o:Ljava/lang/Integer;

    const-string v0, "arguments.invalid.notificationInterval.interval"

    const-string v1, "INVALID_ARGUMENTS"

    const-string v2, "NotificationIntervalModel"

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/4 v3, 0x5

    if-lt p1, v3, :cond_2

    iget-object p1, p0, Lg9/m;->k:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lg9/i;->o:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 v3, 0x3c

    if-lt p1, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v3, "time interval must be at least 60 if repeating"

    invoke-virtual {p1, v2, v1, v3, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    :goto_0
    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v3, "Interval is required and must be greater than 5"

    invoke-virtual {p1, v2, v1, v3, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public S(Ljava/util/Calendar;)Ljava/util/Calendar;
    .locals 7

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v1

    if-nez p1, :cond_0

    iget-object p1, p0, Lg9/m;->i:Ljava/util/TimeZone;

    invoke-virtual {v0, p1}, Lk9/d;->f(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    :cond_0
    iget-object v0, p0, Lg9/m;->j:Ljava/util/Calendar;

    if-nez v0, :cond_1

    move-object v0, p1

    :cond_1
    iget-object v2, p0, Lg9/m;->k:Ljava/lang/Boolean;

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2, v3}, Lk9/c;->c(Ljava/lang/Boolean;Ljava/lang/Boolean;)Z

    move-result v1

    const/16 v2, 0xd

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    sub-long/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    move-result-wide v3

    const-wide/16 v5, 0x3e8

    div-long/2addr v3, v5

    iget-object v1, p0, Lg9/i;->o:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-long v5, v1

    rem-long/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, p1}, Ljava/util/Calendar;->after(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v0}, Ljava/util/Calendar;->clone()Ljava/lang/Object;

    move-result-object v0

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Ljava/util/Calendar;->clone()Ljava/lang/Object;

    move-result-object v0

    :goto_0
    check-cast v0, Ljava/util/Calendar;

    iget-object v3, p0, Lg9/i;->o:Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    move-result v1

    sub-int/2addr v3, v1

    invoke-virtual {v0, v2, v3}, Ljava/util/Calendar;->add(II)V

    goto :goto_1

    :cond_3
    invoke-virtual {v0}, Ljava/util/Calendar;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Calendar;

    iget-object v1, p0, Lg9/i;->o:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v2, v1}, Ljava/util/Calendar;->add(II)V

    :goto_1
    invoke-virtual {v0, p1}, Ljava/util/Calendar;->after(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {v0, p1}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    const/4 p1, 0x0

    return-object p1

    :cond_5
    :goto_2
    return-object v0
.end method

.method public W(Ljava/lang/String;)Lg9/i;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/i;

    return-object p1
.end method

.method public X(Ljava/util/Map;)Lg9/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/i;"
        }
    .end annotation

    invoke-super {p0, p1}, Lg9/m;->R(Ljava/util/Map;)Lg9/m;

    const-class v0, Ljava/lang/Integer;

    const-string v1, "interval"

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lg9/i;->o:Ljava/lang/Integer;

    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/i;->W(Ljava/lang/String;)Lg9/i;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/i;->X(Ljava/util/Map;)Lg9/i;

    move-result-object p1

    return-object p1
.end method
