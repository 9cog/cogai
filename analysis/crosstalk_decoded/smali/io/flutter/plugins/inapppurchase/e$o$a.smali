.class public final Lio/flutter/plugins/inapppurchase/e$o$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/inapppurchase/e$o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Lio/flutter/plugins/inapppurchase/e$k;

.field private b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$n;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lio/flutter/plugins/inapppurchase/e$o;
    .locals 2

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$o;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$o;-><init>()V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$o$a;->a:Lio/flutter/plugins/inapppurchase/e$k;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$o;->b(Lio/flutter/plugins/inapppurchase/e$k;)V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$o$a;->b:Ljava/util/List;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$o;->c(Ljava/util/List;)V

    return-object v0
.end method

.method public b(Lio/flutter/plugins/inapppurchase/e$k;)Lio/flutter/plugins/inapppurchase/e$o$a;
    .locals 0

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$o$a;->a:Lio/flutter/plugins/inapppurchase/e$k;

    return-object p0
.end method

.method public c(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$o$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$n;",
            ">;)",
            "Lio/flutter/plugins/inapppurchase/e$o$a;"
        }
    .end annotation

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$o$a;->b:Ljava/util/List;

    return-object p0
.end method
