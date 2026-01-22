.class public Lj9/f;
.super Lj9/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj9/g<",
        "Lh9/b;",
        ">;"
    }
.end annotation


# static fields
.field public static n:Ljava/lang/String; = "NotificationSender"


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

.field private final c:Lx8/d;

.field private final d:Lme/carda/awesome_notifications/core/enumerators/o;

.field private final e:Lme/carda/awesome_notifications/core/enumerators/k;

.field private final f:Landroid/content/Intent;

.field private g:Lg9/l;

.field private final h:Ly8/c;

.field private i:Ljava/lang/Boolean;

.field private j:Ljava/lang/Boolean;

.field private k:J

.field private l:J

.field private final m:Lk9/o;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lk9/o;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;Lg9/l;Landroid/content/Intent;Ly8/c;)V
    .locals 2

    invoke-direct {p0}, Lj9/g;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, p0, Lj9/f;->i:Ljava/lang/Boolean;

    iput-object v0, p0, Lj9/f;->j:Ljava/lang/Boolean;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lj9/f;->k:J

    iput-wide v0, p0, Lj9/f;->l:J

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lj9/f;->b:Ljava/lang/ref/WeakReference;

    iput-object p3, p0, Lj9/f;->c:Lx8/d;

    iput-object p5, p0, Lj9/f;->d:Lme/carda/awesome_notifications/core/enumerators/o;

    iput-object p4, p0, Lj9/f;->e:Lme/carda/awesome_notifications/core/enumerators/k;

    iput-object p6, p0, Lj9/f;->g:Lg9/l;

    iput-object p7, p0, Lj9/f;->f:Landroid/content/Intent;

    iput-object p8, p0, Lj9/f;->h:Ly8/c;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide p3

    iput-wide p3, p0, Lj9/f;->k:J

    iput-object p2, p0, Lj9/f;->m:Lk9/o;

    return-void
.end method

.method private i(Lg9/l;)Lg9/l;
    .locals 2

    iget-object p1, p0, Lj9/f;->g:Lg9/l;

    invoke-virtual {p1}, Lg9/l;->R()Lg9/l;

    move-result-object p1

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    invoke-static {}, Lk9/i;->c()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, v0, Lg9/g;->k:Ljava/lang/Integer;

    iget-object v0, p1, Lg9/l;->k:Lg9/g;

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->Default:Lme/carda/awesome_notifications/core/enumerators/j;

    iput-object v1, v0, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    const/4 v1, 0x0

    iput-object v1, v0, Lg9/g;->w:Ljava/lang/String;

    iput-object v1, v0, Lg9/g;->y:Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lg9/l;->i:Z

    return-object p1
.end method

.method public static l(Landroid/content/Context;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/k;Lg9/l;Ly8/c;)V
    .locals 8

    iget-object v0, p3, Lg9/l;->k:Lg9/g;

    iget-object v3, v0, Lg9/g;->Z:Lme/carda/awesome_notifications/core/enumerators/o;

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v4, p2

    move-object v5, p3

    move-object v7, p4

    invoke-static/range {v1 .. v7}, Lj9/f;->m(Landroid/content/Context;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/o;Lme/carda/awesome_notifications/core/enumerators/k;Lg9/l;Landroid/content/Intent;Ly8/c;)V

    return-void
.end method

.method public static m(Landroid/content/Context;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/o;Lme/carda/awesome_notifications/core/enumerators/k;Lg9/l;Landroid/content/Intent;Ly8/c;)V
    .locals 11

    move-object v9, p4

    if-eqz v9, :cond_0

    new-instance v10, Lj9/f;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    move-object v0, v10

    move-object v1, p0

    move-object v3, p1

    move-object v4, p3

    move-object v5, p2

    move-object v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    invoke-direct/range {v0 .. v8}, Lj9/f;-><init>(Landroid/content/Context;Lk9/o;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;Lg9/l;Landroid/content/Intent;Ly8/c;)V

    invoke-virtual {v10, p4}, Lj9/g;->c(Lg9/l;)V

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    sget-object v1, Lj9/f;->n:Ljava/lang/String;

    const-string v2, "INVALID_ARGUMENTS"

    const-string v3, "Notification cannot be empty or null"

    const-string v4, "arguments.invalid.sender.notificationModel"

    invoke-virtual {v0, v1, v2, v3, v4}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object v0

    throw v0
.end method


# virtual methods
.method protected bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lj9/f;->j()Lh9/b;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lh9/b;

    invoke-virtual {p0, p1}, Lj9/f;->k(Lh9/b;)Lh9/b;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic h(Ljava/lang/Object;Lb9/a;)V
    .locals 0

    check-cast p1, Lh9/b;

    invoke-virtual {p0, p1, p2}, Lj9/f;->o(Lh9/b;Lb9/a;)V

    return-void
.end method

.method protected j()Lh9/b;
    .locals 3

    iget-object v0, p0, Lj9/f;->g:Lg9/l;

    if-eqz v0, :cond_2

    iget-object v0, v0, Lg9/l;->k:Lg9/g;

    iget-object v1, p0, Lj9/f;->e:Lme/carda/awesome_notifications/core/enumerators/k;

    iget-object v2, p0, Lj9/f;->d:Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-virtual {v0, v1, v2}, Lg9/g;->V(Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lj9/f;->i:Ljava/lang/Boolean;

    iget-object v0, p0, Lj9/f;->m:Lk9/o;

    iget-object v1, p0, Lj9/f;->g:Lg9/l;

    iget-object v1, v1, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->m:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj9/f;->m:Lk9/o;

    iget-object v1, p0, Lj9/f;->g:Lg9/l;

    iget-object v1, v1, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->n:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    iget-object v0, p0, Lj9/f;->g:Lg9/l;

    iget-object v0, v0, Lg9/l;->k:Lg9/g;

    iget-object v1, p0, Lj9/f;->e:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {v0, v1}, Lg9/g;->W(Lme/carda/awesome_notifications/core/enumerators/k;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lj9/f;->j:Ljava/lang/Boolean;

    iget-object v0, p0, Lj9/f;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Lj9/f;->g:Lg9/l;

    iget-object v2, p0, Lj9/f;->f:Landroid/content/Intent;

    invoke-virtual {p0, v0, v1, v2}, Lj9/f;->n(Landroid/content/Context;Lg9/l;Landroid/content/Intent;)Lg9/l;

    move-result-object v0

    iput-object v0, p0, Lj9/f;->g:Lg9/l;

    :cond_1
    iget-object v0, p0, Lj9/f;->g:Lg9/l;

    if-eqz v0, :cond_2

    new-instance v0, Lh9/b;

    iget-object v1, p0, Lj9/f;->g:Lg9/l;

    iget-object v1, v1, Lg9/l;->k:Lg9/g;

    iget-object v2, p0, Lj9/f;->f:Landroid/content/Intent;

    invoke-direct {v0, v1, v2}, Lh9/b;-><init>(Lg9/g;Landroid/content/Intent;)V

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method protected k(Lh9/b;)Lh9/b;
    .locals 7

    if-eqz p1, :cond_1

    iget-object v0, p0, Lj9/f;->i:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj9/f;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v1, p1, Lg9/g;->k:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lf9/r;->c(Landroid/content/Context;Ljava/lang/Integer;)V

    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object v0

    iget-object v1, p0, Lj9/f;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lw8/a;->g(Landroid/content/Context;Lh9/b;)V

    :cond_0
    iget-object v0, p0, Lj9/f;->j:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lw8/a;->c()Lw8/a;

    move-result-object v0

    iget-object v1, p0, Lj9/f;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lw8/a;->i(Landroid/content/Context;Lh9/b;)V

    :cond_1
    iget-wide v0, p0, Lj9/f;->l:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_2

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Lj9/f;->l:J

    :cond_2
    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-wide v0, p0, Lj9/f;->l:J

    iget-wide v2, p0, Lj9/f;->k:J

    sub-long/2addr v0, v2

    const-wide/32 v2, 0xf4240

    div-long/2addr v0, v2

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v3, p0, Lj9/f;->i:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_3

    const-string v3, "created"

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    iget-object v3, p0, Lj9/f;->j:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_4

    const-string v3, "displayed"

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    sget-object v3, Lj9/f;->n:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Notification "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lj9/f;->m:Lk9/o;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const-string v6, " and "

    invoke-virtual {v5, v2, v6}, Lk9/o;->f(Ljava/util/Iterator;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " in "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    return-object p1
.end method

.method public n(Landroid/content/Context;Lg9/l;Landroid/content/Intent;)Lg9/l;
    .locals 3

    invoke-static {}, Lt8/a;->D()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v0

    sget-object v1, Lj9/f$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v2, 0x2

    if-eq v0, v2, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p2, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->D:Ljava/lang/Boolean;

    goto :goto_0

    :cond_1
    iget-object v0, p2, Lg9/l;->k:Lg9/g;

    iget-object v0, v0, Lg9/g;->E:Ljava/lang/Boolean;

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_1
    if-eqz v1, :cond_3

    iget-object v0, p0, Lj9/f;->c:Lx8/d;

    invoke-virtual {v0, p1, p3, p2}, Lx8/d;->e(Landroid/content/Context;Landroid/content/Intent;Lg9/l;)Landroid/app/Notification;

    move-result-object v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x18

    if-lt v1, v2, :cond_2

    iget-object v1, p2, Lg9/l;->k:Lg9/g;

    iget-object v1, v1, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/j;->Default:Lme/carda/awesome_notifications/core/enumerators/j;

    if-ne v1, v2, :cond_2

    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v1

    iget-object v2, p2, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->s:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->n(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-direct {p0, p2}, Lj9/f;->i(Lg9/l;)Lg9/l;

    move-result-object v1

    iget-object v2, p0, Lj9/f;->c:Lx8/d;

    invoke-virtual {v2, p1, p3, v1}, Lx8/d;->e(Landroid/content/Context;Landroid/content/Intent;Lg9/l;)Landroid/app/Notification;

    move-result-object p3

    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v2

    invoke-virtual {v2, p1, v1, p3}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->B(Landroid/content/Context;Lg9/l;Landroid/app/Notification;)V

    :cond_2
    invoke-static {p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object p3

    invoke-virtual {p3, p1, p2, v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->B(Landroid/content/Context;Lg9/l;Landroid/app/Notification;)V

    :cond_3
    return-object p2
.end method

.method protected o(Lh9/b;Lb9/a;)V
    .locals 1

    iget-object v0, p0, Lj9/f;->h:Ly8/c;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-interface {v0, p1, p2}, Ly8/c;->a(ZLb9/a;)V

    :cond_1
    return-void
.end method
