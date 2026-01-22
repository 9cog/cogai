.class public abstract Lg9/m;
.super Lg9/a;
.source "SourceFile"


# instance fields
.field public i:Ljava/util/TimeZone;

.field public j:Ljava/util/Calendar;

.field public k:Ljava/lang/Boolean;

.field public l:Ljava/lang/Boolean;

.field public m:Ljava/lang/Boolean;

.field public n:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lg9/a;-><init>()V

    return-void
.end method

.method public static T(Ljava/util/Map;)Lg9/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/m;"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p0, :cond_6

    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_2

    :cond_0
    const-string v1, "crontabExpression"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    const-string v1, "preciseSchedules"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    const-string v1, "expirationDateTime"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto/16 :goto_1

    :cond_1
    const-string v1, "second"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "minute"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "hour"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "day"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "month"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "year"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "era"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "millisecond"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "weekday"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "weekOfMonth"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "weekOfYear"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    const-string v1, "interval"

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, Lg9/i;

    invoke-direct {v0}, Lg9/i;-><init>()V

    invoke-virtual {v0, p0}, Lg9/i;->X(Ljava/util/Map;)Lg9/i;

    move-result-object p0

    return-object p0

    :cond_3
    return-object v0

    :cond_4
    :goto_0
    new-instance v0, Lg9/d;

    invoke-direct {v0}, Lg9/d;-><init>()V

    invoke-virtual {v0, p0}, Lg9/d;->X(Ljava/util/Map;)Lg9/d;

    move-result-object p0

    return-object p0

    :cond_5
    :goto_1
    new-instance v0, Lg9/h;

    invoke-direct {v0}, Lg9/h;-><init>()V

    invoke-virtual {v0, p0}, Lg9/h;->X(Ljava/util/Map;)Lg9/h;

    move-result-object p0

    return-object p0

    :cond_6
    :goto_2
    return-object v0
.end method


# virtual methods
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

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lg9/m;->i:Ljava/util/TimeZone;

    const-string v2, "timeZone"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->K(Ljava/lang/String;Ljava/util/Map;Ljava/util/TimeZone;)V

    iget-object v1, p0, Lg9/m;->j:Ljava/util/Calendar;

    const-string v2, "createdDate"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->H(Ljava/lang/String;Ljava/util/Map;Ljava/util/Calendar;)V

    iget-object v1, p0, Lg9/m;->k:Ljava/lang/Boolean;

    const-string v2, "repeats"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/m;->l:Ljava/lang/Boolean;

    const-string v2, "allowWhileIdle"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/m;->m:Ljava/lang/Boolean;

    const-string v2, "preciseAlarm"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/m;->n:Ljava/lang/Integer;

    const-string v2, "delayTolerance"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public R(Ljava/util/Map;)Lg9/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/m;"
        }
    .end annotation

    const-class v0, Ljava/lang/Boolean;

    const-class v1, Ljava/util/TimeZone;

    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object v2

    const-string v3, "timeZone"

    invoke-virtual {p0, p1, v3, v1, v2}, Lg9/a;->l(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/TimeZone;)Ljava/util/TimeZone;

    move-result-object v1

    iput-object v1, p0, Lg9/m;->i:Ljava/util/TimeZone;

    const-class v1, Ljava/util/Calendar;

    const-string v2, "createdDate"

    const/4 v3, 0x0

    invoke-virtual {p0, p1, v2, v1, v3}, Lg9/a;->k(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v1

    iput-object v1, p0, Lg9/m;->j:Ljava/util/Calendar;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v2, "repeats"

    invoke-virtual {p0, p1, v2, v0, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, p0, Lg9/m;->k:Ljava/lang/Boolean;

    const-string v2, "allowWhileIdle"

    invoke-virtual {p0, p1, v2, v0, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, p0, Lg9/m;->l:Ljava/lang/Boolean;

    const-string v2, "preciseAlarm"

    invoke-virtual {p0, p1, v2, v0, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lg9/m;->m:Ljava/lang/Boolean;

    const-class v0, Ljava/lang/Integer;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "delayTolerance"

    invoke-virtual {p0, p1, v2, v0, v1}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lg9/m;->n:Ljava/lang/Integer;

    return-object p0
.end method

.method public abstract S(Ljava/util/Calendar;)Ljava/util/Calendar;
.end method

.method public U()Ljava/lang/Boolean;
    .locals 3

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v1

    iget-object v2, p0, Lg9/m;->k:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, p0, Lg9/m;->k:Ljava/lang/Boolean;

    iget-object v2, p0, Lg9/m;->j:Ljava/util/Calendar;

    if-nez v2, :cond_0

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_0
    invoke-virtual {v0}, Lk9/d;->e()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {p0, v0}, Lg9/m;->V(Ljava/util/Calendar;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public V(Ljava/util/Calendar;)Ljava/lang/Boolean;
    .locals 2

    invoke-virtual {p0, p1}, Lg9/m;->S(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Ljava/util/Calendar;->after(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
