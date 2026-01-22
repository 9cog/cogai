.class public final synthetic Lio/flutter/plugins/inapppurchase/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc2/r;


# instance fields
.field public final synthetic a:Lio/flutter/plugins/inapppurchase/c;

.field public final synthetic b:Lio/flutter/plugins/inapppurchase/e$d;


# direct methods
.method public synthetic constructor <init>(Lio/flutter/plugins/inapppurchase/c;Lio/flutter/plugins/inapppurchase/e$d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/b;->a:Lio/flutter/plugins/inapppurchase/c;

    iput-object p2, p0, Lio/flutter/plugins/inapppurchase/b;->b:Lio/flutter/plugins/inapppurchase/e$d;

    return-void
.end method


# virtual methods
.method public final a(Lcom/android/billingclient/api/k;)V
    .locals 2

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/b;->a:Lio/flutter/plugins/inapppurchase/c;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/b;->b:Lio/flutter/plugins/inapppurchase/e$d;

    invoke-static {v0, v1, p1}, Lio/flutter/plugins/inapppurchase/c;->b(Lio/flutter/plugins/inapppurchase/c;Lio/flutter/plugins/inapppurchase/e$d;Lcom/android/billingclient/api/k;)V

    return-void
.end method
