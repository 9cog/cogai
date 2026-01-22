.class public final synthetic Lio/flutter/plugin/platform/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/flutter/plugin/platform/y$a;

.field public final synthetic f:Lio/flutter/plugin/platform/i0;

.field public final synthetic g:F

.field public final synthetic h:Le7/m$b;


# direct methods
.method public synthetic constructor <init>(Lio/flutter/plugin/platform/y$a;Lio/flutter/plugin/platform/i0;FLe7/m$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/flutter/plugin/platform/x;->e:Lio/flutter/plugin/platform/y$a;

    iput-object p2, p0, Lio/flutter/plugin/platform/x;->f:Lio/flutter/plugin/platform/i0;

    iput p3, p0, Lio/flutter/plugin/platform/x;->g:F

    iput-object p4, p0, Lio/flutter/plugin/platform/x;->h:Le7/m$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lio/flutter/plugin/platform/x;->e:Lio/flutter/plugin/platform/y$a;

    iget-object v1, p0, Lio/flutter/plugin/platform/x;->f:Lio/flutter/plugin/platform/i0;

    iget v2, p0, Lio/flutter/plugin/platform/x;->g:F

    iget-object v3, p0, Lio/flutter/plugin/platform/x;->h:Le7/m$b;

    invoke-static {v0, v1, v2, v3}, Lio/flutter/plugin/platform/y$a;->j(Lio/flutter/plugin/platform/y$a;Lio/flutter/plugin/platform/i0;FLe7/m$b;)V

    return-void
.end method
