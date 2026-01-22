.class public Lio/flutter/plugins/inapppurchase/e$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/inapppurchase/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field private final a:Lf7/c;


# direct methods
.method public constructor <init>(Lf7/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$d;->a:Lf7/c;

    return-void
.end method

.method public static synthetic a(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Lio/flutter/plugins/inapppurchase/e$d;->e(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic b(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Lio/flutter/plugins/inapppurchase/e$d;->g(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic c(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Lio/flutter/plugins/inapppurchase/e$d;->f(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V

    return-void
.end method

.method static d()Lf7/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lf7/i<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    sget-object v0, Lio/flutter/plugins/inapppurchase/e$e;->d:Lio/flutter/plugins/inapppurchase/e$e;

    return-object v0
.end method

.method private static synthetic e(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V
    .locals 4

    instance-of v0, p1, Ljava/util/List;

    if-eqz v0, :cond_1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_0

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    const/4 v2, 0x0

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const/4 v3, 0x2

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-direct {v0, v2, v1, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0, v0}, Lio/flutter/plugins/inapppurchase/e$b0;->a(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lio/flutter/plugins/inapppurchase/e$b0;->b()V

    goto :goto_0

    :cond_1
    const-string p1, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected"

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/e;->a(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$b0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method private static synthetic f(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V
    .locals 4

    instance-of v0, p1, Ljava/util/List;

    if-eqz v0, :cond_1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_0

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    const/4 v2, 0x0

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const/4 v3, 0x2

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-direct {v0, v2, v1, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0, v0}, Lio/flutter/plugins/inapppurchase/e$b0;->a(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lio/flutter/plugins/inapppurchase/e$b0;->b()V

    goto :goto_0

    :cond_1
    const-string p1, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated"

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/e;->a(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$b0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method private static synthetic g(Lio/flutter/plugins/inapppurchase/e$b0;Ljava/lang/Object;)V
    .locals 4

    instance-of v0, p1, Ljava/util/List;

    if-eqz v0, :cond_1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_0

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    const/4 v2, 0x0

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const/4 v3, 0x2

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-direct {v0, v2, v1, p1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0, v0}, Lio/flutter/plugins/inapppurchase/e$b0;->a(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lio/flutter/plugins/inapppurchase/e$b0;->b()V

    goto :goto_0

    :cond_1
    const-string p1, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling"

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/e;->a(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$a;

    move-result-object p1

    invoke-interface {p0, p1}, Lio/flutter/plugins/inapppurchase/e$b0;->a(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public h(Ljava/lang/Long;Lio/flutter/plugins/inapppurchase/e$b0;)V
    .locals 4

    new-instance v0, Lf7/a;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$d;->a:Lf7/c;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$d;->d()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected"

    invoke-direct {v0, v1, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance p1, Lio/flutter/plugins/inapppurchase/v;

    invoke-direct {p1, p2}, Lio/flutter/plugins/inapppurchase/v;-><init>(Lio/flutter/plugins/inapppurchase/e$b0;)V

    invoke-virtual {v0, v1, p1}, Lf7/a;->d(Ljava/lang/Object;Lf7/a$e;)V

    return-void
.end method

.method public i(Lio/flutter/plugins/inapppurchase/e$u;Lio/flutter/plugins/inapppurchase/e$b0;)V
    .locals 4

    new-instance v0, Lf7/a;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$d;->a:Lf7/c;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$d;->d()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated"

    invoke-direct {v0, v1, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance p1, Lio/flutter/plugins/inapppurchase/u;

    invoke-direct {p1, p2}, Lio/flutter/plugins/inapppurchase/u;-><init>(Lio/flutter/plugins/inapppurchase/e$b0;)V

    invoke-virtual {v0, v1, p1}, Lf7/a;->d(Ljava/lang/Object;Lf7/a$e;)V

    return-void
.end method

.method public j(Lio/flutter/plugins/inapppurchase/e$y;Lio/flutter/plugins/inapppurchase/e$b0;)V
    .locals 4

    new-instance v0, Lf7/a;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$d;->a:Lf7/c;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$d;->d()Lf7/i;

    move-result-object v2

    const-string v3, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling"

    invoke-direct {v0, v1, v3, v2}, Lf7/a;-><init>(Lf7/c;Ljava/lang/String;Lf7/i;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance p1, Lio/flutter/plugins/inapppurchase/w;

    invoke-direct {p1, p2}, Lio/flutter/plugins/inapppurchase/w;-><init>(Lio/flutter/plugins/inapppurchase/e$b0;)V

    invoke-virtual {v0, v1, p1}, Lf7/a;->d(Ljava/lang/Object;Lf7/a$e;)V

    return-void
.end method
