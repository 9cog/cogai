.class Ls8/c$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls8/c$a;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Ls8/c$a;


# direct methods
.method constructor <init>(Ls8/c$a;)V
    .locals 0

    iput-object p1, p0, Ls8/c$a$a;->e:Ls8/c$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    invoke-static {}, Lr6/a;->e()Lr6/a;

    move-result-object v0

    invoke-virtual {v0}, Lr6/a;->c()Lv6/f;

    move-result-object v0

    invoke-virtual {v0}, Lv6/f;->j()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ls8/c;->n:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v1

    const-string v2, "DartBackgroundExec"

    const-string v3, "Creating background FlutterEngine instance."

    invoke-static {v2, v3}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, p0, Ls8/c$a$a;->e:Ls8/c$a;

    iget-object v3, v3, Ls8/c$a;->g:Ls8/c;

    new-instance v4, Lio/flutter/embedding/engine/a;

    sget-object v5, Ls8/c;->n:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-direct {v4, v5}, Lio/flutter/embedding/engine/a;-><init>(Landroid/content/Context;)V

    invoke-static {v3, v4}, Ls8/c;->f(Ls8/c;Lio/flutter/embedding/engine/a;)Lio/flutter/embedding/engine/a;

    iget-object v3, p0, Ls8/c$a$a;->e:Ls8/c$a;

    iget-object v3, v3, Ls8/c$a;->f:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-static {v3, v4}, Lio/flutter/view/FlutterCallbackInformation;->lookupCallbackInformation(J)Lio/flutter/view/FlutterCallbackInformation;

    move-result-object v3

    if-nez v3, :cond_0

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    const-string v1, "MISSING_ARGUMENTS"

    const-string v3, "The flutter background reference for dart background action is invalid"

    const-string v4, "arguments.required.FlutterCallbackInformation"

    invoke-virtual {v0, v2, v1, v3, v4}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v4, p0, Ls8/c$a$a;->e:Ls8/c$a;

    iget-object v4, v4, Ls8/c$a;->g:Ls8/c;

    invoke-static {v4}, Ls8/c;->e(Ls8/c;)Lio/flutter/embedding/engine/a;

    move-result-object v4

    invoke-virtual {v4}, Lio/flutter/embedding/engine/a;->j()Lt6/a;

    move-result-object v4

    iget-object v5, p0, Ls8/c$a$a;->e:Ls8/c$a;

    iget-object v5, v5, Ls8/c$a;->g:Ls8/c;

    invoke-static {v5, v4}, Ls8/c;->g(Ls8/c;Lf7/c;)V

    const-string v5, "Executing background FlutterEngine instance."

    invoke-static {v2, v5}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, Lt6/a$b;

    invoke-direct {v2, v1, v0, v3}, Lt6/a$b;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;Lio/flutter/view/FlutterCallbackInformation;)V

    invoke-virtual {v4, v2}, Lt6/a;->j(Lt6/a$b;)V

    :goto_0
    return-void
.end method
