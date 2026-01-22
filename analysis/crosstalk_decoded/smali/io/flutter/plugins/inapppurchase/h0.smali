.class Lio/flutter/plugins/inapppurchase/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc2/o;


# instance fields
.field private final a:Lio/flutter/plugins/inapppurchase/e$d;


# direct methods
.method constructor <init>(Lio/flutter/plugins/inapppurchase/e$d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/h0;->a:Lio/flutter/plugins/inapppurchase/e$d;

    return-void
.end method


# virtual methods
.method public a(Lcom/android/billingclient/api/h;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/h;",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/Purchase;",
            ">;)V"
        }
    .end annotation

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

    iget-object p2, p0, Lio/flutter/plugins/inapppurchase/h0;->a:Lio/flutter/plugins/inapppurchase/e$d;

    invoke-virtual {p1}, Lio/flutter/plugins/inapppurchase/e$u$a;->a()Lio/flutter/plugins/inapppurchase/e$u;

    move-result-object p1

    new-instance v0, Lio/flutter/plugins/inapppurchase/h0$a;

    invoke-direct {v0, p0}, Lio/flutter/plugins/inapppurchase/h0$a;-><init>(Lio/flutter/plugins/inapppurchase/h0;)V

    invoke-virtual {p2, p1, v0}, Lio/flutter/plugins/inapppurchase/e$d;->i(Lio/flutter/plugins/inapppurchase/e$u;Lio/flutter/plugins/inapppurchase/e$b0;)V

    return-void
.end method
