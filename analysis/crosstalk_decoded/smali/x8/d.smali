.class public Lx8/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static d:Ljava/lang/String; = "NotificationBuilder"

.field private static e:Ljava/lang/String;

.field private static f:Landroid/support/v4/media/session/MediaSessionCompat;

.field public static final g:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lg9/k;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Lk9/b;

.field private final b:Lk9/o;

.field private final c:Lf9/o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Lx8/d;->g:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method constructor <init>(Lk9/o;Lk9/b;Lf9/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx8/d;->b:Lk9/o;

    iput-object p2, p0, Lx8/d;->a:Lk9/b;

    iput-object p3, p0, Lx8/d;->c:Lf9/o;

    return-void
.end method

.method private A(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 4

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->F:Ljava/lang/Integer;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ltz v0, :cond_1

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->p:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->F:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    mul-int/lit16 p1, p1, 0x3e8

    int-to-long v2, p1

    sub-long/2addr v0, v2

    invoke-virtual {p2, v0, v1}, Landroidx/core/app/w$e;->O(J)Landroidx/core/app/w$e;

    const/4 p1, 0x1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->L(Z)Landroidx/core/app/w$e;

    :cond_1
    :goto_0
    return-void
.end method

.method private B(Landroid/content/Context;Lg9/f;)V
    .locals 0

    iget-object p2, p2, Lg9/f;->F:Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-virtual {p0, p1}, Lx8/d;->f(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method private C(Landroid/content/Context;Lg9/l;)V
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    invoke-static {}, Lf9/k;->a()Lf9/k;

    move-result-object v0

    invoke-virtual {v0, v2}, Lf9/k;->b(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v2, v4}, Lx8/d;->k(Landroid/content/Context;Ljava/lang/String;)Landroid/content/res/Resources;

    move-result-object v5

    iget-object v0, v3, Lg9/l;->k:Lg9/g;

    if-eqz v0, :cond_3

    iget-object v0, v0, Lg9/g;->P:Ljava/lang/String;

    const/4 v6, 0x0

    const/4 v7, 0x1

    const-string v8, "%s"

    const-string v9, "(?<!\\\\\\\\)%@"

    const-string v10, "string"

    if-eqz v0, :cond_1

    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v0, v10, v12}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    invoke-virtual {v5, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v11

    invoke-virtual {v11, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    if-nez v11, :cond_1

    invoke-virtual {v0, v9, v8}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v11, v3, Lg9/l;->k:Lg9/g;

    iget-object v11, v11, Lg9/g;->R:Ljava/util/List;

    if-eqz v11, :cond_0

    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_0
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_0

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    new-array v13, v7, [Ljava/lang/Object;

    aput-object v12, v13, v6

    invoke-static {v0, v13}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    iget-object v11, v3, Lg9/l;->k:Lg9/g;

    iput-object v0, v11, Lg9/g;->m:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    move-object/from16 v17, v0

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v12

    sget-object v13, Lx8/d;->d:Ljava/lang/String;

    const-string v14, "INVALID_ARGUMENTS"

    const-string v15, "The key or args requested are invalid for title translation"

    const-string v16, "arguments.invalid"

    invoke-virtual/range {v12 .. v17}, Lb9/b;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_1
    :goto_1
    iget-object v0, v3, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->Q:Ljava/lang/String;

    if-eqz v0, :cond_3

    :try_start_1
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v11, v0, v10, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    invoke-virtual {v5, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    invoke-virtual {v2, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_3

    invoke-virtual {v0, v9, v8}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v2, v3, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->S:Ljava/util/List;

    if-eqz v2, :cond_2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    new-array v8, v7, [Ljava/lang/Object;

    aput-object v5, v8, v6

    invoke-static {v0, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_2
    iget-object v2, v3, Lg9/l;->k:Lg9/g;

    iput-object v0, v2, Lg9/g;->n:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception v0

    move-object v10, v0

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v5

    sget-object v6, Lx8/d;->d:Ljava/lang/String;

    const-string v7, "INVALID_ARGUMENTS"

    const-string v8, "The key or args requested are invalid for body translation"

    const-string v9, "arguments.invalid"

    invoke-virtual/range {v5 .. v10}, Lb9/b;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_3
    :goto_3
    iget-object v0, v3, Lg9/l;->n:Ljava/util/Map;

    if-nez v0, :cond_4

    return-void

    :cond_4
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    return-void

    :cond_5
    iget-object v0, v3, Lg9/l;->n:Ljava/util/Map;

    invoke-direct {v1, v0, v4}, Lx8/d;->m(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_6

    return-void

    :cond_6
    iget-object v2, v3, Lg9/l;->n:Ljava/util/Map;

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg9/j;

    if-nez v0, :cond_7

    return-void

    :cond_7
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    iget-object v4, v0, Lg9/j;->i:Ljava/lang/String;

    invoke-virtual {v2, v4}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_8

    iget-object v2, v3, Lg9/l;->k:Lg9/g;

    iget-object v4, v0, Lg9/j;->i:Ljava/lang/String;

    iput-object v4, v2, Lg9/g;->m:Ljava/lang/String;

    :cond_8
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    iget-object v4, v0, Lg9/j;->j:Ljava/lang/String;

    invoke-virtual {v2, v4}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_9

    iget-object v2, v3, Lg9/l;->k:Lg9/g;

    iget-object v4, v0, Lg9/j;->j:Ljava/lang/String;

    iput-object v4, v2, Lg9/g;->n:Ljava/lang/String;

    :cond_9
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    iget-object v4, v0, Lg9/j;->k:Ljava/lang/String;

    invoke-virtual {v2, v4}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_a

    iget-object v2, v3, Lg9/l;->k:Lg9/g;

    iget-object v4, v0, Lg9/j;->k:Ljava/lang/String;

    iput-object v4, v2, Lg9/g;->o:Ljava/lang/String;

    :cond_a
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    iget-object v4, v0, Lg9/j;->l:Ljava/lang/String;

    invoke-virtual {v2, v4}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_b

    iget-object v2, v3, Lg9/l;->k:Lg9/g;

    iget-object v4, v0, Lg9/j;->l:Ljava/lang/String;

    iput-object v4, v2, Lg9/g;->w:Ljava/lang/String;

    :cond_b
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    iget-object v4, v0, Lg9/j;->m:Ljava/lang/String;

    invoke-virtual {v2, v4}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_c

    iget-object v2, v3, Lg9/l;->k:Lg9/g;

    iget-object v4, v0, Lg9/j;->m:Ljava/lang/String;

    iput-object v4, v2, Lg9/g;->y:Ljava/lang/String;

    :cond_c
    iget-object v2, v0, Lg9/j;->n:Ljava/util/Map;

    if-nez v2, :cond_d

    return-void

    :cond_d
    iget-object v2, v3, Lg9/l;->m:Ljava/util/List;

    if-nez v2, :cond_e

    return-void

    :cond_e
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_f
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg9/c;

    iget-object v4, v0, Lg9/j;->n:Ljava/util/Map;

    iget-object v5, v3, Lg9/c;->i:Ljava/lang/String;

    invoke-interface {v4, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    iget-object v4, v0, Lg9/j;->n:Ljava/util/Map;

    iget-object v5, v3, Lg9/c;->i:Ljava/lang/String;

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    iput-object v4, v3, Lg9/c;->k:Ljava/lang/String;

    goto :goto_4

    :cond_10
    return-void
.end method

.method private D(Landroid/content/Context;Landroid/app/PendingIntent;Lg9/l;Landroidx/core/app/w$e;)V
    .locals 0

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p1

    iget-object p3, p3, Lg9/l;->k:Lg9/g;

    iget-object p3, p3, Lg9/g;->A:Ljava/lang/Boolean;

    invoke-virtual {p1, p3}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    invoke-virtual {p4, p2, p1}, Landroidx/core/app/w$e;->q(Landroid/app/PendingIntent;Z)Landroidx/core/app/w$e;

    :cond_0
    return-void
.end method

.method private E(Lg9/l;Lg9/f;)V
    .locals 0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    invoke-virtual {p0, p1, p2}, Lx8/d;->i(Lg9/g;Lg9/f;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lg9/g;->s:Ljava/lang/String;

    return-void
.end method

.method private F(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 4

    iget-object p1, p2, Lg9/l;->k:Lg9/g;

    iget-object v0, p1, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->Messaging:Lme/carda/awesome_notifications/core/enumerators/j;

    if-eq v0, v1, :cond_3

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->MessagingGroup:Lme/carda/awesome_notifications/core/enumerators/j;

    if-ne v0, v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p1, p3}, Lx8/d;->i(Lg9/g;Lg9/f;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->r(Ljava/lang/String;)Landroidx/core/app/w$e;

    iget-boolean p1, p2, Lg9/l;->i:Z

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->t(Z)Landroidx/core/app/w$e;

    :cond_1
    iget-object p1, p2, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p3, Lg9/f;->y:Lme/carda/awesome_notifications/core/enumerators/f;

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/f;->Asc:Lme/carda/awesome_notifications/core/enumerators/f;

    if-ne p2, v0, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    goto :goto_0

    :cond_2
    const-wide v0, 0x7fffffffffffffffL

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v0, v2

    :goto_0
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->F(Ljava/lang/String;)Landroidx/core/app/w$e;

    iget-object p1, p3, Lg9/f;->z:Lme/carda/awesome_notifications/core/enumerators/e;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->s(I)Landroidx/core/app/w$e;

    :cond_3
    :goto_1
    return-void
.end method

.method private G(Lg9/f;Landroidx/core/app/w$e;)V
    .locals 0

    iget-object p1, p1, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/i;->m(Lme/carda/awesome_notifications/core/enumerators/i;)I

    move-result p1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->A(I)Landroidx/core/app/w$e;

    return-void
.end method

.method private H(Landroid/content/Context;Lg9/g;Landroidx/core/app/w$e;)Ljava/lang/Boolean;
    .locals 3

    new-instance p1, Landroidx/core/app/w$g;

    invoke-direct {p1}, Landroidx/core/app/w$g;-><init>()V

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p2, Lg9/g;->n:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p2, Lg9/g;->n:Ljava/lang/String;

    const-string v2, "\\r?\\n"

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v0}, Lk9/k;->a(Ljava/util/List;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_1
    iget-object v1, p0, Lx8/d;->b:Lk9/o;

    iget-object v2, p2, Lg9/g;->o:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "+ "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " more"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_2
    iget-object v1, p2, Lg9/g;->n:Ljava/lang/String;

    invoke-static {v1}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v1

    :goto_0
    invoke-virtual {p1, v1}, Landroidx/core/app/w$g;->j(Ljava/lang/CharSequence;)Landroidx/core/app/w$g;

    iget-object v1, p0, Lx8/d;->b:Lk9/o;

    iget-object v2, p2, Lg9/g;->m:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p2, Lg9/g;->m:Ljava/lang/String;

    invoke-static {v1}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroidx/core/app/w$g;->i(Ljava/lang/CharSequence;)Landroidx/core/app/w$g;

    :cond_3
    iget-object p2, p2, Lg9/g;->o:Ljava/lang/String;

    if-eqz p2, :cond_4

    invoke-static {p2}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/core/app/w$g;->j(Ljava/lang/CharSequence;)Landroidx/core/app/w$g;

    :cond_4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/core/app/w$g;->h(Ljava/lang/CharSequence;)Landroidx/core/app/w$g;

    goto :goto_1

    :cond_5
    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->H(Landroidx/core/app/w$i;)Landroidx/core/app/w$e;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1
.end method

.method private I(Landroid/content/Context;Lg9/l;Landroidx/core/app/w$e;)V
    .locals 3

    iget-object v0, p2, Lg9/l;->k:Lg9/g;

    iget-object v1, v0, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/j;->BigPicture:Lme/carda/awesome_notifications/core/enumerators/j;

    if-ne v1, v2, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Lg9/g;->w:Ljava/lang/String;

    iget-object v1, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v1, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lx8/d;->a:Lk9/b;

    iget-object p2, p2, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->T:Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-virtual {v1, p1, v0, p2}, Lk9/b;->h(Landroid/content/Context;Ljava/lang/String;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->u(Landroid/graphics/Bitmap;)Landroidx/core/app/w$e;

    :cond_1
    return-void
.end method

.method private J(Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 7

    :try_start_0
    sget-object v0, Lx8/d$b;->a:[I

    iget-object v1, p3, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    goto :goto_0

    :pswitch_1
    const/4 v3, 0x1

    iget-object v4, p3, Lg9/l;->k:Lg9/g;

    move-object v1, p0

    move-object v2, p1

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lx8/d;->P(Landroid/content/Context;ZLg9/g;Lg9/f;Landroidx/core/app/w$e;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    return-void

    :pswitch_2
    const/4 v2, 0x0

    iget-object v3, p3, Lg9/l;->k:Lg9/g;

    move-object v0, p0

    move-object v1, p1

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lx8/d;->P(Landroid/content/Context;ZLg9/g;Lg9/f;Landroidx/core/app/w$e;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    return-void

    :pswitch_3
    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object v3, p5

    move-object v4, p2

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lx8/d;->N(Landroid/content/Context;Lg9/l;Landroidx/core/app/w$e;Landroid/content/Intent;Lg9/f;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    return-void

    :pswitch_4
    invoke-direct {p0, p3, p5}, Lx8/d;->T(Lg9/l;Landroidx/core/app/w$e;)V

    goto :goto_0

    :pswitch_5
    invoke-direct {p0, p1, p3, p5}, Lx8/d;->u(Landroid/content/Context;Lg9/l;Landroidx/core/app/w$e;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    return-void

    :pswitch_6
    iget-object p2, p3, Lg9/l;->k:Lg9/g;

    invoke-direct {p0, p1, p2, p5}, Lx8/d;->v(Landroid/content/Context;Lg9/g;Landroidx/core/app/w$e;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    return-void

    :pswitch_7
    iget-object p2, p3, Lg9/l;->k:Lg9/g;

    invoke-direct {p0, p1, p2, p5}, Lx8/d;->H(Landroid/content/Context;Lg9/g;Landroidx/core/app/w$e;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    sget-object p2, Lx8/d;->d:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Le9/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private K(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 0

    iget-object p1, p2, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->H:Ljava/lang/Integer;

    if-nez p1, :cond_0

    invoke-direct {p0, p2, p3}, Lx8/d;->j(Lg9/l;Lg9/f;)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-direct {p0, p2, p3, p4}, Lx8/d;->h(Lg9/l;Lg9/f;Landroidx/core/app/w$e;)Ljava/lang/Integer;

    move-result-object p1

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->j(I)Landroidx/core/app/w$e;

    return-void
.end method

.method private L(Lg9/f;Landroidx/core/app/w$e;)V
    .locals 3

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v0

    iget-object v1, p1, Lg9/f;->t:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Lg9/f;->u:Ljava/lang/Integer;

    const/4 v1, -0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lk9/i;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p1, Lg9/f;->v:Ljava/lang/Integer;

    const/16 v2, 0x12c

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lk9/i;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object v1

    iget-object p1, p1, Lg9/f;->w:Ljava/lang/Integer;

    const/16 v2, 0x2bc

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {p1, v2}, Lk9/i;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {p2, v0, v1, p1}, Landroidx/core/app/w$e;->v(III)Landroidx/core/app/w$e;

    :cond_0
    return-void
.end method

.method private M(Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 2

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v0

    iget-object v1, p1, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->x:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result v0

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v1

    iget-object p2, p2, Lg9/f;->D:Ljava/lang/Boolean;

    invoke-virtual {v1, p2}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p2

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    :goto_0
    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->y(Z)Landroidx/core/app/w$e;

    goto :goto_1

    :cond_0
    if-eqz p2, :cond_1

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p2

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->x:Ljava/lang/Boolean;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p2, p1, v0}, Lk9/c;->c(Ljava/lang/Boolean;Ljava/lang/Boolean;)Z

    move-result p1

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method private N(Landroid/content/Context;Lg9/l;Landroidx/core/app/w$e;Landroid/content/Intent;Lg9/f;)Ljava/lang/Boolean;
    .locals 18

    move-object/from16 v6, p0

    move-object/from16 v4, p2

    move-object/from16 v7, p3

    iget-object v8, v4, Lg9/l;->k:Lg9/g;

    if-nez v8, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_0
    iget-object v0, v4, Lg9/l;->m:Ljava/util/List;

    if-nez v0, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v9, 0x0

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_3

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg9/c;

    iget-object v3, v3, Lg9/c;->q:Ljava/lang/Boolean;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v2

    iget-object v3, v8, Lg9/g;->s:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->n(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_4

    invoke-static/range {p1 .. p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v2

    iget-object v2, v2, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    iget-object v3, v8, Lg9/g;->s:Ljava/lang/String;

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_4

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-lez v3, :cond_4

    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v8, Lg9/g;->k:Ljava/lang/Integer;

    :cond_4
    invoke-direct {v6, v1}, Lx8/d;->f0(Ljava/util/ArrayList;)[I

    move-result-object v10

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1d

    if-lt v1, v2, :cond_10

    sget-object v2, Lx8/d;->f:Landroid/support/v4/media/session/MediaSessionCompat;

    if-eqz v2, :cond_f

    new-instance v2, Landroid/support/v4/media/MediaMetadataCompat$b;

    invoke-direct {v2}, Landroid/support/v4/media/MediaMetadataCompat$b;-><init>()V

    iget-object v3, v8, Lg9/g;->m:Ljava/lang/String;

    if-eqz v3, :cond_5

    const-string v5, "android.media.metadata.TITLE"

    invoke-virtual {v2, v5, v3}, Landroid/support/v4/media/MediaMetadataCompat$b;->c(Ljava/lang/String;Ljava/lang/String;)Landroid/support/v4/media/MediaMetadataCompat$b;

    :cond_5
    iget-object v3, v8, Lg9/g;->n:Ljava/lang/String;

    if-eqz v3, :cond_6

    const-string v5, "android.media.metadata.ARTIST"

    invoke-virtual {v2, v5, v3}, Landroid/support/v4/media/MediaMetadataCompat$b;->c(Ljava/lang/String;Ljava/lang/String;)Landroid/support/v4/media/MediaMetadataCompat$b;

    :cond_6
    iget-object v3, v8, Lg9/g;->M:Ljava/lang/Integer;

    if-eqz v3, :cond_7

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    mul-int/lit16 v3, v3, 0x3e8

    int-to-long v11, v3

    const-string v3, "android.media.metadata.DURATION"

    invoke-virtual {v2, v3, v11, v12}, Landroid/support/v4/media/MediaMetadataCompat$b;->b(Ljava/lang/String;J)Landroid/support/v4/media/MediaMetadataCompat$b;

    :cond_7
    sget-object v3, Lx8/d;->f:Landroid/support/v4/media/session/MediaSessionCompat;

    invoke-virtual {v2}, Landroid/support/v4/media/MediaMetadataCompat$b;->a()Landroid/support/v4/media/MediaMetadataCompat;

    move-result-object v2

    invoke-virtual {v3, v2}, Landroid/support/v4/media/session/MediaSessionCompat;->f(Landroid/support/v4/media/MediaMetadataCompat;)V

    iget-object v2, v8, Lg9/g;->I:Ljava/lang/Float;

    const/4 v3, 0x0

    if-nez v2, :cond_8

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iput-object v2, v8, Lg9/g;->I:Ljava/lang/Float;

    :cond_8
    iget-object v2, v8, Lg9/g;->O:Lme/carda/awesome_notifications/core/enumerators/m;

    if-nez v2, :cond_9

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/m;->playing:Lme/carda/awesome_notifications/core/enumerators/m;

    iput-object v2, v8, Lg9/g;->O:Lme/carda/awesome_notifications/core/enumerators/m;

    :cond_9
    iget-object v2, v8, Lg9/g;->N:Ljava/lang/Float;

    if-nez v2, :cond_a

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iput-object v2, v8, Lg9/g;->N:Ljava/lang/Float;

    :cond_a
    iget-object v2, v8, Lg9/g;->M:Ljava/lang/Integer;

    if-nez v2, :cond_b

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v8, Lg9/g;->M:Ljava/lang/Integer;

    :cond_b
    new-instance v11, Landroid/support/v4/media/session/PlaybackStateCompat$d;

    invoke-direct {v11}, Landroid/support/v4/media/session/PlaybackStateCompat$d;-><init>()V

    iget-object v2, v8, Lg9/g;->O:Lme/carda/awesome_notifications/core/enumerators/m;

    iget v12, v2, Lme/carda/awesome_notifications/core/enumerators/m;->rawValue:I

    iget-object v2, v8, Lg9/g;->I:Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    iget-object v3, v8, Lg9/g;->M:Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    int-to-float v3, v3

    mul-float v2, v2, v3

    const/high16 v3, 0x41200000    # 10.0f

    mul-float v2, v2, v3

    float-to-long v13, v2

    iget-object v2, v8, Lg9/g;->N:Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v15

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v16

    invoke-virtual/range {v11 .. v17}, Landroid/support/v4/media/session/PlaybackStateCompat$d;->c(IJFJ)Landroid/support/v4/media/session/PlaybackStateCompat$d;

    move-result-object v11

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_e

    const/4 v1, 0x0

    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_d

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg9/c;

    iget-object v3, v6, Lx8/d;->b:Lk9/o;

    iget-object v5, v2, Lg9/c;->j:Ljava/lang/String;

    invoke-virtual {v3, v5}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_c

    iget-object v3, v6, Lx8/d;->a:Lk9/b;

    iget-object v5, v2, Lg9/c;->j:Ljava/lang/String;

    move-object/from16 v12, p1

    invoke-virtual {v3, v12, v5}, Lk9/b;->j(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    goto :goto_2

    :cond_c
    move-object/from16 v12, p1

    const/4 v3, 0x0

    :goto_2
    new-instance v5, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction$b;

    iget-object v13, v2, Lg9/c;->i:Ljava/lang/String;

    iget-object v14, v2, Lg9/c;->k:Ljava/lang/String;

    invoke-direct {v5, v13, v14, v3}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction$b;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    iget-object v13, v2, Lg9/c;->m:Ljava/lang/Boolean;

    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    const-string v14, "enabled"

    invoke-virtual {v3, v14, v13}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    iget-object v13, v2, Lg9/c;->p:Ljava/lang/Boolean;

    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    const-string v14, "autoDismissible"

    invoke-virtual {v3, v14, v13}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    iget-object v13, v2, Lg9/c;->q:Ljava/lang/Boolean;

    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    const-string v14, "showInCompactView"

    invoke-virtual {v3, v14, v13}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    iget-object v2, v2, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    invoke-virtual {v2}, Lme/carda/awesome_notifications/core/enumerators/a;->g()Ljava/lang/String;

    move-result-object v2

    const-string v13, "actionType"

    invoke-virtual {v3, v13, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction$b;->b(Landroid/os/Bundle;)Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction$b;

    invoke-virtual {v5}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction$b;->a()Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    move-result-object v2

    invoke-virtual {v11, v2}, Landroid/support/v4/media/session/PlaybackStateCompat$d;->a(Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;)Landroid/support/v4/media/session/PlaybackStateCompat$d;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_d
    move-object/from16 v12, p1

    new-instance v13, Lx8/d$a;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p4

    move-object/from16 v4, p2

    move-object/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Lx8/d$a;-><init>(Lx8/d;Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;)V

    sget-object v0, Lx8/d;->f:Landroid/support/v4/media/session/MediaSessionCompat;

    invoke-virtual {v0, v13}, Landroid/support/v4/media/session/MediaSessionCompat;->d(Landroid/support/v4/media/session/MediaSessionCompat$b;)V

    :cond_e
    sget-object v0, Lx8/d;->f:Landroid/support/v4/media/session/MediaSessionCompat;

    invoke-virtual {v11}, Landroid/support/v4/media/session/PlaybackStateCompat$d;->b()Landroid/support/v4/media/session/PlaybackStateCompat;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/MediaSessionCompat;->g(Landroid/support/v4/media/session/PlaybackStateCompat;)V

    goto :goto_3

    :cond_f
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    sget-object v1, Lx8/d;->d:Ljava/lang/String;

    const-string v2, "INITIALIZATION_EXCEPTION"

    const-string v3, "There is no valid media session available"

    const-string v4, "insufficientRequirements"

    invoke-virtual {v0, v1, v2, v3, v4}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object v0

    throw v0

    :cond_10
    :goto_3
    new-instance v0, Landroidx/media/app/c;

    invoke-direct {v0}, Landroidx/media/app/c;-><init>()V

    sget-object v1, Lx8/d;->f:Landroid/support/v4/media/session/MediaSessionCompat;

    invoke-virtual {v1}, Landroid/support/v4/media/session/MediaSessionCompat;->b()Landroid/support/v4/media/session/MediaSessionCompat$Token;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/media/app/c;->h(Landroid/support/v4/media/session/MediaSessionCompat$Token;)Landroidx/media/app/c;

    move-result-object v0

    invoke-virtual {v0, v10}, Landroidx/media/app/c;->i([I)Landroidx/media/app/c;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media/app/c;->j(Z)Landroidx/media/app/c;

    move-result-object v0

    invoke-virtual {v7, v0}, Landroidx/core/app/w$e;->H(Landroidx/core/app/w$i;)Landroidx/core/app/w$e;

    iget-object v0, v6, Lx8/d;->b:Lk9/o;

    iget-object v2, v8, Lg9/g;->o:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_11

    iget-object v0, v8, Lg9/g;->o:Ljava/lang/String;

    invoke-virtual {v7, v0}, Landroidx/core/app/w$e;->I(Ljava/lang/CharSequence;)Landroidx/core/app/w$e;

    :cond_11
    iget-object v0, v8, Lg9/g;->I:Ljava/lang/Float;

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Ljava/lang/Float;->intValue()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x64

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v0, v2, v4}, Lk9/i;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_13

    iget-object v0, v8, Lg9/g;->I:Ljava/lang/Float;

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, Lk9/i;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v9, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget-object v2, v8, Lg9/g;->I:Ljava/lang/Float;

    if-nez v2, :cond_12

    goto :goto_4

    :cond_12
    const/4 v1, 0x0

    :goto_4
    invoke-virtual {v7, v3, v0, v1}, Landroidx/core/app/w$e;->B(IIZ)Landroidx/core/app/w$e;

    :cond_13
    invoke-virtual {v7, v9}, Landroidx/core/app/w$e;->D(Z)Landroidx/core/app/w$e;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0
.end method

.method private P(Landroid/content/Context;ZLg9/g;Lg9/f;Landroidx/core/app/w$e;)Ljava/lang/Boolean;
    .locals 8

    iget-object v0, p3, Lg9/g;->m:Ljava/lang/String;

    iget-object v1, p3, Lg9/g;->o:Ljava/lang/String;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    invoke-virtual {v2, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_0
    invoke-virtual {p0, p3, p4}, Lx8/d;->i(Lg9/g;Lg9/f;)Ljava/lang/String;

    move-result-object p4

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_1

    const-string v3, ".Gr"

    goto :goto_0

    :cond_1
    const-string v3, ""

    :goto_0
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p3, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v4

    iget-object v4, v4, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->g:Ljava/util/Map;

    invoke-interface {v4, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/util/List;

    if-eqz p4, :cond_3

    invoke-interface {p4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    invoke-interface {p4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    invoke-static {p4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    goto :goto_2

    :cond_3
    :goto_1
    sget-object p4, Lx8/d;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p4, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_2
    new-instance p4, Lg9/k;

    iget-object v4, p3, Lg9/g;->n:Ljava/lang/String;

    iget-object v5, p3, Lg9/g;->w:Ljava/lang/String;

    invoke-direct {p4, v0, v1, v4, v5}, Lg9/k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v4, p3, Lg9/g;->q:Ljava/util/List;

    invoke-static {v4}, Lk9/k;->a(Ljava/util/List;)Z

    move-result v5

    if-eqz v5, :cond_4

    sget-object v4, Lx8/d;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v4, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-nez v4, :cond_4

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    :cond_4
    invoke-interface {v4, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lx8/d;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p4, v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    iput-object p4, p3, Lg9/g;->k:Ljava/lang/Integer;

    iput-object v4, p3, Lg9/g;->q:Ljava/util/List;

    new-instance p4, Landroidx/core/app/w$h;

    invoke-direct {p4, v0}, Landroidx/core/app/w$h;-><init>(Ljava/lang/CharSequence;)V

    iget-object v2, p3, Lg9/g;->q:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/16 v4, 0x1c

    if-eqz v3, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg9/k;

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v5, v4, :cond_7

    new-instance v4, Landroidx/core/app/o1$b;

    invoke-direct {v4}, Landroidx/core/app/o1$b;-><init>()V

    invoke-virtual {v4, v0}, Landroidx/core/app/o1$b;->f(Ljava/lang/CharSequence;)Landroidx/core/app/o1$b;

    move-result-object v4

    iget-object v5, v3, Lg9/k;->l:Ljava/lang/String;

    if-eqz v5, :cond_5

    goto :goto_4

    :cond_5
    iget-object v5, p3, Lg9/g;->w:Ljava/lang/String;

    :goto_4
    iget-object v6, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v6, v5}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-nez v6, :cond_6

    iget-object v6, p0, Lx8/d;->a:Lk9/b;

    iget-object v7, p3, Lg9/g;->T:Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    invoke-virtual {v6, p1, v5, v7}, Lk9/b;->h(Landroid/content/Context;Ljava/lang/String;Z)Landroid/graphics/Bitmap;

    move-result-object v5

    if-eqz v5, :cond_6

    invoke-static {v5}, Landroidx/core/graphics/drawable/IconCompat;->e(Landroid/graphics/Bitmap;)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroidx/core/app/o1$b;->c(Landroidx/core/graphics/drawable/IconCompat;)Landroidx/core/app/o1$b;

    :cond_6
    invoke-virtual {v4}, Landroidx/core/app/o1$b;->a()Landroidx/core/app/o1;

    move-result-object v4

    iget-object v5, v3, Lg9/k;->k:Ljava/lang/String;

    iget-object v3, v3, Lg9/k;->m:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-virtual {p4, v5, v6, v7, v4}, Landroidx/core/app/w$h;->i(Ljava/lang/CharSequence;JLandroidx/core/app/o1;)Landroidx/core/app/w$h;

    goto :goto_3

    :cond_7
    iget-object v4, v3, Lg9/k;->k:Ljava/lang/String;

    iget-object v5, v3, Lg9/k;->m:Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    iget-object v3, v3, Lg9/k;->i:Ljava/lang/String;

    invoke-virtual {p4, v4, v5, v6, v3}, Landroidx/core/app/w$h;->j(Ljava/lang/CharSequence;JLjava/lang/CharSequence;)Landroidx/core/app/w$h;

    goto :goto_3

    :cond_8
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt p1, v4, :cond_9

    iget-object p1, p3, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    sget-object p3, Lme/carda/awesome_notifications/core/enumerators/j;->MessagingGroup:Lme/carda/awesome_notifications/core/enumerators/j;

    if-ne p1, p3, :cond_9

    invoke-virtual {p4, v1}, Landroidx/core/app/w$h;->p(Ljava/lang/CharSequence;)Landroidx/core/app/w$h;

    invoke-virtual {p4, p2}, Landroidx/core/app/w$h;->q(Z)Landroidx/core/app/w$h;

    :cond_9
    invoke-virtual {p5, p4}, Landroidx/core/app/w$e;->H(Landroidx/core/app/w$i;)Landroidx/core/app/w$e;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1
.end method

.method private Q(Lg9/l;)V
    .locals 1

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->k:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-gez v0, :cond_1

    :cond_0
    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    invoke-static {}, Lk9/i;->c()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p1, Lg9/g;->k:Ljava/lang/Integer;

    :cond_1
    return-void
.end method

.method private R(Lg9/l;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/core/app/w$e;)V
    .locals 0

    invoke-virtual {p4, p2}, Landroidx/core/app/w$e;->l(Landroid/app/PendingIntent;)Landroidx/core/app/w$e;

    iget-boolean p1, p1, Lg9/l;->i:Z

    if-nez p1, :cond_0

    invoke-virtual {p4, p3}, Landroidx/core/app/w$e;->o(Landroid/app/PendingIntent;)Landroidx/core/app/w$e;

    :cond_0
    return-void
.end method

.method private S(Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 2

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->ProgressBar:Lme/carda/awesome_notifications/core/enumerators/j;

    if-eq p1, v1, :cond_1

    iget-object p1, p2, Lg9/f;->E:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0, p1}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->z(Z)Landroidx/core/app/w$e;

    return-void
.end method

.method private T(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 3

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->I:Ljava/lang/Float;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, Lk9/i;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v2, 0x64

    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->I:Ljava/lang/Float;

    if-nez p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    invoke-virtual {p2, v2, v0, v1}, Landroidx/core/app/w$e;->B(IIZ)Landroidx/core/app/w$e;

    return-void
.end method

.method private U(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 2

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p1, Lg9/l;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->Default:Lme/carda/awesome_notifications/core/enumerators/j;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/CharSequence;

    const/4 v1, 0x0

    iget-object p1, p1, Lg9/l;->j:Ljava/lang/String;

    aput-object p1, v0, v1

    invoke-virtual {p2, v0}, Landroidx/core/app/w$e;->C([Ljava/lang/CharSequence;)Landroidx/core/app/w$e;

    :cond_0
    return-void
.end method

.method private V(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 2

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->p:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, p1, v1}, Lk9/c;->c(Ljava/lang/Boolean;Ljava/lang/Boolean;)Z

    move-result p1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->D(Z)Landroidx/core/app/w$e;

    return-void
.end method

.method private W(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 2

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p2, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->v:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p3, p0, Lx8/d;->a:Lk9/b;

    iget-object p2, p2, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->v:Ljava/lang/String;

    invoke-virtual {p3, p1, p2}, Lk9/b;->j(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    :goto_0
    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->E(I)Landroidx/core/app/w$e;

    goto :goto_1

    :cond_0
    iget-object p2, p0, Lx8/d;->b:Lk9/o;

    iget-object v0, p3, Lg9/f;->B:Ljava/lang/String;

    invoke-virtual {p2, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_1

    iget-object p2, p0, Lx8/d;->a:Lk9/b;

    iget-object p3, p3, Lg9/f;->B:Ljava/lang/String;

    invoke-virtual {p2, p1, p3}, Lk9/b;->j(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lf9/g;->f(Landroid/content/Context;)Lf9/g;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/g;->d(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p2

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object p2, p3, Lg9/f;->A:Ljava/lang/Integer;

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_2
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const-string p3, "ic_launcher"

    const-string v0, "mipmap"

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p3, v0, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-lez p1, :cond_4

    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->E(I)Landroidx/core/app/w$e;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_1

    :cond_3
    iget-object p3, p0, Lx8/d;->a:Lk9/b;

    invoke-virtual {p3, p1, p2}, Lk9/b;->j(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-lez p1, :cond_4

    goto :goto_0

    :cond_4
    :goto_1
    return-void
.end method

.method private X(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 2

    iget-object v0, p2, Lg9/l;->k:Lg9/g;

    iget-boolean v0, v0, Lg9/g;->i:Z

    if-nez v0, :cond_1

    iget-object v0, p2, Lg9/l;->j:Ljava/lang/String;

    if-nez v0, :cond_1

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v0

    iget-object v1, p3, Lg9/f;->o:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p2, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->t:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p2, p3, Lg9/f;->p:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object p2, p2, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->t:Ljava/lang/String;

    :goto_0
    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    iget-object p3, p3, Lg9/f;->q:Lme/carda/awesome_notifications/core/enumerators/b;

    invoke-virtual {v0, p1, p3, p2}, Lf9/e;->m(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/b;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->G(Landroid/net/Uri;)Landroidx/core/app/w$e;

    return-void
.end method

.method private Y(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->o:Ljava/lang/String;

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-static {p1}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->I(Ljava/lang/CharSequence;)Landroidx/core/app/w$e;

    return-void
.end method

.method private Z(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 3

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p1, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->L:Ljava/lang/String;

    const-string v2, ""

    invoke-virtual {v0, v1, v2}, Lk9/o;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lx8/d;->b:Lk9/o;

    iget-object v2, p1, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->o:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, Lk9/o;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lx8/d;->b:Lk9/o;

    iget-object v2, p1, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->n:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, Lk9/o;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lx8/d;->b:Lk9/o;

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->m:Ljava/lang/String;

    invoke-virtual {v1, v0, p1}, Lk9/o;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->J(Ljava/lang/CharSequence;)Landroidx/core/app/w$e;

    return-void
.end method

.method private a0(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 2

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->K:Ljava/lang/Integer;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x1

    if-ge v0, v1, :cond_1

    return-void

    :cond_1
    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->K:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    mul-int/lit16 p1, p1, 0x3e8

    int-to-long v0, p1

    invoke-virtual {p2, v0, v1}, Landroidx/core/app/w$e;->K(J)Landroidx/core/app/w$e;

    return-void
.end method

.method private b0(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->m:Ljava/lang/String;

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-static {p1}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->n(Ljava/lang/CharSequence;)Landroidx/core/app/w$e;

    return-void
.end method

.method private c0(Lg9/f;Landroidx/core/app/w$e;)V
    .locals 3

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v0

    iget-object v1, p1, Lg9/f;->r:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p1, Lg9/f;->s:[J

    if-eqz p1, :cond_1

    array-length v0, p1

    if-lez v0, :cond_1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->M([J)Landroidx/core/app/w$e;

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    new-array p1, p1, [J

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    aput-wide v1, p1, v0

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->M([J)Landroidx/core/app/w$e;

    :cond_1
    :goto_0
    return-void
.end method

.method private d0(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 0

    iget-object p1, p2, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->W:Lme/carda/awesome_notifications/core/enumerators/n;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p3, Lg9/f;->G:Lme/carda/awesome_notifications/core/enumerators/n;

    :goto_0
    invoke-static {p1}, Lme/carda/awesome_notifications/core/enumerators/n;->k(Lme/carda/awesome_notifications/core/enumerators/n;)I

    move-result p1

    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->N(I)Landroidx/core/app/w$e;

    return-void
.end method

.method private e0(Landroid/content/Context;Lg9/l;)V
    .locals 0

    iget-object p2, p2, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->z:Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-virtual {p0, p1}, Lx8/d;->k0(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method private f0(Ljava/util/ArrayList;)[I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;)[I"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-gtz v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [I

    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_1

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    aput v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-object v1

    :cond_2
    :goto_1
    new-array p1, v0, [I

    return-object p1
.end method

.method private g0(Ljava/lang/String;)Ljava/lang/Class;
    .locals 5

    :try_start_0
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    sget-object v1, Lx8/d;->d:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Was not possible to resolve the class named \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "class.notFound."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v3, "CLASS_NOT_FOUND"

    invoke-virtual {v0, v1, v3, v2, p1}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method private h(Lg9/l;Lg9/f;Landroidx/core/app/w$e;)Ljava/lang/Integer;
    .locals 2

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->H:Ljava/lang/Integer;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lk9/i;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->k(Z)Landroidx/core/app/w$e;

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1, p2}, Lx8/d;->j(Lg9/l;Lg9/f;)Ljava/lang/Integer;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method private j(Lg9/l;Lg9/f;)Ljava/lang/Integer;
    .locals 0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->G:Ljava/lang/Integer;

    iget-object p2, p2, Lg9/f;->C:Ljava/lang/Long;

    invoke-static {p1, p2}, Lk9/i;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object p1

    const/high16 p2, -0x1000000

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p1, p2}, Lk9/i;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method private j0(Lg9/l;Lg9/f;Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    invoke-virtual {p0, v0, p2}, Lx8/d;->i(Lg9/g;Lg9/f;)Ljava/lang/String;

    move-result-object p2

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const-string v1, "id"

    invoke-virtual {p3, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p1, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "channelKey"

    invoke-virtual {p3, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "groupKey"

    invoke-virtual {p3, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p2, p1, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->C:Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    const-string v0, "autoDismissible"

    invoke-virtual {p3, v0, p2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const-string p2, "isAuthenticationRequired"

    const/4 v0, 0x0

    invoke-virtual {p3, p2, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    iget-object p2, p1, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p2, Lme/carda/awesome_notifications/core/enumerators/a;->Default:Lme/carda/awesome_notifications/core/enumerators/a;

    :goto_0
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "actionType"

    invoke-virtual {p3, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p2, p1, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->q:Ljava/util/List;

    invoke-static {p2}, Lk9/k;->a(Ljava/util/List;)Z

    move-result p2

    if-nez p2, :cond_2

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    invoke-virtual {p1}, Lg9/g;->P()Ljava/util/Map;

    move-result-object p1

    const/4 p2, 0x0

    const-string v0, "messages"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v1, v1, Ljava/util/List;

    if-eqz v1, :cond_1

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object p2, p1

    check-cast p2, Ljava/util/List;

    :cond_1
    if-eqz p2, :cond_2

    check-cast p2, Ljava/io/Serializable;

    invoke-virtual {p3, v0, p2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    :cond_2
    return-void
.end method

.method private k(Landroid/content/Context;Ljava/lang/String;)Landroid/content/res/Resources;
    .locals 3

    const-string v0, "-"

    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    aget-object v0, p2, v0

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    array-length v1, p2

    const/4 v2, 0x1

    if-le v1, v2, :cond_0

    aget-object p2, p2, v2

    invoke-virtual {p2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const-string p2, ""

    :goto_0
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance p2, Ljava/util/Locale;

    invoke-direct {p2, v0}, Ljava/util/Locale;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/util/Locale;

    invoke-direct {v1, v0, p2}, Ljava/util/Locale;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    move-object p2, v1

    :goto_1
    new-instance v0, Landroid/content/res/Configuration;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    invoke-virtual {v0, p2}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    invoke-virtual {p1, v0}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    return-object p1
.end method

.method private m(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg9/j;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p2

    :cond_0
    const-string v0, "-"

    const-string v1, "_"

    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p2

    new-instance v2, Ljava/util/TreeSet;

    new-instance v3, Lx8/a;

    invoke-direct {v3}, Lx8/a;-><init>()V

    invoke-direct {v2, v3}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {v2, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v2, 0x0

    move-object v3, v2

    move-object v4, v3

    move-object v5, v4

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v6, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    move-object v3, v6

    goto :goto_0

    :cond_2
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_3

    move-object v4, v6

    goto :goto_0

    :cond_3
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p2, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_1

    move-object v5, v6

    goto :goto_0

    :cond_4
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object p1

    invoke-virtual {p1, v3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_5

    return-object v3

    :cond_5
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object p1

    invoke-virtual {p1, v4}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_6

    return-object v4

    :cond_6
    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object p1

    invoke-virtual {p1, v5}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_7

    return-object v5

    :cond_7
    return-object v2
.end method

.method public static n()Lx8/d;
    .locals 4

    new-instance v0, Lx8/d;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    invoke-static {}, Lk9/b;->k()Lk9/b;

    move-result-object v2

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3}, Lx8/d;-><init>(Lk9/o;Lk9/b;Lf9/o;)V

    return-object v0
.end method

.method private o(Landroid/content/Context;Landroid/content/Intent;Lg9/f;Lg9/l;)Landroidx/core/app/w$e;
    .locals 7

    new-instance v6, Landroidx/core/app/w$e;

    iget-object v0, p4, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->l:Ljava/lang/String;

    invoke-direct {v6, p1, v0}, Landroidx/core/app/w$e;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-direct {p0, p1, p3, v6}, Lx8/d;->z(Landroid/content/Context;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4}, Lx8/d;->Q(Lg9/l;)V

    invoke-direct {p0, p1, p4}, Lx8/d;->C(Landroid/content/Context;Lg9/l;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->b0(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->w(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->Y(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, p3}, Lx8/d;->E(Lg9/l;Lg9/f;)V

    invoke-direct {p0, p1, p4, p3, v6}, Lx8/d;->W(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->U(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p1, p4, p3, v6}, Lx8/d;->F(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p1, p4, p3, v6}, Lx8/d;->d0(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->V(Lg9/l;Landroidx/core/app/w$e;)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p4

    move-object v4, p3

    move-object v5, v6

    invoke-direct/range {v0 .. v5}, Lx8/d;->J(Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->s(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->Z(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, p3, v6}, Lx8/d;->S(Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, p3, v6}, Lx8/d;->M(Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p3, v6}, Lx8/d;->G(Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->x(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->A(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v6}, Lx8/d;->a0(Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p1, p4, p3, v6}, Lx8/d;->X(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p3, v6}, Lx8/d;->c0(Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p3, v6}, Lx8/d;->L(Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p1, p4, p3, v6}, Lx8/d;->W(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p1, p4, v6}, Lx8/d;->I(Landroid/content/Context;Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p1, p4, p3, v6}, Lx8/d;->K(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p1, p2, p4, p3}, Lx8/d;->p(Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;)Landroid/app/PendingIntent;

    move-result-object v0

    invoke-direct {p0, p1, p2, p4, p3}, Lx8/d;->q(Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;)Landroid/app/PendingIntent;

    move-result-object v1

    invoke-direct {p0, p1, v0, p4, v6}, Lx8/d;->D(Landroid/content/Context;Landroid/app/PendingIntent;Lg9/l;Landroidx/core/app/w$e;)V

    invoke-direct {p0, p4, v0, v1, v6}, Lx8/d;->R(Lg9/l;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/core/app/w$e;)V

    move-object v0, p0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lx8/d;->d(Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    return-object v6
.end method

.method private p(Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;)Landroid/app/PendingIntent;
    .locals 10

    iget-object v0, p3, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v9, Lme/carda/awesome_notifications/core/enumerators/a;->Default:Lme/carda/awesome_notifications/core/enumerators/a;

    if-ne v0, v9, :cond_0

    invoke-virtual {p0, p1}, Lx8/d;->l(Landroid/content/Context;)Ljava/lang/Class;

    move-result-object v1

    goto :goto_0

    :cond_0
    sget-object v1, Lt8/a;->i:Ljava/lang/Class;

    :goto_0
    move-object v8, v1

    const-string v4, "SELECT_NOTIFICATION"

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v5, p3

    move-object v6, p4

    move-object v7, v0

    invoke-virtual/range {v1 .. v8}, Lx8/d;->c(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lg9/l;Lg9/f;Lme/carda/awesome_notifications/core/enumerators/a;Ljava/lang/Class;)Landroid/content/Intent;

    move-result-object p2

    if-ne v0, v9, :cond_1

    const/high16 p4, 0x4000000

    invoke-virtual {p2, p4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_1
    const/high16 p4, 0xa000000

    const/high16 v1, 0x8000000

    const/16 v2, 0x17

    iget-object p3, p3, Lg9/l;->k:Lg9/g;

    iget-object p3, p3, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    if-ne v0, v9, :cond_3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v2, :cond_2

    goto :goto_1

    :cond_2
    const/high16 p4, 0x8000000

    :goto_1
    invoke-static {p1, p3, p2, p4}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p1

    goto :goto_3

    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v2, :cond_4

    goto :goto_2

    :cond_4
    const/high16 p4, 0x8000000

    :goto_2
    invoke-static {p1, p3, p2, p4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p1

    :goto_3
    return-object p1
.end method

.method private q(Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;)Landroid/app/PendingIntent;
    .locals 9

    iget-object v0, p3, Lg9/l;->k:Lg9/g;

    iget-object v7, v0, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v8, Lt8/a;->j:Ljava/lang/Class;

    const-string v4, "DISMISSED_NOTIFICATION"

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v5, p3

    move-object v6, p4

    invoke-virtual/range {v1 .. v8}, Lx8/d;->c(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lg9/l;Lg9/f;Lme/carda/awesome_notifications/core/enumerators/a;Ljava/lang/Class;)Landroid/content/Intent;

    move-result-object p2

    iget-object p3, p3, Lg9/l;->k:Lg9/g;

    iget-object p3, p3, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x17

    if-lt p4, v0, :cond_0

    const/high16 p4, 0xa000000

    goto :goto_0

    :cond_0
    const/high16 p4, 0x8000000

    :goto_0
    invoke-static {p1, p3, p2, p4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p1

    return-object p1
.end method

.method private s(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 2

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->C:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, p1, v1}, Lk9/c;->c(Ljava/lang/Boolean;Ljava/lang/Boolean;)Z

    move-result p1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->g(Z)Landroidx/core/app/w$e;

    return-void
.end method

.method private t(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 1

    iget-object v0, p2, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->J:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-static {}, Lf9/b;->c()Lf9/b;

    move-result-object p3

    iget-object p2, p2, Lg9/l;->k:Lg9/g;

    iget-object p2, p2, Lg9/g;->J:Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p3, p1, p2}, Lf9/b;->i(Landroid/content/Context;I)V

    return-void

    :cond_0
    iget-boolean p2, p2, Lg9/l;->i:Z

    if-nez p2, :cond_1

    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p2

    iget-object p3, p3, Lg9/f;->l:Ljava/lang/Boolean;

    invoke-virtual {p2, p3}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-static {}, Lf9/b;->c()Lf9/b;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/b;->d(Landroid/content/Context;)I

    const/4 p1, 0x1

    invoke-virtual {p4, p1}, Landroidx/core/app/w$e;->x(I)Landroidx/core/app/w$e;

    :cond_1
    return-void
.end method

.method private u(Landroid/content/Context;Lg9/l;Landroidx/core/app/w$e;)Ljava/lang/Boolean;
    .locals 7

    iget-object p2, p2, Lg9/l;->k:Lg9/g;

    iget-object v0, p2, Lg9/g;->y:Ljava/lang/String;

    iget-object v1, p2, Lg9/g;->w:Ljava/lang/String;

    iget-object v2, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v2, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    iget-object v2, p0, Lx8/d;->a:Lk9/b;

    iget-object v4, p2, Lg9/g;->U:Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-virtual {v2, p1, v0, v4}, Lk9/b;->h(Landroid/content/Context;Ljava/lang/String;Z)Landroid/graphics/Bitmap;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    iget-object v4, p2, Lg9/g;->B:Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v4, :cond_4

    if-eqz v2, :cond_1

    goto :goto_3

    :cond_1
    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, Lx8/d;->a:Lk9/b;

    iget-object v4, p2, Lg9/g;->T:Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_3

    iget-object v4, p2, Lg9/g;->U:Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_1

    :cond_2
    const/4 v5, 0x0

    :cond_3
    :goto_1
    invoke-virtual {v0, p1, v1, v5}, Lk9/b;->h(Landroid/content/Context;Ljava/lang/String;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    goto :goto_4

    :cond_4
    iget-object v4, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v4, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    const/4 v5, 0x0

    :goto_2
    if-eqz v5, :cond_6

    :goto_3
    move-object p1, v2

    goto :goto_4

    :cond_6
    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, Lx8/d;->a:Lk9/b;

    iget-object v4, p2, Lg9/g;->T:Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-virtual {v0, p1, v1, v4}, Lk9/b;->h(Landroid/content/Context;Ljava/lang/String;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    goto :goto_4

    :cond_7
    move-object p1, v3

    :goto_4
    if-eqz p1, :cond_8

    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->u(Landroid/graphics/Bitmap;)Landroidx/core/app/w$e;

    :cond_8
    if-nez v2, :cond_9

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_9
    new-instance v0, Landroidx/core/app/w$b;

    invoke-direct {v0}, Landroidx/core/app/w$b;-><init>()V

    invoke-virtual {v0, v2}, Landroidx/core/app/w$b;->i(Landroid/graphics/Bitmap;)Landroidx/core/app/w$b;

    iget-object v1, p2, Lg9/g;->B:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_a

    goto :goto_5

    :cond_a
    move-object v3, p1

    :goto_5
    invoke-virtual {v0, v3}, Landroidx/core/app/w$b;->h(Landroid/graphics/Bitmap;)Landroidx/core/app/w$b;

    iget-object p1, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p2, Lg9/g;->m:Ljava/lang/String;

    invoke-virtual {p1, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_b

    iget-object p1, p2, Lg9/g;->m:Ljava/lang/String;

    invoke-static {p1}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/core/app/w$b;->j(Ljava/lang/CharSequence;)Landroidx/core/app/w$b;

    :cond_b
    iget-object p1, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p2, Lg9/g;->n:Ljava/lang/String;

    invoke-virtual {p1, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_c

    iget-object p1, p2, Lg9/g;->n:Ljava/lang/String;

    invoke-static {p1}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/core/app/w$b;->k(Ljava/lang/CharSequence;)Landroidx/core/app/w$b;

    :cond_c
    invoke-virtual {p3, v0}, Landroidx/core/app/w$e;->H(Landroidx/core/app/w$i;)Landroidx/core/app/w$e;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1
.end method

.method private v(Landroid/content/Context;Lg9/g;Landroidx/core/app/w$e;)Ljava/lang/Boolean;
    .locals 2

    new-instance p1, Landroidx/core/app/w$c;

    invoke-direct {p1}, Landroidx/core/app/w$c;-><init>()V

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p2, Lg9/g;->n:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_0
    iget-object v0, p2, Lg9/g;->n:Ljava/lang/String;

    invoke-static {v0}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/core/app/w$c;->h(Ljava/lang/CharSequence;)Landroidx/core/app/w$c;

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p2, Lg9/g;->o:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p2, Lg9/g;->o:Ljava/lang/String;

    invoke-static {v0}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/core/app/w$c;->j(Ljava/lang/CharSequence;)Landroidx/core/app/w$c;

    :cond_1
    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p2, Lg9/g;->m:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object p2, p2, Lg9/g;->m:Ljava/lang/String;

    invoke-static {p2}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/core/app/w$c;->i(Ljava/lang/CharSequence;)Landroidx/core/app/w$c;

    :cond_2
    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->H(Landroidx/core/app/w$i;)Landroidx/core/app/w$e;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1
.end method

.method private w(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->n:Ljava/lang/String;

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-static {p1}, Lk9/h;->b(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->m(Ljava/lang/CharSequence;)Landroidx/core/app/w$e;

    return-void
.end method

.method private x(Lg9/l;Landroidx/core/app/w$e;)V
    .locals 0

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->e0:Lme/carda/awesome_notifications/core/enumerators/h;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lme/carda/awesome_notifications/core/enumerators/h;->rawValue:Ljava/lang/String;

    invoke-virtual {p2, p1}, Landroidx/core/app/w$e;->h(Ljava/lang/String;)Landroidx/core/app/w$e;

    :cond_0
    return-void
.end method

.method private y(Landroid/content/Context;Lg9/l;Landroid/app/Notification;)V
    .locals 0

    iget-object p1, p2, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->e0:Lme/carda/awesome_notifications/core/enumerators/h;

    if-eqz p1, :cond_2

    sget-object p2, Lx8/d$b;->b:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    if-eq p1, p2, :cond_1

    const/4 p2, 0x2

    if-eq p1, p2, :cond_0

    goto :goto_1

    :cond_0
    iget p1, p3, Landroid/app/Notification;->flags:I

    or-int/lit8 p1, p1, 0x4

    or-int/lit16 p1, p1, 0x80

    goto :goto_0

    :cond_1
    iget p1, p3, Landroid/app/Notification;->flags:I

    or-int/lit8 p1, p1, 0x4

    :goto_0
    or-int/lit8 p1, p1, 0x20

    iput p1, p3, Landroid/app/Notification;->flags:I

    :cond_2
    :goto_1
    return-void
.end method

.method private z(Landroid/content/Context;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    iget-object p2, p2, Lg9/f;->i:Ljava/lang/String;

    invoke-virtual {v0, p1, p2}, Lf9/e;->d(Landroid/content/Context;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->i(Ljava/lang/String;)Landroidx/core/app/w$e;

    :cond_0
    return-void
.end method


# virtual methods
.method public O(Landroid/support/v4/media/session/MediaSessionCompat;)Lx8/d;
    .locals 0

    sput-object p1, Lx8/d;->f:Landroid/support/v4/media/session/MediaSessionCompat;

    return-object p0
.end method

.method public a(Landroid/content/Context;Landroid/content/Intent;Lme/carda/awesome_notifications/core/enumerators/k;)Lh9/a;
    .locals 8

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    const-string v2, "SELECT_NOTIFICATION"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v2, :cond_2

    const-string v2, "DISMISSED_NOTIFICATION"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v2, 0x1

    :goto_1
    const-string v5, "ACTION_NOTIFICATION"

    invoke-virtual {v0, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v2, :cond_4

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    return-object v1

    :cond_4
    :goto_2
    const-string v2, "notificationActionJson"

    invoke-virtual {p2, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v5, p0, Lx8/d;->b:Lk9/o;

    invoke-virtual {v5, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    const-string v6, "isAuthenticationRequired"

    if-nez v5, :cond_5

    new-instance v5, Lh9/a;

    invoke-direct {v5}, Lh9/a;-><init>()V

    invoke-virtual {v5, v2}, Lh9/a;->d0(Ljava/lang/String;)Lh9/a;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {p2, v6, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, v2, Lh9/a;->j0:Ljava/lang/Boolean;

    return-object v2

    :cond_5
    const-string v2, "notificationJson"

    invoke-virtual {p2, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v5, Lg9/l;

    invoke-direct {v5}, Lg9/l;-><init>()V

    invoke-virtual {v5, v2}, Lg9/l;->W(Ljava/lang/String;)Lg9/l;

    move-result-object v2

    if-nez v2, :cond_6

    return-object v1

    :cond_6
    new-instance v5, Lh9/a;

    iget-object v7, v2, Lg9/l;->k:Lg9/g;

    invoke-direct {v5, v7, p2}, Lh9/a;-><init>(Lg9/g;Landroid/content/Intent;)V

    invoke-virtual {v5, p3}, Lh9/a;->g0(Lme/carda/awesome_notifications/core/enumerators/k;)V

    iget-object v7, v5, Lg9/g;->d0:Ljava/util/Calendar;

    if-nez v7, :cond_7

    invoke-virtual {v5, p3}, Lg9/g;->W(Lme/carda/awesome_notifications/core/enumerators/k;)Z

    :cond_7
    const-string p3, "autoDismissible"

    invoke-virtual {p2, p3, v3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    iput-object p3, v5, Lg9/g;->C:Ljava/lang/Boolean;

    invoke-virtual {p2, v6, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    iput-object p3, v5, Lh9/a;->j0:Ljava/lang/Boolean;

    iget-object p3, v5, Lg9/g;->C:Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    iput-boolean p3, v5, Lh9/a;->i0:Z

    iget-object p3, p0, Lx8/d;->b:Lk9/o;

    const-class v3, Lme/carda/awesome_notifications/core/enumerators/a;

    const-string v4, "actionType"

    invoke-virtual {p2, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p3, v3, v4}, Lk9/o;->b(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p3

    check-cast p3, Lme/carda/awesome_notifications/core/enumerators/a;

    iput-object p3, v5, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    if-eqz v0, :cond_9

    const-string p3, "key"

    invoke-virtual {p2, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    iput-object p3, v5, Lh9/a;->g0:Ljava/lang/String;

    invoke-static {p2}, Landroidx/core/app/q1;->j(Landroid/content/Intent;)Landroid/os/Bundle;

    move-result-object p2

    if-eqz p2, :cond_8

    iget-object p3, v5, Lh9/a;->g0:Ljava/lang/String;

    invoke-virtual {p2, p3}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_3

    :cond_8
    const-string p2, ""

    :goto_3
    iput-object p2, v5, Lh9/a;->h0:Ljava/lang/String;

    iget-object p2, p0, Lx8/d;->b:Lk9/o;

    iget-object p3, v5, Lh9/a;->h0:Ljava/lang/String;

    invoke-virtual {p2, p3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_9

    invoke-virtual {p0, p1, v2, v5, v1}, Lx8/d;->i0(Landroid/content/Context;Lg9/l;Lh9/a;Ly8/c;)V

    :cond_9
    return-object v5
.end method

.method public b(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lh9/a;Ljava/lang/Class;)Landroid/content/Intent;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/Intent;",
            "Ljava/lang/String;",
            "Lh9/a;",
            "Ljava/lang/Class<",
            "*>;)",
            "Landroid/content/Intent;"
        }
    .end annotation

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, p1, p5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    :cond_0
    invoke-virtual {v0, p3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_1

    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    :cond_1
    invoke-virtual {p4}, Lh9/a;->O()Ljava/lang/String;

    move-result-object p2

    const-string p3, "notificationActionJson"

    invoke-virtual {p1, p3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p2, p4, Lh9/a;->j0:Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    const-string p3, "isAuthenticationRequired"

    invoke-virtual {p1, p3, p2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-virtual {v0, p1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    return-object v0
.end method

.method public c(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lg9/l;Lg9/f;Lme/carda/awesome_notifications/core/enumerators/a;Ljava/lang/Class;)Landroid/content/Intent;
    .locals 1

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, p1, p7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    :cond_0
    invoke-virtual {v0, p3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    sget-object p1, Lme/carda/awesome_notifications/core/enumerators/a;->Default:Lme/carda/awesome_notifications/core/enumerators/a;

    if-ne p6, p1, :cond_1

    const/high16 p1, 0x10000000

    invoke-virtual {v0, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_1
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_2

    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    :cond_2
    invoke-virtual {p4}, Lg9/l;->O()Ljava/lang/String;

    move-result-object p2

    const-string p3, "notificationJson"

    invoke-virtual {p1, p3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, p4, p5, p1}, Lx8/d;->j0(Lg9/l;Lg9/f;Landroid/os/Bundle;)V

    invoke-virtual {v0, p1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    return-object v0
.end method

.method public d(Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V
    .locals 18
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move-object/from16 v10, p3

    move-object/from16 v11, p5

    iget-object v0, v10, Lg9/l;->m:Ljava/util/List;

    invoke-static {v0}, Lk9/k;->a(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v10, Lg9/l;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_0
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v13, v0

    check-cast v13, Lg9/c;

    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x18

    if-ge v14, v0, :cond_1

    iget-object v0, v13, Lg9/c;->n:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v15, v13, Lg9/c;->k:Ljava/lang/String;

    if-nez v15, :cond_2

    goto :goto_0

    :cond_2
    iget-object v7, v13, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "ACTION_NOTIFICATION_"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v13, Lg9/c;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v6, v13, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v5, Lme/carda/awesome_notifications/core/enumerators/a;->Default:Lme/carda/awesome_notifications/core/enumerators/a;

    if-ne v7, v5, :cond_3

    invoke-virtual/range {p0 .. p1}, Lx8/d;->l(Landroid/content/Context;)Ljava/lang/Class;

    move-result-object v0

    goto :goto_1

    :cond_3
    sget-object v0, Lt8/a;->i:Ljava/lang/Class;

    :goto_1
    move-object/from16 v16, v0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v4, p3

    move-object/from16 v17, v12

    move-object v12, v5

    move-object/from16 v5, p4

    move-object v11, v7

    move-object/from16 v7, v16

    invoke-virtual/range {v0 .. v7}, Lx8/d;->c(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lg9/l;Lg9/f;Lme/carda/awesome_notifications/core/enumerators/a;Ljava/lang/Class;)Landroid/content/Intent;

    move-result-object v0

    iget-object v1, v13, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    if-ne v1, v12, :cond_4

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_4
    iget-object v1, v13, Lg9/c;->p:Ljava/lang/Boolean;

    const-string v2, "autoDismissible"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    iget-object v1, v13, Lg9/c;->o:Ljava/lang/Boolean;

    const-string v2, "isAuthenticationRequired"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    iget-object v1, v13, Lg9/c;->q:Ljava/lang/Boolean;

    const-string v2, "showInCompactView"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    iget-object v1, v13, Lg9/c;->m:Ljava/lang/Boolean;

    const-string v2, "enabled"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    iget-object v1, v13, Lg9/c;->i:Ljava/lang/String;

    const-string v2, "key"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, v13, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_5
    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_2
    const-string v2, "actionType"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/4 v1, 0x0

    iget-object v2, v13, Lg9/c;->m:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_9

    const/high16 v1, 0xa000000

    const/high16 v2, 0x8000000

    const/16 v3, 0x1f

    iget-object v4, v10, Lg9/l;->k:Lg9/g;

    iget-object v4, v4, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v11, v12, :cond_7

    if-lt v14, v3, :cond_6

    goto :goto_3

    :cond_6
    const/high16 v1, 0x8000000

    :goto_3
    invoke-static {v9, v4, v0, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v0

    goto :goto_5

    :cond_7
    if-lt v14, v3, :cond_8

    goto :goto_4

    :cond_8
    const/high16 v1, 0x8000000

    :goto_4
    invoke-static {v9, v4, v0, v1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v0

    :goto_5
    move-object v1, v0

    :cond_9
    iget-object v0, v8, Lx8/d;->b:Lk9/o;

    iget-object v2, v13, Lg9/c;->j:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_a

    iget-object v0, v8, Lx8/d;->a:Lk9/b;

    iget-object v3, v13, Lg9/c;->j:Ljava/lang/String;

    invoke-virtual {v0, v9, v3}, Lk9/b;->j(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    goto :goto_6

    :cond_a
    const/4 v0, 0x0

    :goto_6
    iget-object v3, v13, Lg9/c;->r:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const-string v4, "</font>"

    if-eqz v3, :cond_b

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "<font color=\"16711680\">"

    :goto_7
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_8

    :cond_b
    iget-object v3, v13, Lg9/c;->l:Ljava/lang/Integer;

    if-eqz v3, :cond_c

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "<font color=\""

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v13, Lg9/c;->l:Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\">"

    goto :goto_7

    :cond_c
    move-object v3, v15

    :goto_8
    invoke-static {v3, v2}, Landroidx/core/text/e;->a(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object v3

    iget-object v4, v13, Lg9/c;->o:Ljava/lang/Boolean;

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_d

    const/4 v2, 0x1

    :cond_d
    iget-object v4, v13, Lg9/c;->n:Ljava/lang/Boolean;

    if-eqz v4, :cond_e

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_e

    new-instance v4, Landroidx/core/app/q1$d;

    iget-object v5, v13, Lg9/c;->i:Ljava/lang/String;

    invoke-direct {v4, v5}, Landroidx/core/app/q1$d;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v15}, Landroidx/core/app/q1$d;->b(Ljava/lang/CharSequence;)Landroidx/core/app/q1$d;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/core/app/q1$d;->a()Landroidx/core/app/q1;

    move-result-object v4

    new-instance v5, Landroidx/core/app/w$a$a;

    invoke-direct {v5, v0, v3, v1}, Landroidx/core/app/w$a$a;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    invoke-virtual {v5, v2}, Landroidx/core/app/w$a$a;->d(Z)Landroidx/core/app/w$a$a;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroidx/core/app/w$a$a;->a(Landroidx/core/app/q1;)Landroidx/core/app/w$a$a;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/core/app/w$a$a;->b()Landroidx/core/app/w$a;

    move-result-object v0

    move-object/from16 v4, p5

    goto :goto_9

    :cond_e
    move-object/from16 v4, p5

    new-instance v5, Landroidx/core/app/w$a$a;

    invoke-direct {v5, v0, v3, v1}, Landroidx/core/app/w$a$a;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    invoke-virtual {v5, v2}, Landroidx/core/app/w$a$a;->d(Z)Landroidx/core/app/w$a$a;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/core/app/w$a$a;->b()Landroidx/core/app/w$a;

    move-result-object v0

    :goto_9
    invoke-virtual {v4, v0}, Landroidx/core/app/w$e;->b(Landroidx/core/app/w$a;)Landroidx/core/app/w$e;

    move-object v11, v4

    move-object/from16 v12, v17

    goto/16 :goto_0

    :cond_f
    return-void
.end method

.method public e(Landroid/content/Context;Landroid/content/Intent;Lg9/l;)Landroid/app/Notification;
    .locals 4

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    iget-object v1, p3, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Lf9/e;->g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;

    move-result-object v0

    const-string v1, "Channel \'"

    if-eqz v0, :cond_2

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v2

    iget-object v3, p3, Lg9/l;->k:Lg9/g;

    iget-object v3, v3, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v2, p1, v3}, Lf9/e;->i(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-direct {p0, p1, p2, v0, p3}, Lx8/d;->o(Landroid/content/Context;Landroid/content/Intent;Lg9/f;Lg9/l;)Landroidx/core/app/w$e;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/core/app/w$e;->c()Landroid/app/Notification;

    move-result-object v1

    iget-object v2, v1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    if-nez v2, :cond_0

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, v1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    :cond_0
    iget-object v2, v1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    invoke-direct {p0, p3, v0, v2}, Lx8/d;->j0(Lg9/l;Lg9/f;Landroid/os/Bundle;)V

    invoke-direct {p0, p1, p3}, Lx8/d;->e0(Landroid/content/Context;Lg9/l;)V

    invoke-direct {p0, p1, v0}, Lx8/d;->B(Landroid/content/Context;Lg9/f;)V

    invoke-direct {p0, p1, p3, v1}, Lx8/d;->y(Landroid/content/Context;Lg9/l;Landroid/app/Notification;)V

    invoke-direct {p0, p1, p3, v0, p2}, Lx8/d;->t(Landroid/content/Context;Lg9/l;Lg9/f;Landroidx/core/app/w$e;)V

    return-object v1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    sget-object p2, Lx8/d;->d:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p3, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' is disabled"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "insufficientPermissions.channel.disabled."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p3, Lg9/l;->k:Lg9/g;

    iget-object p3, p3, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const-string v1, "INSUFFICIENT_PERMISSIONS"

    invoke-virtual {p1, p2, v1, v0, p3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    sget-object p2, Lx8/d;->d:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p3, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' does not exist"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "arguments.invalid.channel.notFound."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p3, Lg9/l;->k:Lg9/g;

    iget-object p3, p3, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const-string v1, "INVALID_ARGUMENTS"

    invoke-virtual {p1, p2, v1, v0, p3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public f(Landroid/content/Context;)V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    const-string v1, "notification"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v2

    invoke-virtual {v2, p1}, Lf9/o;->n(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, Lx8/d;->c:Lf9/o;

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/l;->CriticalAlert:Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-virtual {v2, p1, v3}, Lf9/o;->q(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/l;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x2

    invoke-static {v1, p1}, Lx8/b;->a(Landroid/app/NotificationManager;I)V

    const/16 p1, 0x1c

    if-lt v0, p1, :cond_0

    new-instance p1, Landroid/app/NotificationManager$Policy;

    const/16 v0, 0x20

    const/4 v2, 0x0

    invoke-direct {p1, v0, v2, v2}, Landroid/app/NotificationManager$Policy;-><init>(III)V

    invoke-static {v1, p1}, Lx8/c;->a(Landroid/app/NotificationManager;Landroid/app/NotificationManager$Policy;)V

    :cond_0
    return-void
.end method

.method public g(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v1, v0, Landroid/content/pm/ApplicationInfo;->labelRes:I

    if-nez v1, :cond_0

    iget-object p1, v0, Landroid/content/pm/ApplicationInfo;->nonLocalizedLabel:Ljava/lang/CharSequence;

    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public h0(Landroid/content/Context;)Lx8/d;
    .locals 2

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v1, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "android.intent.category.LAUNCHER"

    invoke-virtual {v1, v0}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v1, v0}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/pm/ResolveInfo;

    iget-object p1, p1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object p1, p1, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    sput-object p1, Lx8/d;->e:Ljava/lang/String;

    :cond_0
    return-object p0
.end method

.method public i(Lg9/g;Lg9/f;)Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p1, Lg9/g;->s:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p1, p1, Lg9/g;->s:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object p1, p2, Lg9/f;->x:Ljava/lang/String;

    :goto_0
    return-object p1
.end method

.method public i0(Landroid/content/Context;Lg9/l;Lh9/a;Ly8/c;)V
    .locals 2

    iget-object v0, p0, Lx8/d;->b:Lk9/o;

    iget-object v1, p3, Lh9/a;->h0:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    if-lt v0, v1, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p3, Lh9/a;->i0:Z

    sget-object v0, Lx8/d$b;->a:[I

    iget-object v1, p2, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    iget-object p3, p3, Lh9/a;->h0:Ljava/lang/String;

    iput-object p3, p2, Lg9/l;->j:Ljava/lang/String;

    iget-object p3, p2, Lg9/l;->k:Lg9/g;

    iget-object p3, p3, Lg9/g;->c0:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-static {p1, p0, p3, p2, p4}, Lj9/f;->l(Landroid/content/Context;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/k;Lg9/l;Ly8/c;)V

    :cond_0
    :goto_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public k0(Landroid/content/Context;)V
    .locals 3

    invoke-virtual {p0, p1}, Lx8/d;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "power"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/PowerManager;

    invoke-virtual {p1}, Landroid/os/PowerManager;->isInteractive()Z

    move-result v1

    if-nez v1, :cond_0

    const v1, 0x1000000a

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ":"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v0, Lx8/d;->d:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ":WakeupLock"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v1, v0}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object p1

    const-wide/16 v0, 0xbb8

    invoke-virtual {p1, v0, v1}, Landroid/os/PowerManager$WakeLock;->acquire(J)V

    :cond_0
    return-void
.end method

.method public l(Landroid/content/Context;)Ljava/lang/Class;
    .locals 1

    sget-object v0, Lx8/d;->e:Ljava/lang/String;

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Lx8/d;->h0(Landroid/content/Context;)Lx8/d;

    :cond_0
    sget-object v0, Lx8/d;->e:Ljava/lang/String;

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".MainActivity"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sput-object p1, Lx8/d;->e:Ljava/lang/String;

    :cond_1
    sget-object p1, Lx8/d;->e:Ljava/lang/String;

    invoke-direct {p0, p1}, Lx8/d;->g0(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    if-eqz p1, :cond_2

    return-object p1

    :cond_2
    const-string p1, "MainActivity"

    invoke-direct {p0, p1}, Lx8/d;->g0(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    return-object p1
.end method

.method public r(Lh9/a;)Z
    .locals 2

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v0

    iget-object v1, p1, Lh9/a;->h0:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-boolean v0, p1, Lh9/a;->i0:Z

    if-eqz v0, :cond_1

    iget-object p1, p1, Lg9/g;->C:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method
