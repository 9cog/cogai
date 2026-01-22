.class public final synthetic Lio/flutter/plugins/inapppurchase/t;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a()Lf7/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lf7/i<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    sget-object v0, Lio/flutter/plugins/inapppurchase/e$c;->d:Lio/flutter/plugins/inapppurchase/e$c;

    return-object v0
.end method

.method public static synthetic b(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    :try_start_0
    invoke-interface {p0}, Lio/flutter/plugins/inapppurchase/e$b;->d()Ljava/lang/Boolean;

    move-result-object p0

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/e;->b(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    move-result-object p1

    :goto_0
    invoke-interface {p2, p1}, Lf7/a$e;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic c(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$h;->values()[Lio/flutter/plugins/inapppurchase/e$h;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    aget-object p1, v2, p1

    new-instance v2, Lio/flutter/plugins/inapppurchase/t$b;

    invoke-direct {v2, v0, p2}, Lio/flutter/plugins/inapppurchase/t$b;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    if-nez v1, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    :goto_0
    invoke-interface {p0, p2, p1, v2}, Lio/flutter/plugins/inapppurchase/e$b;->i(Ljava/lang/Long;Lio/flutter/plugins/inapppurchase/e$h;Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic d(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :try_start_0
    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$b;->b(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/e;->b(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    move-result-object v0

    :goto_0
    invoke-interface {p2, v0}, Lf7/a$e;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic e(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, Lio/flutter/plugins/inapppurchase/t$i;

    invoke-direct {v0, p1, p2}, Lio/flutter/plugins/inapppurchase/t$i;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, v0}, Lio/flutter/plugins/inapppurchase/e$b;->j(Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic f(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, Lio/flutter/plugins/inapppurchase/t$j;

    invoke-direct {v0, p1, p2}, Lio/flutter/plugins/inapppurchase/t$j;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, v0}, Lio/flutter/plugins/inapppurchase/e$b;->l(Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic g(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, Lio/flutter/plugins/inapppurchase/t$a;

    invoke-direct {v0, p1, p2}, Lio/flutter/plugins/inapppurchase/t$a;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, v0}, Lio/flutter/plugins/inapppurchase/e$b;->c(Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic h(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    :try_start_0
    invoke-interface {p0}, Lio/flutter/plugins/inapppurchase/e$b;->m()V

    const/4 p0, 0x0

    const/4 v0, 0x0

    invoke-virtual {p1, p0, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/e;->b(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    move-result-object p1

    :goto_0
    invoke-interface {p2, p1}, Lf7/a$e;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic i(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, Lio/flutter/plugins/inapppurchase/t$c;

    invoke-direct {v0, p1, p2}, Lio/flutter/plugins/inapppurchase/t$c;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, v0}, Lio/flutter/plugins/inapppurchase/e$b;->e(Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic j(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/flutter/plugins/inapppurchase/e$j;

    :try_start_0
    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$b;->h(Lio/flutter/plugins/inapppurchase/e$j;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/e;->b(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    move-result-object v0

    :goto_0
    invoke-interface {p2, v0}, Lf7/a$e;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic k(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    new-instance v1, Lio/flutter/plugins/inapppurchase/t$d;

    invoke-direct {v1, v0, p2}, Lio/flutter/plugins/inapppurchase/t$d;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, p1, v1}, Lio/flutter/plugins/inapppurchase/e$b;->k(Ljava/lang/String;Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic l(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    new-instance v1, Lio/flutter/plugins/inapppurchase/t$e;

    invoke-direct {v1, v0, p2}, Lio/flutter/plugins/inapppurchase/t$e;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, p1, v1}, Lio/flutter/plugins/inapppurchase/e$b;->f(Ljava/lang/String;Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic m(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$p;->values()[Lio/flutter/plugins/inapppurchase/e$p;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    aget-object p1, v1, p1

    new-instance v1, Lio/flutter/plugins/inapppurchase/t$f;

    invoke-direct {v1, v0, p2}, Lio/flutter/plugins/inapppurchase/t$f;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, p1, v1}, Lio/flutter/plugins/inapppurchase/e$b;->n(Lio/flutter/plugins/inapppurchase/e$p;Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic n(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$p;->values()[Lio/flutter/plugins/inapppurchase/e$p;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    aget-object p1, v1, p1

    new-instance v1, Lio/flutter/plugins/inapppurchase/t$g;

    invoke-direct {v1, v0, p2}, Lio/flutter/plugins/inapppurchase/t$g;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, p1, v1}, Lio/flutter/plugins/inapppurchase/e$b;->a(Lio/flutter/plugins/inapppurchase/e$p;Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static synthetic o(Lio/flutter/plugins/inapppurchase/e$b;Ljava/lang/Object;Lf7/a$e;)V
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    new-instance v1, Lio/flutter/plugins/inapppurchase/t$h;

    invoke-direct {v1, v0, p2}, Lio/flutter/plugins/inapppurchase/t$h;-><init>(Ljava/util/ArrayList;Lf7/a$e;)V

    invoke-interface {p0, p1, v1}, Lio/flutter/plugins/inapppurchase/e$b;->g(Ljava/util/List;Lio/flutter/plugins/inapppurchase/e$a0;)V

    return-void
.end method

.method public static p(Lf7/c;Lio/flutter/plugins/inapppurchase/e$b;)V
    .locals 4

    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v1

    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isReady"

    invoke-direct {v0, p0, v2, v1}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    new-instance v2, Lio/flutter/plugins/inapppurchase/f;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/f;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_0
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.startConnection"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_1

    new-instance v2, Lio/flutter/plugins/inapppurchase/o;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/o;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_1
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.endConnection"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_2

    new-instance v2, Lio/flutter/plugins/inapppurchase/p;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/p;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_2

    :cond_2
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_2
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.getBillingConfigAsync"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_3

    new-instance v2, Lio/flutter/plugins/inapppurchase/q;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/q;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_3

    :cond_3
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_3
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.launchBillingFlow"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_4

    new-instance v2, Lio/flutter/plugins/inapppurchase/r;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/r;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_4

    :cond_4
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_4
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.acknowledgePurchase"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_5

    new-instance v2, Lio/flutter/plugins/inapppurchase/s;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/s;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_5

    :cond_5
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_5
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.consumeAsync"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_6

    new-instance v2, Lio/flutter/plugins/inapppurchase/g;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/g;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_6

    :cond_6
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_6
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryPurchasesAsync"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_7

    new-instance v2, Lio/flutter/plugins/inapppurchase/h;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/h;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_7

    :cond_7
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_7
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryPurchaseHistoryAsync"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_8

    new-instance v2, Lio/flutter/plugins/inapppurchase/i;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/i;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_8

    :cond_8
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_8
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryProductDetailsAsync"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_9

    new-instance v2, Lio/flutter/plugins/inapppurchase/j;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/j;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_9

    :cond_9
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_9
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isFeatureSupported"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_a

    new-instance v2, Lio/flutter/plugins/inapppurchase/k;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/k;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_a

    :cond_a
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_a
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isAlternativeBillingOnlyAvailableAsync"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_b

    new-instance v2, Lio/flutter/plugins/inapppurchase/l;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/l;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_b

    :cond_b
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_b
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.showAlternativeBillingOnlyInformationDialog"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_c

    new-instance v2, Lio/flutter/plugins/inapppurchase/m;

    invoke-direct {v2, p1}, Lio/flutter/plugins/inapppurchase/m;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, v2}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_c

    :cond_c
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_c
    new-instance v0, Lf7/a;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/t;->a()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.createAlternativeBillingOnlyReportingDetailsAsync"

    invoke-direct {v0, p0, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    if-eqz p1, :cond_d

    new-instance p0, Lio/flutter/plugins/inapppurchase/n;

    invoke-direct {p0, p1}, Lio/flutter/plugins/inapppurchase/n;-><init>(Lio/flutter/plugins/inapppurchase/e$b;)V

    invoke-virtual {v0, p0}, Lf7/a;->e(Lf7/a$d;)V

    goto :goto_d

    :cond_d
    invoke-virtual {v0, v1}, Lf7/a;->e(Lf7/a$d;)V

    :goto_d
    return-void
.end method
