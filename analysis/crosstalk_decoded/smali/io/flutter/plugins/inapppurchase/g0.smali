.class Lio/flutter/plugins/inapppurchase/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;
.implements Lio/flutter/plugins/inapppurchase/e$b;


# instance fields
.field private e:Lcom/android/billingclient/api/d;

.field private final f:Lio/flutter/plugins/inapppurchase/a;

.field private g:Landroid/app/Activity;

.field private final h:Landroid/content/Context;

.field final i:Lio/flutter/plugins/inapppurchase/e$d;

.field private final j:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/android/billingclient/api/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroid/app/Activity;Landroid/content/Context;Lio/flutter/plugins/inapppurchase/e$d;Lio/flutter/plugins/inapppurchase/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->j:Ljava/util/HashMap;

    iput-object p4, p0, Lio/flutter/plugins/inapppurchase/g0;->f:Lio/flutter/plugins/inapppurchase/a;

    iput-object p2, p0, Lio/flutter/plugins/inapppurchase/g0;->h:Landroid/content/Context;

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/g0;->g:Landroid/app/Activity;

    iput-object p3, p0, Lio/flutter/plugins/inapppurchase/g0;->i:Lio/flutter/plugins/inapppurchase/e$d;

    return-void
.end method

.method private static synthetic A(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/lang/String;)V
    .locals 0

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic B(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/b;)V
    .locals 0

    invoke-static {p1, p2}, Lio/flutter/plugins/inapppurchase/i0;->a(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/b;)Lio/flutter/plugins/inapppurchase/e$g;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic C(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)V
    .locals 0

    invoke-static {p1, p2}, Lio/flutter/plugins/inapppurchase/i0;->b(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)Lio/flutter/plugins/inapppurchase/e$i;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic D(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V
    .locals 0

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private synthetic E(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V
    .locals 1

    invoke-virtual {p0, p3}, Lio/flutter/plugins/inapppurchase/g0;->L(Ljava/util/List;)V

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$o$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$o$a;-><init>()V

    invoke-static {p2}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p2

    invoke-virtual {v0, p2}, Lio/flutter/plugins/inapppurchase/e$o$a;->b(Lio/flutter/plugins/inapppurchase/e$k;)Lio/flutter/plugins/inapppurchase/e$o$a;

    move-result-object p2

    invoke-static {p3}, Lio/flutter/plugins/inapppurchase/i0;->h(Ljava/util/List;)Ljava/util/List;

    move-result-object p3

    invoke-virtual {p2, p3}, Lio/flutter/plugins/inapppurchase/e$o$a;->c(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$o$a;

    move-result-object p2

    invoke-virtual {p2}, Lio/flutter/plugins/inapppurchase/e$o$a;->a()Lio/flutter/plugins/inapppurchase/e$o;

    move-result-object p2

    invoke-interface {p1, p2}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic F(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V
    .locals 1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$s$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$s$a;-><init>()V

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p1

    invoke-virtual {v0, p1}, Lio/flutter/plugins/inapppurchase/e$s$a;->b(Lio/flutter/plugins/inapppurchase/e$k;)Lio/flutter/plugins/inapppurchase/e$s$a;

    move-result-object p1

    invoke-static {p2}, Lio/flutter/plugins/inapppurchase/i0;->k(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/flutter/plugins/inapppurchase/e$s$a;->c(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$s$a;

    move-result-object p1

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$s$a;->a()Lio/flutter/plugins/inapppurchase/e$s;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic G(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V
    .locals 1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$u$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$u$a;-><init>()V

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p1

    invoke-virtual {v0, p1}, Lio/flutter/plugins/inapppurchase/e$u$a;->b(Lio/flutter/plugins/inapppurchase/e$k;)Lio/flutter/plugins/inapppurchase/e$u$a;

    move-result-object p1

    invoke-static {p2}, Lio/flutter/plugins/inapppurchase/i0;->l(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/flutter/plugins/inapppurchase/e$u$a;->c(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$u$a;

    move-result-object p1

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$u$a;->a()Lio/flutter/plugins/inapppurchase/e$u;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic H(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V
    .locals 0

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private K(Lcom/android/billingclient/api/g$c$a;I)V
    .locals 0

    invoke-virtual {p1, p2}, Lcom/android/billingclient/api/g$c$a;->e(I)Lcom/android/billingclient/api/g$c$a;

    return-void
.end method

.method public static synthetic o(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lio/flutter/plugins/inapppurchase/g0;->F(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic p(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V
    .locals 0

    invoke-static {p0, p1}, Lio/flutter/plugins/inapppurchase/g0;->D(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V

    return-void
.end method

.method public static synthetic q(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lio/flutter/plugins/inapppurchase/g0;->G(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic r(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lio/flutter/plugins/inapppurchase/g0;->C(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)V

    return-void
.end method

.method public static synthetic s(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/b;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lio/flutter/plugins/inapppurchase/g0;->B(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/b;)V

    return-void
.end method

.method public static synthetic t(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V
    .locals 0

    invoke-static {p0, p1}, Lio/flutter/plugins/inapppurchase/g0;->H(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V

    return-void
.end method

.method public static synthetic u(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V
    .locals 0

    invoke-static {p0, p1}, Lio/flutter/plugins/inapppurchase/g0;->z(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V

    return-void
.end method

.method public static synthetic v(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lio/flutter/plugins/inapppurchase/g0;->A(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic w(Lio/flutter/plugins/inapppurchase/g0;Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lio/flutter/plugins/inapppurchase/g0;->E(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;Ljava/util/List;)V

    return-void
.end method

.method private x()V
    .locals 1

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/android/billingclient/api/d;->d()V

    const/4 v0, 0x0

    iput-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    :cond_0
    return-void
.end method

.method private y()Lio/flutter/plugins/inapppurchase/e$a;
    .locals 4

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    const-string v1, "UNAVAILABLE"

    const-string v2, "BillingClient is unset. Try reconnecting."

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method private static synthetic z(Lio/flutter/plugins/inapppurchase/e$a0;Lcom/android/billingclient/api/h;)V
    .locals 0

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method I()V
    .locals 0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->x()V

    return-void
.end method

.method J(Landroid/app/Activity;)V
    .locals 0

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/g0;->g:Landroid/app/Activity;

    return-void
.end method

.method protected L(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/i;",
            ">;)V"
        }
    .end annotation

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/android/billingclient/api/i;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/g0;->j:Ljava/util/HashMap;

    invoke-virtual {v0}, Lcom/android/billingclient/api/i;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-void
.end method

.method public a(Lio/flutter/plugins/inapppurchase/e$p;Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/flutter/plugins/inapppurchase/e$p;",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$s;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    invoke-interface {p2, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lc2/p;->a()Lc2/p$a;

    move-result-object v1

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->w(Lio/flutter/plugins/inapppurchase/e$p;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lc2/p$a;->b(Ljava/lang/String;)Lc2/p$a;

    move-result-object p1

    invoke-virtual {p1}, Lc2/p$a;->a()Lc2/p;

    move-result-object p1

    new-instance v1, Lio/flutter/plugins/inapppurchase/f0;

    invoke-direct {v1, p2}, Lio/flutter/plugins/inapppurchase/f0;-><init>(Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-virtual {v0, p1, v1}, Lcom/android/billingclient/api/d;->l(Lc2/p;Lc2/m;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "error"

    invoke-direct {v0, v2, v1, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p2, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public b(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/d;->g(Ljava/lang/String;)Lcom/android/billingclient/api/h;

    move-result-object p1

    invoke-virtual {p1}, Lcom/android/billingclient/api/h;->b()I

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    throw p1
.end method

.method public c(Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$g;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object v0

    invoke-interface {p1, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    :try_start_0
    new-instance v1, Lio/flutter/plugins/inapppurchase/a0;

    invoke-direct {v1, p1}, Lio/flutter/plugins/inapppurchase/a0;-><init>(Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/d;->c(Lc2/f;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    new-instance v1, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "error"

    invoke-direct {v1, v3, v2, v0}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public d()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/android/billingclient/api/d;->h()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object v0

    throw v0
.end method

.method public e(Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$i;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object v0

    invoke-interface {p1, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lc2/k;->a()Lc2/k$a;

    move-result-object v1

    invoke-virtual {v1}, Lc2/k$a;->a()Lc2/k;

    move-result-object v1

    new-instance v2, Lio/flutter/plugins/inapppurchase/e0;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/e0;-><init>(Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-virtual {v0, v1, v2}, Lcom/android/billingclient/api/d;->e(Lc2/k;Lc2/h;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    new-instance v1, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "error"

    invoke-direct {v1, v3, v2, v0}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public f(Ljava/lang/String;Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$k;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    invoke-interface {p2, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    :try_start_0
    new-instance v0, Lio/flutter/plugins/inapppurchase/c0;

    invoke-direct {v0, p2}, Lio/flutter/plugins/inapppurchase/c0;-><init>(Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-static {}, Lc2/i;->b()Lc2/i$a;

    move-result-object v1

    invoke-virtual {v1, p1}, Lc2/i$a;->b(Ljava/lang/String;)Lc2/i$a;

    move-result-object p1

    invoke-virtual {p1}, Lc2/i$a;->a()Lc2/i;

    move-result-object p1

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    invoke-virtual {v1, p1, v0}, Lcom/android/billingclient/api/d;->b(Lc2/i;Lc2/j;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "error"

    invoke-direct {v0, v2, v1, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p2, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public g(Ljava/util/List;Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$v;",
            ">;",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$o;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    invoke-interface {p2, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/android/billingclient/api/j;->a()Lcom/android/billingclient/api/j$a;

    move-result-object v0

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->v(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/j$a;->b(Ljava/util/List;)Lcom/android/billingclient/api/j$a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/android/billingclient/api/j$a;->a()Lcom/android/billingclient/api/j;

    move-result-object p1

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    new-instance v1, Lio/flutter/plugins/inapppurchase/y;

    invoke-direct {v1, p0, p2}, Lio/flutter/plugins/inapppurchase/y;-><init>(Lio/flutter/plugins/inapppurchase/g0;Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-virtual {v0, p1, v1}, Lcom/android/billingclient/api/d;->k(Lcom/android/billingclient/api/j;Lc2/l;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "error"

    invoke-direct {v0, v2, v1, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p2, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public h(Lio/flutter/plugins/inapppurchase/e$j;)Lio/flutter/plugins/inapppurchase/e$k;
    .locals 10

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-eqz v0, :cond_12

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->j:Ljava/util/HashMap;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/android/billingclient/api/i;

    const-string v1, " are not available. It might because products were not fetched prior to the call. Please fetch the products first. An example of how to fetch the products could be found here: "

    const-string v2, "https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale"

    const-string v3, "Details for product "

    const/4 v4, 0x0

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Lcom/android/billingclient/api/i;->f()Ljava/util/List;

    move-result-object v5

    if-eqz v5, :cond_3

    const/4 v6, 0x0

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/android/billingclient/api/i$d;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->d()Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_0

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->d()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7}, Lcom/android/billingclient/api/i$d;->d()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v6, 0x1

    :cond_1
    if-eqz v6, :cond_2

    goto :goto_0

    :cond_2
    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Offer token "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->d()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " for product "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->f()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " is not valid. Make sure to only pass offer tokens that belong to the product. To obtain offer tokens for a product, fetch the products. An example of how to fetch the products could be found here: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "INVALID_OFFER_TOKEN"

    invoke-direct {v0, v1, p1, v4}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    throw v0

    :cond_3
    :goto_0
    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->g()Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    const-wide/16 v7, 0x0

    cmp-long v9, v5, v7

    if-eqz v9, :cond_5

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->i()Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    cmp-long v9, v5, v7

    if-nez v9, :cond_4

    goto :goto_1

    :cond_4
    new-instance p1, Lio/flutter/plugins/inapppurchase/e$a;

    const-string v0, "IN_APP_PURCHASE_CONFLICT_PRORATION_MODE_REPLACEMENT_MODE"

    const-string v1, "launchBillingFlow failed because you provided both prorationMode and replacementMode. You can only provide one of them."

    invoke-direct {p1, v0, v1, v4}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    throw p1

    :cond_5
    :goto_1
    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->e()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_7

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->g()Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    cmp-long v9, v5, v7

    if-nez v9, :cond_6

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->i()Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    cmp-long v9, v5, v7

    if-nez v9, :cond_6

    goto :goto_2

    :cond_6
    new-instance p1, Lio/flutter/plugins/inapppurchase/e$a;

    const-string v0, "IN_APP_PURCHASE_REQUIRE_OLD_PRODUCT"

    const-string v1, "launchBillingFlow failed because oldProduct is null. You must provide a valid oldProduct in order to use a proration mode."

    invoke-direct {p1, v0, v1, v4}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    throw p1

    :cond_7
    :goto_2
    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->e()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_9

    iget-object v5, p0, Lio/flutter/plugins/inapppurchase/g0;->j:Ljava/util/HashMap;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->e()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    goto :goto_3

    :cond_8
    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->e()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "IN_APP_PURCHASE_INVALID_OLD_PRODUCT"

    invoke-direct {v0, v1, p1, v4}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    throw v0

    :cond_9
    :goto_3
    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/g0;->g:Landroid/app/Activity;

    if-eqz v1, :cond_10

    invoke-static {}, Lcom/android/billingclient/api/g$b;->a()Lcom/android/billingclient/api/g$b$a;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/g$b$a;->c(Lcom/android/billingclient/api/i;)Lcom/android/billingclient/api/g$b$a;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->d()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/g$b$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/g$b$a;

    :cond_a
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Lcom/android/billingclient/api/g$b$a;->a()Lcom/android/billingclient/api/g$b;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-static {}, Lcom/android/billingclient/api/g;->a()Lcom/android/billingclient/api/g$a;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/g$a;->d(Ljava/util/List;)Lcom/android/billingclient/api/g$a;

    move-result-object v0

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->b()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_b

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_b

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/g$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/g$a;

    :cond_b
    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->c()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_c

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_c

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/g$a;->c(Ljava/lang/String;)Lcom/android/billingclient/api/g$a;

    :cond_c
    invoke-static {}, Lcom/android/billingclient/api/g$c;->a()Lcom/android/billingclient/api/g$c$a;

    move-result-object v1

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->e()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_f

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->e()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_f

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->h()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_f

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->h()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/android/billingclient/api/g$c$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/g$c$a;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->g()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long v4, v2, v7

    if-eqz v4, :cond_d

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->g()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Long;->intValue()I

    move-result v2

    invoke-direct {p0, v1, v2}, Lio/flutter/plugins/inapppurchase/g0;->K(Lcom/android/billingclient/api/g$c$a;I)V

    :cond_d
    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->i()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long v4, v2, v7

    if-eqz v4, :cond_e

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->i()Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Long;->intValue()I

    move-result p1

    invoke-virtual {v1, p1}, Lcom/android/billingclient/api/g$c$a;->g(I)Lcom/android/billingclient/api/g$c$a;

    :cond_e
    invoke-virtual {v1}, Lcom/android/billingclient/api/g$c$a;->a()Lcom/android/billingclient/api/g$c;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/g$a;->e(Lcom/android/billingclient/api/g$c;)Lcom/android/billingclient/api/g$a;

    :cond_f
    iget-object p1, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/g0;->g:Landroid/app/Activity;

    invoke-virtual {v0}, Lcom/android/billingclient/api/g$a;->a()Lcom/android/billingclient/api/g;

    move-result-object v0

    invoke-virtual {p1, v1, v0}, Lcom/android/billingclient/api/d;->i(Landroid/app/Activity;Lcom/android/billingclient/api/g;)Lcom/android/billingclient/api/h;

    move-result-object p1

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p1

    return-object p1

    :cond_10
    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->f()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " are not available. This method must be run with the app in foreground."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "ACTIVITY_UNAVAILABLE"

    invoke-direct {v0, v1, p1, v4}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    throw v0

    :cond_11
    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$j;->f()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "NOT_FOUND"

    invoke-direct {v0, v1, p1, v4}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    throw v0

    :cond_12
    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    throw p1
.end method

.method public i(Ljava/lang/Long;Lio/flutter/plugins/inapppurchase/e$h;Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Lio/flutter/plugins/inapppurchase/e$h;",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$k;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->f:Lio/flutter/plugins/inapppurchase/a;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/g0;->h:Landroid/content/Context;

    iget-object v2, p0, Lio/flutter/plugins/inapppurchase/g0;->i:Lio/flutter/plugins/inapppurchase/e$d;

    invoke-interface {v0, v1, v2, p2}, Lio/flutter/plugins/inapppurchase/a;->a(Landroid/content/Context;Lio/flutter/plugins/inapppurchase/e$d;Lio/flutter/plugins/inapppurchase/e$h;)Lcom/android/billingclient/api/d;

    move-result-object p2

    iput-object p2, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    :cond_0
    :try_start_0
    iget-object p2, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    new-instance v0, Lio/flutter/plugins/inapppurchase/g0$a;

    invoke-direct {v0, p0, p3, p1}, Lio/flutter/plugins/inapppurchase/g0$a;-><init>(Lio/flutter/plugins/inapppurchase/g0;Lio/flutter/plugins/inapppurchase/e$a0;Ljava/lang/Long;)V

    invoke-virtual {p2, v0}, Lcom/android/billingclient/api/d;->o(Lc2/g;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance p2, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "error"

    invoke-direct {p2, v1, v0, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p3, p2}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public j(Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$k;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object v0

    invoke-interface {p1, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    :try_start_0
    new-instance v1, Lio/flutter/plugins/inapppurchase/b0;

    invoke-direct {v1, p1}, Lio/flutter/plugins/inapppurchase/b0;-><init>(Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/d;->f(Lc2/d;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    new-instance v1, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "error"

    invoke-direct {v1, v3, v2, v0}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public k(Ljava/lang/String;Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$k;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    invoke-interface {p2, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lc2/a;->b()Lc2/a$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Lc2/a$a;->b(Ljava/lang/String;)Lc2/a$a;

    move-result-object p1

    invoke-virtual {p1}, Lc2/a$a;->a()Lc2/a;

    move-result-object p1

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    new-instance v1, Lio/flutter/plugins/inapppurchase/d0;

    invoke-direct {v1, p2}, Lio/flutter/plugins/inapppurchase/d0;-><init>(Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-virtual {v0, p1, v1}, Lcom/android/billingclient/api/d;->a(Lc2/a;Lc2/b;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "error"

    invoke-direct {v0, v2, v1, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p2, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public l(Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$k;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object v0

    :goto_0
    invoke-interface {p1, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/g0;->g:Landroid/app/Activity;

    if-nez v1, :cond_1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    const/4 v1, 0x0

    const-string v2, "ACTIVITY_UNAVAILABLE"

    const-string v3, "Not attempting to show dialog"

    invoke-direct {v0, v2, v3, v1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    :try_start_0
    new-instance v2, Lio/flutter/plugins/inapppurchase/z;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/z;-><init>(Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-virtual {v0, v1, v2}, Lcom/android/billingclient/api/d;->n(Landroid/app/Activity;Lc2/e;)Lcom/android/billingclient/api/h;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    new-instance v1, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "error"

    invoke-direct {v1, v3, v2, v0}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method

.method public m()V
    .locals 0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->x()V

    return-void
.end method

.method public n(Lio/flutter/plugins/inapppurchase/e$p;Lio/flutter/plugins/inapppurchase/e$a0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/flutter/plugins/inapppurchase/e$p;",
            "Lio/flutter/plugins/inapppurchase/e$a0<",
            "Lio/flutter/plugins/inapppurchase/e$u;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->y()Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    invoke-interface {p2, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lc2/q;->a()Lc2/q$a;

    move-result-object v0

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->w(Lio/flutter/plugins/inapppurchase/e$p;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc2/q$a;->b(Ljava/lang/String;)Lc2/q$a;

    iget-object p1, p0, Lio/flutter/plugins/inapppurchase/g0;->e:Lcom/android/billingclient/api/d;

    invoke-virtual {v0}, Lc2/q$a;->a()Lc2/q;

    move-result-object v0

    new-instance v1, Lio/flutter/plugins/inapppurchase/x;

    invoke-direct {v1, p2}, Lio/flutter/plugins/inapppurchase/x;-><init>(Lio/flutter/plugins/inapppurchase/e$a0;)V

    invoke-virtual {p1, v0, v1}, Lcom/android/billingclient/api/d;->m(Lc2/q;Lc2/n;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "error"

    invoke-direct {v0, v2, v1, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p2, v0}, Lio/flutter/plugins/inapppurchase/e$a0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0;->g:Landroid/app/Activity;

    if-ne v0, p1, :cond_0

    iget-object p1, p0, Lio/flutter/plugins/inapppurchase/g0;->h:Landroid/content/Context;

    if-eqz p1, :cond_0

    check-cast p1, Landroid/app/Application;

    invoke-virtual {p1, p0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    invoke-direct {p0}, Lio/flutter/plugins/inapppurchase/g0;->x()V

    :cond_0
    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method
