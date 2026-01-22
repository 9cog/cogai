.class public Ls8/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx6/a;
.implements Lf7/k$c;
.implements Lf7/n;
.implements Ly6/a;


# instance fields
.field private e:Ly6/c;

.field private final f:Lf7/p;

.field private final g:Lf7/m;

.field private h:Lf7/k;

.field private final i:Ld9/b;

.field private j:Lt8/a;

.field private final k:Lk9/o;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ls8/b$a;

    invoke-direct {v0, p0}, Ls8/b$a;-><init>(Ls8/b;)V

    iput-object v0, p0, Ls8/b;->f:Lf7/p;

    new-instance v0, Ls8/b$b;

    invoke-direct {v0, p0}, Ls8/b$b;-><init>(Ls8/b;)V

    iput-object v0, p0, Ls8/b;->g:Lf7/m;

    new-instance v0, Ls8/b$c;

    invoke-direct {v0, p0}, Ls8/b$c;-><init>(Ls8/b;)V

    iput-object v0, p0, Ls8/b;->i:Ld9/b;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v0

    iput-object v0, p0, Ls8/b;->k:Lk9/o;

    return-void
.end method

.method private A(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->H()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private B(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->I()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private C(Lf7/j;Lf7/k$d;)V
    .locals 6

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    const-class v0, Ljava/util/Map;

    invoke-static {p1, v0}, Lk9/l;->a(Ljava/lang/Object;Ljava/lang/Class;)Ly4/c;

    move-result-object p1

    invoke-virtual {p1}, Ly4/c;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string v0, "arguments.invalid.schedule.data"

    const-string v1, "Schedule data is invalid"

    const-string v2, "INVALID_ARGUMENTS"

    const-string v3, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_3

    const-class v4, Ljava/util/Map;

    const-string v5, "schedule"

    invoke-static {p1, v5, v4}, Lk9/l;->b(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;)Ly4/c;

    move-result-object v4

    invoke-virtual {v4}, Ly4/c;->e()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map;

    if-eqz v4, :cond_2

    invoke-static {v4}, Lg9/m;->T(Ljava/util/Map;)Lg9/m;

    move-result-object v4

    if-eqz v4, :cond_1

    const-class v0, Ljava/util/Calendar;

    const-string v1, "fixedDate"

    invoke-static {p1, v1, v0}, Lk9/l;->b(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;)Ly4/c;

    move-result-object p1

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-virtual {v0}, Lk9/d;->e()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {p1, v0}, Ly4/c;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Calendar;

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, v4, p1}, Lt8/a;->J(Lg9/m;Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lk9/d;->d(Ljava/util/Calendar;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    invoke-virtual {p1, v3, v2, v1, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    invoke-virtual {p1, v3, v2, v1, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_3
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    invoke-virtual {p1, v3, v2, v1, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private D(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->L()Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private E(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->M()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private F(Lf7/j;Lf7/k$d;)V
    .locals 8

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_3

    const-string v1, "defaultIcon"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Ljava/lang/String;

    const-string v1, "initializeChannels"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Ljava/util/List;

    const-string v1, "initializeChannelGroups"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Ljava/util/List;

    const-string v1, "debug"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "awesomeDartBGHandle"

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_1

    const-wide/16 v6, 0x0

    goto :goto_1

    :cond_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    :goto_1
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    iget-object v2, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    invoke-virtual/range {v2 .. v7}, Lt8/a;->O(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Z)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "Awesome Notifications Flutter plugin initialized"

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_3
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "MISSING_ARGUMENTS"

    const-string v1, "Arguments are missing"

    const-string v2, "arguments.required"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private G(Lf7/j;Lf7/k$d;)V
    .locals 3

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_0

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v0, p1}, Lt8/a;->Q(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "AwesomeNotificationsPlugin"

    const-string v0, "MISSING_ARGUMENTS"

    const-string v1, "Id is required"

    const-string v2, "arguments.required"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private H(Lf7/j;Lf7/k$d;)V
    .locals 2

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->R()Ljava/util/List;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg9/l;

    invoke-virtual {v1}, Lg9/l;->P()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-interface {p2, v0}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private I(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->k:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v1, "AwesomeNotificationsPlugin"

    if-nez v0, :cond_2

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->W(Ljava/lang/String;)Z

    move-result v0

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    if-eqz v0, :cond_0

    const-string p1, "Channel removed"

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Channel \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\' not found"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-static {v1, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v0, "Empty channel key"

    const-string v2, "arguments.invalid.channel.key"

    invoke-virtual {p1, v1, p2, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private J(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->Y()V

    const/4 p1, 0x0

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private K(Lf7/j;Lf7/k$d;)V
    .locals 3

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    const-class v0, Ljava/lang/Integer;

    invoke-static {p1, v0}, Lk9/l;->a(Ljava/lang/Object;Ljava/lang/Class;)Ly4/c;

    move-result-object p1

    const/4 v0, -0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p1, v0}, Ly4/c;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-ltz p1, :cond_0

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Lt8/a;->d0(Ljava/lang/Integer;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "AwesomeNotificationsPlugin"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Invalid Badge value"

    const-string v2, "arguments.invalid.badge.value"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private L(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    const-class v0, Ljava/util/Map;

    invoke-static {p1, v0}, Lk9/l;->a(Ljava/lang/Object;Ljava/lang/Class;)Ly4/c;

    move-result-object p1

    invoke-virtual {p1}, Ly4/c;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string v0, "arguments.invalid.channel.data"

    const-string v1, "INVALID_ARGUMENTS"

    const-string v2, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_2

    new-instance v3, Lg9/f;

    invoke-direct {v3}, Lg9/f;-><init>()V

    invoke-virtual {v3, p1}, Lg9/f;->T(Ljava/util/Map;)Lg9/f;

    move-result-object v3

    if-eqz v3, :cond_1

    const-string v0, "forceUpdate"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, v3, p1}, Lt8/a;->Z(Lg9/f;Z)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "Channel data is invalid"

    invoke-virtual {p1, v2, v1, p2, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "Channel data is missing"

    invoke-virtual {p1, v2, v1, p2, v0}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private M(Lf7/j;Lf7/k$d;)V
    .locals 12

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_6

    const-string v1, "createdHandle"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "displayedHandle"

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "actionHandle"

    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "dismissedHandle"

    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const-wide/16 v4, 0x0

    if-nez v1, :cond_0

    move-wide v6, v4

    goto :goto_0

    :cond_0
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    :goto_0
    if-nez v2, :cond_1

    move-wide v1, v4

    goto :goto_1

    :cond_1
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    :goto_1
    if-nez v3, :cond_2

    move-wide v8, v4

    goto :goto_2

    :cond_2
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    :goto_2
    if-nez p1, :cond_3

    move-wide v10, v4

    goto :goto_3

    :cond_3
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    :goto_3
    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    iget-object v3, p0, Ls8/b;->i:Ld9/b;

    invoke-virtual {p1, v3}, Lt8/a;->g(Ld9/b;)V

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {p1, v3, v1, v2, v6}, Lt8/a;->c0(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V

    cmp-long p1, v8, v4

    if-eqz p1, :cond_4

    const/4 p1, 0x1

    goto :goto_4

    :cond_4
    const/4 p1, 0x0

    :goto_4
    if-nez p1, :cond_5

    const-string v1, "Attention: there is no valid static method to receive notification actions in background"

    invoke-static {v0, v1}, Le9/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_6
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "MISSING_ARGUMENTS"

    const-string v1, "Arguments are missing"

    const-string v2, "arguments.required"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private N(Lf7/j;Lf7/k$d;)V
    .locals 1

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->e0(Ljava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private O(Lf7/j;Lf7/k$d;)V
    .locals 5

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    const-class v0, Ljava/util/Map;

    invoke-static {p1, v0}, Lk9/l;->a(Ljava/lang/Object;Ljava/lang/Class;)Ly4/c;

    move-result-object p1

    invoke-virtual {p1}, Ly4/c;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_2

    const-string v1, "channelKey"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "permissions"

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    const-string v2, "arguments.required.permissionList"

    const-string v3, "INVALID_ARGUMENTS"

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_0

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, v1, p1}, Lt8/a;->f0(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "Permission list cannot be empty"

    invoke-virtual {p1, v0, v3, p2, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "Permission list is required"

    invoke-virtual {p1, v0, v3, p2, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "MISSING_ARGUMENTS"

    const-string v1, "Arguments are missing"

    const-string v2, "arguments.required"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private P(Lf7/j;Lf7/k$d;)V
    .locals 6

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    const-class p2, Ljava/util/Map;

    invoke-static {p1, p2}, Lk9/l;->a(Ljava/lang/Object;Ljava/lang/Class;)Ly4/c;

    move-result-object p1

    invoke-virtual {p1}, Ly4/c;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string p2, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_3

    new-instance v0, Lg9/l;

    invoke-direct {v0}, Lg9/l;-><init>()V

    const-string v1, "notificationModel"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    invoke-virtual {v0, v1}, Lg9/l;->X(Ljava/util/Map;)Lg9/l;

    move-result-object v0

    const-string v1, "INVALID_ARGUMENTS"

    if-eqz v0, :cond_2

    const-class v2, Lme/carda/awesome_notifications/core/enumerators/d;

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/d;->stick:Lme/carda/awesome_notifications/core/enumerators/d;

    const-string v4, "startMode"

    invoke-virtual {v0, p1, v4, v2, v3}, Lg9/a;->r(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/d;)Lme/carda/awesome_notifications/core/enumerators/d;

    move-result-object v2

    const-class v3, Lme/carda/awesome_notifications/core/enumerators/c;

    sget-object v4, Lme/carda/awesome_notifications/core/enumerators/c;->none:Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v5, "foregroundServiceType"

    invoke-virtual {v0, p1, v5, v3, v4}, Lg9/a;->q(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/c;)Lme/carda/awesome_notifications/core/enumerators/c;

    move-result-object p1

    if-eqz v2, :cond_1

    if-eqz p1, :cond_0

    iget-object p2, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p2, v0, v2, p1}, Lt8/a;->j0(Lg9/l;Lme/carda/awesome_notifications/core/enumerators/d;Lme/carda/awesome_notifications/core/enumerators/c;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "foregroundServiceType is required"

    const-string v2, "arguments.invalid.foreground.serviceType"

    invoke-virtual {p1, p2, v1, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Foreground start type is required"

    const-string v2, "arguments.invalid.foreground.startType"

    invoke-virtual {p1, p2, v1, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Foreground notification is invalid"

    const-string v2, "arguments.invalid.notificationModel"

    invoke-virtual {p1, p2, v1, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_3
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "MISSING_ARGUMENTS"

    const-string v1, "Arguments are missing"

    const-string v2, "arguments.required"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private Q(Lf7/j;Lf7/k$d;)V
    .locals 1

    const-string v0, "id"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->k0(Ljava/lang/Integer;)V

    const/4 p1, 0x0

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private R(Lf7/j;Lf7/k$d;)V
    .locals 6

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    const-class v0, Ljava/util/Map;

    invoke-static {p1, v0}, Lk9/l;->a(Ljava/lang/Object;Ljava/lang/Class;)Ly4/c;

    move-result-object p1

    invoke-virtual {p1}, Ly4/c;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_2

    const-string v1, "permissions"

    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    const-string v3, "arguments.required.permissionList"

    const-string v4, "Permission list is required"

    const-string v5, "INVALID_ARGUMENTS"

    if-eqz v2, :cond_1

    const-string v2, "channelKey"

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-static {p1}, Lk9/k;->a(Ljava/util/List;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    iget-object v1, p0, Ls8/b;->e:Ly6/c;

    invoke-interface {v1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object v1

    new-instance v3, Ls8/b$h;

    invoke-direct {v3, p0, p2}, Ls8/b$h;-><init>(Ls8/b;Lf7/k$d;)V

    invoke-virtual {v0, v1, v2, p1, v3}, Lt8/a;->X(Landroid/app/Activity;Ljava/lang/String;Ljava/util/List;Ly8/d;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    invoke-virtual {p1, v0, v5, v4, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    invoke-virtual {p1, v0, v5, v4, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "MISSING_ARGUMENTS"

    const-string v1, "Arguments are missing"

    const-string v2, "arguments.required"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private S(Lf7/j;Lf7/k$d;)V
    .locals 1

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    new-instance v0, Ls8/b$f;

    invoke-direct {v0, p0, p2}, Ls8/b$f;-><init>(Ls8/b;Lf7/k$d;)V

    invoke-virtual {p1, v0}, Lt8/a;->i0(Ly8/d;)V

    return-void
.end method

.method private T(Lf7/j;Lf7/k$d;)V
    .locals 1

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    new-instance v0, Ls8/b$g;

    invoke-direct {v0, p0, p2}, Ls8/b$g;-><init>(Ls8/b;Lf7/k$d;)V

    invoke-virtual {p1, v0}, Lt8/a;->g0(Ly8/d;)V

    return-void
.end method

.method private U(Lf7/j;Lf7/k$d;)V
    .locals 2

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    new-instance v1, Ls8/b$e;

    invoke-direct {v1, p0, p2}, Ls8/b$e;-><init>(Ls8/b;Lf7/k$d;)V

    invoke-virtual {v0, p1, v1}, Lt8/a;->h0(Ljava/lang/String;Ly8/d;)V

    return-void
.end method

.method private V(Landroid/content/Context;)V
    .locals 2

    iget-object p1, p0, Ls8/b;->h:Lf7/k;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lf7/k;->e(Lf7/k$c;)V

    iput-object v0, p0, Ls8/b;->h:Lf7/k;

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    if-eqz p1, :cond_0

    iget-object v1, p0, Ls8/b;->i:Ld9/b;

    invoke-virtual {p1, v1}, Lt8/a;->v(Ld9/b;)V

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->A()V

    iput-object v0, p0, Ls8/b;->j:Lt8/a;

    :cond_0
    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Awesome Notifications plugin detached from Android "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "AwesomeNotificationsPlugin"

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method private a(Landroid/content/Context;Lf7/k;)V
    .locals 3

    const-string v0, "AwesomeNotificationsPlugin"

    iput-object p2, p0, Ls8/b;->h:Lf7/k;

    invoke-virtual {p2, p0}, Lf7/k;->e(Lf7/k$c;)V

    :try_start_0
    invoke-static {}, Ls8/a;->b()V

    new-instance p2, Lt8/a;

    invoke-direct {p2, p1}, Lt8/a;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Ls8/b;->j:Lt8/a;

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "Awesome Notifications plugin attached to Android "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p2

    const-string v1, "UNKNOWN_EXCEPTION"

    const-string v2, "An exception was found while attaching awesome notifications plugin"

    invoke-virtual {p2, v0, v1, v2, p1}, Lb9/b;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :catch_1
    :cond_0
    :goto_0
    return-void
.end method

.method static synthetic b(Ls8/b;)Lf7/k;
    .locals 0

    iget-object p0, p0, Ls8/b;->h:Lf7/k;

    return-object p0
.end method

.method static synthetic c(Ls8/b;)Lt8/a;
    .locals 0

    iget-object p0, p0, Ls8/b;->j:Lt8/a;

    return-object p0
.end method

.method private e(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->e()Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private f(Lf7/j;Lf7/k$d;)V
    .locals 1

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->h()V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "AwesomeNotificationsPlugin"

    const-string v0, "All notifications was cancelled"

    invoke-static {p1, v0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private g(Lf7/j;Lf7/k$d;)V
    .locals 1

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->i()V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "AwesomeNotificationsPlugin"

    const-string v0, "All notifications scheduled was cancelled"

    invoke-static {p1, v0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private h(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ltz v1, :cond_2

    iget-object v1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v1, p1}, Lt8/a;->j(Ljava/lang/Integer;)Z

    move-result v1

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Notification "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v1, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " cancelled"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " was not found"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v1, "Invalid id value"

    const-string v2, "arguments.invalid.dismiss.id"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private i(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->k:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v1, "AwesomeNotificationsPlugin"

    if-nez v0, :cond_2

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->k(Ljava/lang/String;)Z

    move-result v0

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Notifications and schedules from channel "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v0, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " canceled"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " not found"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v0, "Invalid channel Key value"

    const-string v2, "arguments.invalid.dismiss.channelKey"

    invoke-virtual {p1, v1, p2, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private j(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->k:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v1, "AwesomeNotificationsPlugin"

    if-nez v0, :cond_2

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->l(Ljava/lang/String;)Z

    move-result v0

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Notifications and schedules from group "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v0, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " canceled"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " not found to be"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v0, "Invalid groupKey value"

    const-string v2, "arguments.invalid.dismiss.groupKey"

    invoke-virtual {p1, v1, p2, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private k(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ltz v1, :cond_2

    iget-object v1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v1, p1}, Lt8/a;->m(Ljava/lang/Integer;)Z

    move-result v1

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Schedule "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v1, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " cancelled"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " was not found"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v1, "Invalid id value"

    const-string v2, "arguments.invalid.dismiss.id"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private l(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->k:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v1, "AwesomeNotificationsPlugin"

    if-nez v0, :cond_2

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->n(Ljava/lang/String;)Z

    move-result v0

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Scheduled Notifications from channel "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v0, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " canceled"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " not found"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v0, "Invalid channel Key value"

    const-string v2, "arguments.invalid.dismiss.channelKey"

    invoke-virtual {p1, v1, p2, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private m(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->k:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v1, "AwesomeNotificationsPlugin"

    if-nez v0, :cond_2

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->o(Ljava/lang/String;)Z

    move-result v0

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Scheduled Notifications from group "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v0, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " canceled"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " not found"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v0, "Invalid groupKey value"

    const-string v2, "arguments.invalid.dismiss.groupKey"

    invoke-virtual {p1, v1, p2, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private n(Lf7/j;Lf7/k$d;)V
    .locals 3

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    const-class v0, Ljava/util/Map;

    invoke-static {p1, v0}, Lk9/l;->a(Ljava/lang/Object;Ljava/lang/Class;)Ly4/c;

    move-result-object p1

    invoke-virtual {p1}, Ly4/c;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_1

    const-string v1, "channelKey"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "permissions"

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-static {p1}, Lk9/k;->a(Ljava/util/List;)Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, v1, p1}, Lt8/a;->f(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v1, "Permission list is required"

    const-string v2, "arguments.required.permissionList"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "MISSING_ARGUMENTS"

    const-string v1, "Arguments are missing"

    const-string v2, "arguments.required"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private o(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->s()V

    const/4 p1, 0x0

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private p(Lf7/j;Lf7/k$d;)V
    .locals 3

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_1

    new-instance v1, Lg9/l;

    invoke-direct {v1}, Lg9/l;-><init>()V

    invoke-virtual {v1, p1}, Lg9/l;->X(Ljava/util/Map;)Lg9/l;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    new-instance v1, Ls8/b$i;

    invoke-direct {v1, p0, p2}, Ls8/b$i;-><init>(Ls8/b;Lf7/k$d;)V

    invoke-virtual {v0, p1, v1}, Lt8/a;->t(Lg9/l;Ly8/c;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v1, "Notification content is invalid"

    const-string v2, "arguments.required.notificationModel.data"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "MISSING_ARGUMENTS"

    const-string v1, "Arguments are missing"

    const-string v2, "arguments.required"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private q(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->u()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private r(Lf7/j;Lf7/k$d;)V
    .locals 1

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->w()V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "AwesomeNotificationsPlugin"

    const-string v0, "All notifications was dismissed"

    invoke-static {p1, v0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private s(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    const-string v0, "AwesomeNotificationsPlugin"

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ltz v1, :cond_2

    iget-object v1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v1, p1}, Lt8/a;->x(Ljava/lang/Integer;)Z

    move-result v1

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Notification "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v1, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " dismissed"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " was not found"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v1, "Invalid id value"

    const-string v2, "arguments.invalid.dismiss.id"

    invoke-virtual {p1, v0, p2, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private t(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->k:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v1, "AwesomeNotificationsPlugin"

    if-nez v0, :cond_2

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->y(Ljava/lang/String;)Z

    move-result v0

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Notifications from channel "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v0, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " dismissed"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " not found"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v0, "Invalid channel Key value"

    const-string v2, "arguments.invalid.dismiss.channelKey"

    invoke-virtual {p1, v1, p2, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private u(Lf7/j;Lf7/k$d;)V
    .locals 4

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ls8/b;->k:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v1, "AwesomeNotificationsPlugin"

    if-nez v0, :cond_2

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->z(Ljava/lang/String;)Z

    move-result v0

    sget-object v2, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Notifications from group "

    new-instance v3, Ljava/lang/StringBuilder;

    if-eqz v0, :cond_0

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " dismissed"

    goto :goto_0

    :cond_0
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " not found"

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INVALID_ARGUMENTS"

    const-string v0, "Invalid groupKey value"

    const-string v2, "arguments.invalid.dismiss.groupKey"

    invoke-virtual {p1, v1, p2, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private v(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->C()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private w(Lf7/j;Lf7/k$d;)V
    .locals 0

    iget-object p1, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {p1}, Lt8/a;->F()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private x(Lf7/j;Lf7/k$d;)V
    .locals 3

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_0

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    new-instance v1, Ls8/b$d;

    invoke-direct {v1, p0, p2}, Ls8/b$d;-><init>(Ls8/b;Lf7/k$d;)V

    invoke-virtual {v0, p1, v1}, Lt8/a;->E(Ljava/lang/String;Ly8/b;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "AwesomeNotificationsPlugin"

    const-string v0, "INVALID_ARGUMENTS"

    const-string v1, "Bitmap reference is required"

    const-string v2, "arguments.invalid.bitmapReference"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private y(Lf7/j;Lf7/k$d;)V
    .locals 1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1}, Lf7/j;->b()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->G(Z)Lh9/a;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lh9/a;->P()Ljava/util/Map;

    move-result-object p1

    :goto_0
    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private z(Lf7/j;Lf7/k$d;)V
    .locals 0

    invoke-static {}, Lt8/a;->D()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object p1

    invoke-virtual {p1}, Lme/carda/awesome_notifications/core/enumerators/k;->g()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public d(Landroid/content/Intent;)Z
    .locals 4

    :try_start_0
    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    invoke-virtual {v0, p1}, Lt8/a;->q(Landroid/content/Intent;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "unexpectedError.fcm."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "AwesomeNotificationsPlugin"

    const-string v3, "UNKNOWN_EXCEPTION"

    invoke-virtual {v0, v2, v3, v1, p1}, Lb9/b;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const/4 p1, 0x0

    return p1
.end method

.method public onAttachedToActivity(Ly6/c;)V
    .locals 4

    :try_start_0
    iput-object p1, p0, Ls8/b;->e:Ly6/c;

    iget-object v0, p0, Ls8/b;->f:Lf7/p;

    invoke-interface {p1, v0}, Ly6/c;->e(Lf7/p;)V

    iget-object v0, p0, Ls8/b;->e:Ly6/c;

    iget-object v1, p0, Ls8/b;->g:Lf7/m;

    invoke-interface {v0, v1}, Ly6/c;->a(Lf7/m;)V

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {v0, p1}, Lt8/a;->p(Landroid/app/Activity;)Z

    :cond_0
    iget-object p1, p0, Ls8/b;->e:Ly6/c;

    invoke-interface {p1, p0}, Ly6/c;->f(Lf7/n;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "unexpectedError.fcm."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "AwesomeNotificationsPlugin"

    const-string v3, "UNKNOWN_EXCEPTION"

    invoke-virtual {v0, v2, v3, v1, p1}, Lb9/b;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_0
    return-void
.end method

.method public onAttachedToEngine(Lx6/a$b;)V
    .locals 3

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lf7/k;

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object p1

    const-string v2, "awesome_notifications"

    invoke-direct {v1, p1, v2}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;)V

    invoke-direct {p0, v0, v1}, Ls8/b;->a(Landroid/content/Context;Lf7/k;)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Awesome Notifications attached to engine for Android "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "AwesomeNotificationsPlugin"

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public onDetachedFromActivity()V
    .locals 2

    iget-object v0, p0, Ls8/b;->e:Ly6/c;

    iget-object v1, p0, Ls8/b;->f:Lf7/p;

    invoke-interface {v0, v1}, Ly6/c;->c(Lf7/p;)V

    iget-object v0, p0, Ls8/b;->e:Ly6/c;

    iget-object v1, p0, Ls8/b;->g:Lf7/m;

    invoke-interface {v0, v1}, Ly6/c;->b(Lf7/m;)V

    iget-object v0, p0, Ls8/b;->e:Ly6/c;

    invoke-interface {v0, p0}, Ly6/c;->d(Lf7/n;)V

    const/4 v0, 0x0

    iput-object v0, p0, Ls8/b;->e:Ly6/c;

    return-void
.end method

.method public onDetachedFromActivityForConfigChanges()V
    .locals 2

    iget-object v0, p0, Ls8/b;->e:Ly6/c;

    iget-object v1, p0, Ls8/b;->f:Lf7/p;

    invoke-interface {v0, v1}, Ly6/c;->c(Lf7/p;)V

    iget-object v0, p0, Ls8/b;->e:Ly6/c;

    iget-object v1, p0, Ls8/b;->g:Lf7/m;

    invoke-interface {v0, v1}, Ly6/c;->b(Lf7/m;)V

    iget-object v0, p0, Ls8/b;->e:Ly6/c;

    invoke-interface {v0, p0}, Ly6/c;->d(Lf7/n;)V

    const/4 v0, 0x0

    iput-object v0, p0, Ls8/b;->e:Ly6/c;

    return-void
.end method

.method public onDetachedFromEngine(Lx6/a$b;)V
    .locals 0

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1}, Ls8/b;->V(Landroid/content/Context;)V

    return-void
.end method

.method public onMethodCall(Lf7/j;Lf7/k$d;)V
    .locals 4

    iget-object v0, p0, Ls8/b;->j:Lt8/a;

    const-string v1, "AwesomeNotificationsPlugin"

    if-nez v0, :cond_0

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "INITIALIZATION_EXCEPTION"

    const-string v2, "Awesome notifications is currently not available"

    const-string v3, "initialization.awesomeNotifications.core"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    invoke-virtual {p1}, Lb9/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lb9/a;->b()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v0, v1, p1}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_0
    :try_start_0
    iget-object v0, p1, Lf7/j;->a:Ljava/lang/String;

    const/4 v2, -0x1

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v3

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v3, "decBadgeCount"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x19

    goto/16 :goto_0

    :sswitch_1
    const-string v3, "incBadgeCount"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x18

    goto/16 :goto_0

    :sswitch_2
    const-string v3, "setLocalization"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x1b

    goto/16 :goto_0

    :sswitch_3
    const-string v3, "cancelAllNotifications"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x28

    goto/16 :goto_0

    :sswitch_4
    const-string v3, "cancelSchedule"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x1f

    goto/16 :goto_0

    :sswitch_5
    const-string v3, "setBadgeCount"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x17

    goto/16 :goto_0

    :sswitch_6
    const-string v3, "getUtcTimeZoneIdentifier"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x12

    goto/16 :goto_0

    :sswitch_7
    const-string v3, "dismissAllNotifications"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x26

    goto/16 :goto_0

    :sswitch_8
    const-string v3, "isNotificationActive"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0xa

    goto/16 :goto_0

    :sswitch_9
    const-string v3, "cancelAllSchedules"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x27

    goto/16 :goto_0

    :sswitch_a
    const-string v3, "initialize"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    goto/16 :goto_0

    :sswitch_b
    const-string v3, "getLocalization"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x1c

    goto/16 :goto_0

    :sswitch_c
    const-string v3, "dismissNotificationsByGroupKey"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x23

    goto/16 :goto_0

    :sswitch_d
    const-string v3, "getBadgeCount"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x16

    goto/16 :goto_0

    :sswitch_e
    const-string v3, "cancelNotification"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x1e

    goto/16 :goto_0

    :sswitch_f
    const-string v3, "requestNotifications"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x9

    goto/16 :goto_0

    :sswitch_10
    const-string v3, "showGlobalDndPage"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x6

    goto/16 :goto_0

    :sswitch_11
    const-string v3, "removeNotificationChannel"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x15

    goto/16 :goto_0

    :sswitch_12
    const-string v3, "cancelNotificationsByGroupKey"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x25

    goto/16 :goto_0

    :sswitch_13
    const-string v3, "setNotificationChannel"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x14

    goto/16 :goto_0

    :sswitch_14
    const-string v3, "cancelSchedulesByChannelKey"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x21

    goto/16 :goto_0

    :sswitch_15
    const-string v3, "clearStoredActions"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0xf

    goto/16 :goto_0

    :sswitch_16
    const-string v3, "dismissNotificationsByChannelKey"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x20

    goto/16 :goto_0

    :sswitch_17
    const-string v3, "setEventHandles"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x1

    goto/16 :goto_0

    :sswitch_18
    const-string v3, "checkPermissions"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x7

    goto/16 :goto_0

    :sswitch_19
    const-string v3, "getAllActiveNotificationIds"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0xb

    goto/16 :goto_0

    :sswitch_1a
    const-string v3, "stopForeground"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x2a

    goto/16 :goto_0

    :sswitch_1b
    const-string v3, "startForeground"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x29

    goto/16 :goto_0

    :sswitch_1c
    const-string v3, "getLocalTimeZoneIdentifier"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x11

    goto/16 :goto_0

    :sswitch_1d
    const-string v3, "dismissNotification"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x1d

    goto/16 :goto_0

    :sswitch_1e
    const-string v3, "getNextDate"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x10

    goto/16 :goto_0

    :sswitch_1f
    const-string v3, "listAllSchedules"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0xd

    goto/16 :goto_0

    :sswitch_20
    const-string v3, "createNewNotification"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0xc

    goto/16 :goto_0

    :sswitch_21
    const-string v3, "cancelSchedulesByGroupKey"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x24

    goto :goto_0

    :sswitch_22
    const-string v3, "getAppLifeCycle"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x13

    goto :goto_0

    :sswitch_23
    const-string v3, "showAlarmPage"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x5

    goto :goto_0

    :sswitch_24
    const-string v3, "resetBadge"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x1a

    goto :goto_0

    :sswitch_25
    const-string v3, "cancelNotificationsByChannelKey"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x22

    goto :goto_0

    :sswitch_26
    const-string v3, "getInitialAction"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0xe

    goto :goto_0

    :sswitch_27
    const-string v3, "shouldShowRationale"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v2, 0x8

    goto :goto_0

    :sswitch_28
    const-string v3, "isNotificationAllowed"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x3

    goto :goto_0

    :sswitch_29
    const-string v3, "getDrawableData"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x2

    goto :goto_0

    :sswitch_2a
    const-string v3, "showNotificationPage"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x4

    :cond_1
    :goto_0
    packed-switch v2, :pswitch_data_0

    invoke-interface {p2}, Lf7/k$d;->notImplemented()V

    goto/16 :goto_2

    :pswitch_0
    invoke-direct {p0, p1, p2}, Ls8/b;->Q(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_1
    invoke-direct {p0, p1, p2}, Ls8/b;->P(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_2
    invoke-direct {p0, p1, p2}, Ls8/b;->f(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_3
    invoke-direct {p0, p1, p2}, Ls8/b;->g(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_4
    invoke-direct {p0, p1, p2}, Ls8/b;->r(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_5
    invoke-direct {p0, p1, p2}, Ls8/b;->j(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_6
    invoke-direct {p0, p1, p2}, Ls8/b;->m(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_7
    invoke-direct {p0, p1, p2}, Ls8/b;->u(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_8
    invoke-direct {p0, p1, p2}, Ls8/b;->i(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_9
    invoke-direct {p0, p1, p2}, Ls8/b;->l(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_a
    invoke-direct {p0, p1, p2}, Ls8/b;->t(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_b
    invoke-direct {p0, p1, p2}, Ls8/b;->k(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_c
    invoke-direct {p0, p1, p2}, Ls8/b;->h(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_d
    invoke-direct {p0, p1, p2}, Ls8/b;->s(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_e
    invoke-direct {p0, p1, p2}, Ls8/b;->B(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_f
    invoke-direct {p0, p1, p2}, Ls8/b;->N(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_10
    invoke-direct {p0, p1, p2}, Ls8/b;->J(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_11
    invoke-direct {p0, p1, p2}, Ls8/b;->q(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_12
    invoke-direct {p0, p1, p2}, Ls8/b;->E(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_13
    invoke-direct {p0, p1, p2}, Ls8/b;->K(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_14
    invoke-direct {p0, p1, p2}, Ls8/b;->w(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_15
    invoke-direct {p0, p1, p2}, Ls8/b;->I(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_16
    invoke-direct {p0, p1, p2}, Ls8/b;->L(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_17
    invoke-direct {p0, p1, p2}, Ls8/b;->z(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_18
    invoke-direct {p0, p1, p2}, Ls8/b;->D(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_19
    invoke-direct {p0, p1, p2}, Ls8/b;->A(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_1a
    invoke-direct {p0, p1, p2}, Ls8/b;->C(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_1b
    invoke-direct {p0, p1, p2}, Ls8/b;->o(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_1c
    invoke-direct {p0, p1, p2}, Ls8/b;->y(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_1d
    invoke-direct {p0, p1, p2}, Ls8/b;->H(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_1e
    invoke-direct {p0, p1, p2}, Ls8/b;->p(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_1f
    invoke-direct {p0, p1, p2}, Ls8/b;->v(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_20
    invoke-direct {p0, p1, p2}, Ls8/b;->G(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_21
    invoke-direct {p0, p1, p2}, Ls8/b;->R(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_22
    invoke-direct {p0, p1, p2}, Ls8/b;->O(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_23
    invoke-direct {p0, p1, p2}, Ls8/b;->n(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_24
    invoke-direct {p0, p1, p2}, Ls8/b;->T(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_25
    invoke-direct {p0, p1, p2}, Ls8/b;->S(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_26
    invoke-direct {p0, p1, p2}, Ls8/b;->U(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_27
    invoke-direct {p0, p1, p2}, Ls8/b;->e(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_28
    invoke-direct {p0, p1, p2}, Ls8/b;->x(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_29
    invoke-direct {p0, p1, p2}, Ls8/b;->M(Lf7/j;Lf7/k$d;)V

    return-void

    :pswitch_2a
    invoke-direct {p0, p1, p2}, Ls8/b;->F(Lf7/j;Lf7/k$d;)V
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "unexpectedError."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "UNKNOWN_EXCEPTION"

    invoke-virtual {v0, v1, v3, v2, p1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p1

    goto :goto_1

    :catch_1
    move-exception p1

    :goto_1
    invoke-virtual {p1}, Lb9/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lb9/a;->b()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v0, v1, p1}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_2
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7d0d88c9 -> :sswitch_2a
        -0x79be0822 -> :sswitch_29
        -0x7524f74d -> :sswitch_28
        -0x6eacac79 -> :sswitch_27
        -0x6b60051c -> :sswitch_26
        -0x67cb163f -> :sswitch_25
        -0x658d786c -> :sswitch_24
        -0x5161edfd -> :sswitch_23
        -0x4ce3fb61 -> :sswitch_22
        -0x4661c627 -> :sswitch_21
        -0x463a69f1 -> :sswitch_20
        -0x30074c27 -> :sswitch_1f
        -0x2f468549 -> :sswitch_1e
        -0x1e6fef6b -> :sswitch_1d
        -0x1dd327c9 -> :sswitch_1c
        -0x187388bb -> :sswitch_1b
        -0xed04d1b -> :sswitch_1a
        -0xc9ea3c4 -> :sswitch_19
        -0xc0b3da4 -> :sswitch_18
        -0x956372d -> :sswitch_17
        -0x62e84f -> :sswitch_16
        0x54dce8d -> :sswitch_15
        0xc903a95 -> :sswitch_14
        0x108959d6 -> :sswitch_13
        0x12bcc405 -> :sswitch_12
        0x1b5d1674 -> :sswitch_11
        0x1bccdda9 -> :sswitch_10
        0x1c63b299 -> :sswitch_f
        0x2a5c2485 -> :sswitch_e
        0x2d214b22 -> :sswitch_d
        0x2d37adf5 -> :sswitch_c
        0x308c590f -> :sswitch_b
        0x33ebcb90 -> :sswitch_a
        0x3e8647b5 -> :sswitch_9
        0x460fea9b -> :sswitch_8
        0x49325b71 -> :sswitch_7
        0x55b66cb0 -> :sswitch_6
        0x5b45992e -> :sswitch_5
        0x634a0b31 -> :sswitch_4
        0x64f2f761 -> :sswitch_3
        0x66d5541b -> :sswitch_2
        0x6c3649aa -> :sswitch_1
        0x7e6858ce -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onReattachedToActivityForConfigChanges(Ly6/c;)V
    .locals 1

    iput-object p1, p0, Ls8/b;->e:Ly6/c;

    iget-object v0, p0, Ls8/b;->f:Lf7/p;

    invoke-interface {p1, v0}, Ly6/c;->e(Lf7/p;)V

    iget-object p1, p0, Ls8/b;->e:Ly6/c;

    iget-object v0, p0, Ls8/b;->g:Lf7/m;

    invoke-interface {p1, v0}, Ly6/c;->a(Lf7/m;)V

    iget-object p1, p0, Ls8/b;->e:Ly6/c;

    invoke-interface {p1, p0}, Ly6/c;->f(Lf7/n;)V

    return-void
.end method
