.class Lio/flutter/plugins/inapppurchase/t$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/flutter/plugins/inapppurchase/e$a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/flutter/plugins/inapppurchase/t;->p(Lf7/c;Lio/flutter/plugins/inapppurchase/e$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/flutter/plugins/inapppurchase/e$a0<",
        "Lio/flutter/plugins/inapppurchase/e$k;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/util/ArrayList;

.field final synthetic b:Lf7/a$e;


# direct methods
.method constructor <init>(Ljava/util/ArrayList;Lf7/a$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/t$j;->a:Ljava/util/ArrayList;

    iput-object p2, p0, Lio/flutter/plugins/inapppurchase/t$j;->b:Lf7/a$e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 1

    invoke-static {p1}, Lio/flutter/plugins/inapppurchase/e;->b(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    move-result-object p1

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/t$j;->b:Lf7/a$e;

    invoke-interface {v0, p1}, Lf7/a$e;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public b(Lio/flutter/plugins/inapppurchase/e$k;)V
    .locals 2

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/t$j;->a:Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    iget-object p1, p0, Lio/flutter/plugins/inapppurchase/t$j;->b:Lf7/a$e;

    iget-object v0, p0, Lio/flutter/plugins/inapppurchase/t$j;->a:Ljava/util/ArrayList;

    invoke-interface {p1, v0}, Lf7/a$e;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic success(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lio/flutter/plugins/inapppurchase/e$k;

    invoke-virtual {p0, p1}, Lio/flutter/plugins/inapppurchase/t$j;->b(Lio/flutter/plugins/inapppurchase/e$k;)V

    return-void
.end method
