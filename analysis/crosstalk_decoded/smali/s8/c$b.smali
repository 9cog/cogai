.class Ls8/c$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls8/c;->j()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Ls8/c;


# direct methods
.method constructor <init>(Ls8/c;)V
    .locals 0

    iput-object p1, p0, Ls8/c$b;->e:Ls8/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    const-string v0, "DartBackgroundExec"

    const-string v1, "Shutting down background FlutterEngine instance."

    invoke-static {v0, v1}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Ls8/c$b;->e:Ls8/c;

    invoke-static {v1}, Ls8/c;->e(Ls8/c;)Lio/flutter/embedding/engine/a;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Ls8/c$b;->e:Ls8/c;

    invoke-static {v1}, Ls8/c;->e(Ls8/c;)Lio/flutter/embedding/engine/a;

    move-result-object v1

    invoke-virtual {v1}, Lio/flutter/embedding/engine/a;->g()V

    iget-object v1, p0, Ls8/c$b;->e:Ls8/c;

    const/4 v2, 0x0

    invoke-static {v1, v2}, Ls8/c;->f(Ls8/c;Lio/flutter/embedding/engine/a;)Lio/flutter/embedding/engine/a;

    :cond_0
    const-string v1, "FlutterEngine instance terminated."

    invoke-static {v0, v1}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
