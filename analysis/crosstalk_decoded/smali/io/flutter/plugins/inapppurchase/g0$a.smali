.class Lio/flutter/plugins/inapppurchase/g0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc2/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/flutter/plugins/inapppurchase/g0;->i(Ljava/lang/Long;Lio/flutter/plugins/inapppurchase/e$h;Lio/flutter/plugins/inapppurchase/e$a0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private a:Z

.field final synthetic b:Lio/flutter/plugins/inapppurchase/e$a0;

.field final synthetic c:Ljava/lang/Long;

.field final synthetic d:Lio/flutter/plugins/inapppurchase/g0;


# direct methods
.method constructor <init>(Lio/flutter/plugins/inapppurchase/g0;Lio/flutter/plugins/inapppurchase/e$a0;Ljava/lang/Long;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/g0$a;->d:Lio/flutter/plugins/inapppurchase/g0;

    iput-object p2, p0, Lio/flutter/plugins/inapppurchase/g0$a;->b:Lio/flutter/plugins/inapppurchase/e$a0;

    iput-object p3, p0, Lio/flutter/plugins/inapppurchase/g0$a;->c:Ljava/lang/Long;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lio/flutter/plugins/inapppurchase/g0$a;->a:Z

    return-void
.end method


# virtual methods
.method public a(Lcom/android/billingclient/api/h;)V
    .locals 1

    iget-boolean v0, p0, Lio/flutter/plugins/inapppurchase/g0$a;->a:Z

    if-eqz v0, :cond_0

    const-string p1, "InAppPurchasePlugin"

    const-string v0, "Tried to call onBillingSetupFinished multiple times."

    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/flutter/plugins/inapppurchase/g0$a;->a:Z

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0$a;->b:Lio/flutter/plugins/inapppurchase/e$a0;

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p1

    invoke-interface {v0, p1}, Lio/flutter/plugins/inapppurchase/e$a0;->success(Ljava/lang/Object;)V

    return-void
.end method

.method public b()V
    .locals 3

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/g0$a;->d:Lio/flutter/plugins/inapppurchase/g0;

    iget-object v0, v0, Lio/flutter/plugins/inapppurchase/g0;->i:Lio/flutter/plugins/inapppurchase/e$d;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/g0$a;->c:Ljava/lang/Long;

    new-instance v2, Lio/flutter/plugins/inapppurchase/g0$a$a;

    invoke-direct {v2, p0}, Lio/flutter/plugins/inapppurchase/g0$a$a;-><init>(Lio/flutter/plugins/inapppurchase/g0$a;)V

    invoke-virtual {v0, v1, v2}, Lio/flutter/plugins/inapppurchase/e$d;->h(Ljava/lang/Long;Lio/flutter/plugins/inapppurchase/e$b0;)V

    return-void
.end method
