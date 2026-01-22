.class public final synthetic Lio/flutter/plugin/platform/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/flutter/plugin/platform/y;


# direct methods
.method public synthetic constructor <init>(Lio/flutter/plugin/platform/y;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/flutter/plugin/platform/u;->e:Lio/flutter/plugin/platform/y;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lio/flutter/plugin/platform/u;->e:Lio/flutter/plugin/platform/y;

    invoke-static {v0}, Lio/flutter/plugin/platform/y;->e(Lio/flutter/plugin/platform/y;)V

    return-void
.end method
