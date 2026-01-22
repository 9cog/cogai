.class public Lf9/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lf9/l;


# direct methods
.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private a(Ljava/util/Calendar;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v1

    const-wide/16 v3, 0x3e8

    div-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "::"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public static b()Lf9/l;
    .locals 1

    sget-object v0, Lf9/l;->a:Lf9/l;

    if-nez v0, :cond_0

    new-instance v0, Lf9/l;

    invoke-direct {v0}, Lf9/l;-><init>()V

    sput-object v0, Lf9/l;->a:Lf9/l;

    :cond_0
    sget-object v0, Lf9/l;->a:Lf9/l;

    return-object v0
.end method

.method private d(Landroid/content/Context;)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg9/a;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/a;->g(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh9/a;

    :try_start_0
    iget-object v3, v2, Lh9/a;->m0:Ljava/util/Calendar;

    iget-object v4, v2, Lg9/g;->k:Ljava/lang/Integer;

    const-string v5, "action"

    invoke-direct {p0, v3, v4, v5}, Lf9/l;->a(Ljava/util/Calendar;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object v3

    iget-object v2, v2, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v3, p1, v2}, Lf9/a;->h(Landroid/content/Context;Ljava/lang/Integer;)Z
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    sget-object v3, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    const-string v4, "%s"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "LostEventsManager"

    invoke-static {v4, v3}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_0

    :cond_2
    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/a;->d(Landroid/content/Context;)Z

    return-object v0
.end method

.method private e(Landroid/content/Context;)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg9/a;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-static {}, Lf9/f;->e()Lf9/f;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/f;->f(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    return-object v0

    :cond_0
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh9/b;

    :try_start_0
    invoke-virtual {v2, p1}, Lg9/g;->Q(Landroid/content/Context;)V

    iget-object v3, v2, Lg9/g;->b0:Ljava/util/Calendar;

    iget-object v4, v2, Lg9/g;->k:Ljava/lang/Integer;

    const-string v5, "created"

    invoke-direct {p0, v3, v4, v5}, Lf9/l;->a(Ljava/util/Calendar;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lf9/f;->e()Lf9/f;

    move-result-object v3

    iget-object v4, v2, Lg9/g;->k:Ljava/lang/Integer;

    iget-object v2, v2, Lg9/g;->b0:Ljava/util/Calendar;

    invoke-virtual {v3, p1, v4, v2}, Lf9/f;->h(Landroid/content/Context;Ljava/lang/Integer;Ljava/util/Calendar;)Z
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    sget-object v3, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    const-string v4, "%s"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "LostEventsManager"

    invoke-static {v4, v3}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_0

    :cond_2
    invoke-static {}, Lf9/f;->e()Lf9/f;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/f;->d(Landroid/content/Context;)Z

    return-object v0
.end method

.method private f(Landroid/content/Context;)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg9/a;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-static {}, Lf9/i;->e()Lf9/i;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/i;->f(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh9/b;

    :try_start_0
    iget-object v3, v2, Lg9/g;->d0:Ljava/util/Calendar;

    iget-object v4, v2, Lg9/g;->k:Ljava/lang/Integer;

    const-string v5, "displayed"

    invoke-direct {p0, v3, v4, v5}, Lf9/l;->a(Ljava/util/Calendar;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lf9/i;->e()Lf9/i;

    move-result-object v3

    iget-object v4, v2, Lg9/g;->k:Ljava/lang/Integer;

    iget-object v2, v2, Lg9/g;->d0:Ljava/util/Calendar;

    invoke-virtual {v3, p1, v4, v2}, Lf9/i;->h(Landroid/content/Context;Ljava/lang/Integer;Ljava/util/Calendar;)Ljava/lang/Boolean;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    sget-object v3, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    const-string v4, "%s"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "LostEventsManager"

    invoke-static {v4, v3}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_0

    :cond_2
    invoke-static {}, Lf9/i;->e()Lf9/i;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/i;->d(Landroid/content/Context;)Z

    return-object v0
.end method

.method private g(Landroid/content/Context;)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg9/a;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-static {}, Lf9/h;->e()Lf9/h;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/h;->f(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh9/a;

    :try_start_0
    invoke-virtual {v2, p1}, Lg9/g;->Q(Landroid/content/Context;)V

    iget-object v3, v2, Lh9/a;->n0:Ljava/util/Calendar;

    iget-object v4, v2, Lg9/g;->k:Ljava/lang/Integer;

    const-string v5, "dismissed"

    invoke-direct {p0, v3, v4, v5}, Lf9/l;->a(Ljava/util/Calendar;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lf9/h;->e()Lf9/h;

    move-result-object v3

    iget-object v4, v2, Lg9/g;->k:Ljava/lang/Integer;

    iget-object v2, v2, Lh9/a;->n0:Ljava/util/Calendar;

    invoke-virtual {v3, p1, v4, v2}, Lf9/h;->h(Landroid/content/Context;Ljava/lang/Integer;Ljava/util/Calendar;)Z
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    sget-object v3, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    const-string v4, "%s"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "LostEventsManager"

    invoke-static {v4, v3}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_0

    :cond_2
    invoke-static {}, Lf9/h;->e()Lf9/h;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/h;->d(Landroid/content/Context;)Z

    return-object v0
.end method


# virtual methods
.method public c(Landroid/content/Context;ZZZZ)V
    .locals 4

    new-instance v0, Ljava/util/TreeMap;

    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    if-eqz p2, :cond_0

    invoke-direct {p0, p1}, Lf9/l;->e(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    invoke-static {}, Lf9/f;->e()Lf9/f;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/f;->g(Landroid/content/Context;)Z

    :goto_0
    if-eqz p3, :cond_1

    invoke-direct {p0, p1}, Lf9/l;->f(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    goto :goto_1

    :cond_1
    invoke-static {}, Lf9/i;->e()Lf9/i;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/i;->g(Landroid/content/Context;)Z

    :goto_1
    if-eqz p4, :cond_2

    invoke-direct {p0, p1}, Lf9/l;->d(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    goto :goto_2

    :cond_2
    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/a;->i(Landroid/content/Context;)Z

    :goto_2
    if-eqz p5, :cond_3

    invoke-direct {p0, p1}, Lf9/l;->g(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    goto :goto_3

    :cond_3
    invoke-static {}, Lf9/h;->e()Lf9/h;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/h;->g(Landroid/content/Context;)Z

    :goto_3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_4

    return-void

    :cond_4
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    const-string p4, "::"

    invoke-virtual {p3, p4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result p4

    const/4 p5, 0x2

    add-int/2addr p4, p5

    invoke-virtual {p3, p4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/String;->hashCode()I

    const/4 v1, -0x1

    invoke-virtual {p4}, Ljava/lang/String;->hashCode()I

    move-result v2

    const/4 v3, 0x0

    sparse-switch v2, :sswitch_data_0

    :goto_5
    const/4 p5, -0x1

    goto :goto_6

    :sswitch_0
    const-string p5, "created"

    invoke-virtual {p4, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-nez p4, :cond_5

    goto :goto_5

    :cond_5
    const/4 p5, 0x3

    goto :goto_6

    :sswitch_1
    const-string v2, "displayed"

    invoke-virtual {p4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-nez p4, :cond_8

    goto :goto_5

    :sswitch_2
    const-string p5, "dismissed"

    invoke-virtual {p4, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-nez p4, :cond_6

    goto :goto_5

    :cond_6
    const/4 p5, 0x1

    goto :goto_6

    :sswitch_3
    const-string p5, "action"

    invoke-virtual {p4, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-nez p4, :cond_7

    goto :goto_5

    :cond_7
    const/4 p5, 0x0

    :cond_8
    :goto_6
    packed-switch p5, :pswitch_data_0

    goto :goto_4

    :pswitch_0
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p4

    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lh9/b;

    invoke-virtual {p4, p1, p3}, Lw8/a;->g(Landroid/content/Context;Lh9/b;)V

    goto :goto_4

    :pswitch_1
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p4

    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lh9/b;

    invoke-virtual {p4, p1, p3}, Lw8/a;->i(Landroid/content/Context;Lh9/b;)V

    goto :goto_4

    :pswitch_2
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p4

    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lh9/a;

    invoke-virtual {p4, p1, p3}, Lw8/a;->h(Landroid/content/Context;Lh9/a;)V

    goto :goto_4

    :pswitch_3
    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object p4

    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lh9/a;

    invoke-virtual {p4, p1, p3, v3}, Lw8/a;->f(Landroid/content/Context;Lh9/a;Z)V

    goto/16 :goto_4

    :cond_9
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x54d081ca -> :sswitch_3
        0x98144a9 -> :sswitch_2
        0xec1fce1 -> :sswitch_1
        0x3d4e7ee8 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public h(Landroid/content/Context;Lh9/b;)V
    .locals 1

    invoke-static {}, Lf9/f;->e()Lf9/f;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lf9/f;->i(Landroid/content/Context;Lh9/b;)Z

    invoke-static {}, Lf9/f;->e()Lf9/f;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/f;->d(Landroid/content/Context;)Z

    return-void
.end method

.method public i(Landroid/content/Context;Lh9/a;)V
    .locals 1

    invoke-static {}, Lf9/h;->e()Lf9/h;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lf9/h;->i(Landroid/content/Context;Lh9/a;)Z

    invoke-static {}, Lf9/h;->e()Lf9/h;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/h;->d(Landroid/content/Context;)Z

    return-void
.end method

.method public j(Landroid/content/Context;Lh9/b;)V
    .locals 1

    invoke-static {}, Lf9/i;->e()Lf9/i;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lf9/i;->i(Landroid/content/Context;Lh9/b;)Z

    invoke-static {}, Lf9/i;->e()Lf9/i;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/i;->d(Landroid/content/Context;)Z

    return-void
.end method
