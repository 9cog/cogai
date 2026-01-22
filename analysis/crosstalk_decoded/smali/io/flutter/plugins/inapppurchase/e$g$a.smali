.class public final Lio/flutter/plugins/inapppurchase/e$g$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/inapppurchase/e$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Lio/flutter/plugins/inapppurchase/e$k;

.field private b:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lio/flutter/plugins/inapppurchase/e$g;
    .locals 2

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$g;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$g;-><init>()V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$g$a;->a:Lio/flutter/plugins/inapppurchase/e$k;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$g;->b(Lio/flutter/plugins/inapppurchase/e$k;)V

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$g$a;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$g;->c(Ljava/lang/String;)V

    return-object v0
.end method

.method public b(Lio/flutter/plugins/inapppurchase/e$k;)Lio/flutter/plugins/inapppurchase/e$g$a;
    .locals 0

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$g$a;->a:Lio/flutter/plugins/inapppurchase/e$k;

    return-object p0
.end method

.method public c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$g$a;
    .locals 0

    iput-object p1, p0, Lio/flutter/plugins/inapppurchase/e$g$a;->b:Ljava/lang/String;

    return-object p0
.end method
