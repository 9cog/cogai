.class public final Lio/flutter/plugins/inapppurchase/e$x$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/inapppurchase/e$x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$m;",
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
.method public a()Lio/flutter/plugins/inapppurchase/e$x;
    .locals 2

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$x;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$x;-><init>()V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x;->b(Ljava/lang/String;)V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x;->c(Ljava/lang/String;)V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x;->e(Ljava/lang/String;)V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->d:Ljava/util/List;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x;->d(Ljava/util/List;)V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->e:Ljava/util/List;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x;->f(Ljava/util/List;)V

    return-object v0
.end method

.method public b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$x$a;
    .locals 0

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->a:Ljava/lang/String;

    return-object p0
.end method

.method public c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$x$a;
    .locals 0

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->b:Ljava/lang/String;

    return-object p0
.end method

.method public d(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$x$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lio/flutter/plugins/inapppurchase/e$x$a;"
        }
    .end annotation

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->d:Ljava/util/List;

    return-object p0
.end method

.method public e(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$x$a;
    .locals 0

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->c:Ljava/lang/String;

    return-object p0
.end method

.method public f(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$x$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$m;",
            ">;)",
            "Lio/flutter/plugins/inapppurchase/e$x$a;"
        }
    .end annotation

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$x$a;->e:Ljava/util/List;

    return-object p0
.end method
