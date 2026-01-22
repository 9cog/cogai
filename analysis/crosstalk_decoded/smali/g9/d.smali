.class public Lg9/d;
.super Lg9/m;
.source "SourceFile"


# instance fields
.field public o:Ljava/lang/Integer;

.field public p:Ljava/lang/Integer;

.field public q:Ljava/lang/Integer;

.field public r:Ljava/lang/Integer;

.field public s:Ljava/lang/Integer;

.field public t:Ljava/lang/Integer;

.field public u:Ljava/lang/Integer;

.field public v:Ljava/lang/Integer;

.field public w:Ljava/lang/Integer;

.field public x:Ljava/lang/Integer;

.field public y:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lg9/m;-><init>()V

    return-void
.end method

.method static Y(Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 3

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-gtz v0, :cond_1

    return-object p0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x7

    if-le v0, v1, :cond_2

    return-object p0

    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v1, :cond_3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    add-int/2addr p0, v2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method static Z(Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 3

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-gtz v0, :cond_1

    return-object p0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x7

    if-le v0, v1, :cond_2

    return-object p0

    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    sub-int/2addr p0, v2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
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

    iget-object v1, p0, Lg9/d;->o:Ljava/lang/Integer;

    const-string v2, "era"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->p:Ljava/lang/Integer;

    const-string v2, "year"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->q:Ljava/lang/Integer;

    const-string v2, "month"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->r:Ljava/lang/Integer;

    const-string v2, "day"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->s:Ljava/lang/Integer;

    const-string v2, "hour"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->t:Ljava/lang/Integer;

    const-string v2, "minute"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->u:Ljava/lang/Integer;

    const-string v2, "second"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->v:Ljava/lang/Integer;

    const-string v2, "millisecond"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->x:Ljava/lang/Integer;

    const-string v2, "weekOfMonth"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->y:Ljava/lang/Integer;

    const-string v2, "weekOfYear"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/d;->w:Ljava/lang/Integer;

    invoke-static {v1}, Lg9/d;->Z(Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "weekday"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public Q(Landroid/content/Context;)V
    .locals 8

    iget-object p1, p0, Lg9/d;->o:Ljava/lang/Integer;

    const-string v0, "arguments.invalid.notificationCalendar"

    const-string v1, "INVALID_ARGUMENTS"

    const-string v2, "NotificationCalendarModel"

    if-nez p1, :cond_1

    iget-object v3, p0, Lg9/d;->p:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->q:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->r:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->s:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->t:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->u:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->v:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->w:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->x:Ljava/lang/Integer;

    if-nez v3, :cond_1

    iget-object v3, p0, Lg9/d;->y:Ljava/lang/Integer;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v3, "At least one time condition is required"

    invoke-virtual {p1, v2, v1, v3, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    :goto_0
    const v3, 0x7fffffff

    const/4 v4, 0x0

    if-eqz p1, :cond_2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {p1, v5, v6}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_2
    iget-object p1, p0, Lg9/d;->p:Ljava/lang/Integer;

    if-eqz p1, :cond_3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {p1, v5, v3}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_3
    iget-object p1, p0, Lg9/d;->q:Ljava/lang/Integer;

    const/4 v3, 0x1

    if-eqz p1, :cond_4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v6, 0xc

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {p1, v5, v6}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_4
    iget-object p1, p0, Lg9/d;->r:Ljava/lang/Integer;

    if-eqz p1, :cond_5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v6, 0x1f

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {p1, v5, v6}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_5
    iget-object p1, p0, Lg9/d;->s:Ljava/lang/Integer;

    if-eqz p1, :cond_6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v6, 0x17

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {p1, v5, v6}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_6
    iget-object p1, p0, Lg9/d;->t:Ljava/lang/Integer;

    const/16 v5, 0x3b

    if-eqz p1, :cond_7

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {p1, v6, v7}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_7
    iget-object p1, p0, Lg9/d;->u:Ljava/lang/Integer;

    if-eqz p1, :cond_8

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {p1, v6, v5}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_8
    iget-object p1, p0, Lg9/d;->v:Ljava/lang/Integer;

    if-eqz p1, :cond_9

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v5, 0x3e7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {p1, v4, v5}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_9
    iget-object p1, p0, Lg9/d;->w:Ljava/lang/Integer;

    if-eqz p1, :cond_a

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v5, 0x7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {p1, v4, v5}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_a
    iget-object p1, p0, Lg9/d;->x:Ljava/lang/Integer;

    if-eqz p1, :cond_b

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v5, 0x6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {p1, v4, v5}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    :cond_b
    iget-object p1, p0, Lg9/d;->y:Ljava/lang/Integer;

    if-eqz p1, :cond_d

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v4, 0x35

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {p1, v3, v4}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    goto :goto_1

    :cond_c
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v3, "The time conditions are invalid"

    invoke-virtual {p1, v2, v1, v3, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_d
    :goto_1
    return-void
.end method

.method public S(Ljava/util/Calendar;)Ljava/util/Calendar;
    .locals 5

    iget-object v0, p0, Lg9/m;->i:Ljava/util/TimeZone;

    if-eqz v0, :cond_8

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lg9/d;->u:Ljava/lang/Integer;

    const-string v2, "*"

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lg9/d;->t:Ljava/lang/Integer;

    if-nez v3, :cond_1

    move-object v3, v2

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v3

    :goto_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lg9/d;->s:Ljava/lang/Integer;

    if-nez v3, :cond_2

    move-object v3, v2

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v3

    :goto_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lg9/d;->w:Ljava/lang/Integer;

    const-string v4, "?"

    if-eqz v3, :cond_3

    move-object v3, v4

    goto :goto_3

    :cond_3
    iget-object v3, p0, Lg9/d;->r:Ljava/lang/Integer;

    if-nez v3, :cond_4

    move-object v3, v2

    goto :goto_3

    :cond_4
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v3

    :goto_3
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lg9/d;->q:Ljava/lang/Integer;

    if-nez v3, :cond_5

    move-object v3, v2

    goto :goto_4

    :cond_5
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v3

    :goto_4
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lg9/d;->w:Ljava/lang/Integer;

    if-nez v3, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_5
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lg9/d;->p:Ljava/lang/Integer;

    if-nez v1, :cond_7

    goto :goto_6

    :cond_7
    invoke-virtual {v1}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v2

    :goto_6
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lg9/m;->i:Ljava/util/TimeZone;

    invoke-static {p1, v0, v1}, Lk9/f;->b(Ljava/util/Calendar;Ljava/lang/String;Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    return-object p1

    :cond_8
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "NotificationCalendarModel"

    const-string v1, "INVALID_ARGUMENTS"

    const-string v2, "Invalid time zone"

    const-string v3, "arguments.invalid.notificationCalendar.timeZone"

    invoke-virtual {p1, v0, v1, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public W(Ljava/lang/String;)Lg9/d;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/d;

    return-object p1
.end method

.method public X(Ljava/util/Map;)Lg9/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/d;"
        }
    .end annotation

    const-class v0, Ljava/lang/Integer;

    invoke-super {p0, p1}, Lg9/m;->R(Ljava/util/Map;)Lg9/m;

    const-string v1, "era"

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->o:Ljava/lang/Integer;

    const-string v1, "year"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->p:Ljava/lang/Integer;

    const-string v1, "month"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->q:Ljava/lang/Integer;

    const-string v1, "day"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->r:Ljava/lang/Integer;

    const-string v1, "hour"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->s:Ljava/lang/Integer;

    const-string v1, "minute"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->t:Ljava/lang/Integer;

    const-string v1, "second"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->u:Ljava/lang/Integer;

    const-string v1, "millisecond"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->v:Ljava/lang/Integer;

    const-string v1, "weekday"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->w:Ljava/lang/Integer;

    const-string v1, "weekOfMonth"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/d;->x:Ljava/lang/Integer;

    const-string v1, "weekOfYear"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lg9/d;->y:Ljava/lang/Integer;

    iget-object p1, p0, Lg9/d;->w:Ljava/lang/Integer;

    invoke-static {p1}, Lg9/d;->Y(Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lg9/d;->w:Ljava/lang/Integer;

    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/d;->W(Ljava/lang/String;)Lg9/d;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/d;->X(Ljava/util/Map;)Lg9/d;

    move-result-object p1

    return-object p1
.end method
