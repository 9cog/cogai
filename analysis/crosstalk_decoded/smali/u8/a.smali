.class public abstract Lu8/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static g:Lu8/a;

.field private static h:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lu8/a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field protected e:Ljava/lang/Long;

.field protected f:Ljava/lang/Long;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lu8/a;->e:Ljava/lang/Long;

    iput-object v0, p0, Lu8/a;->f:Ljava/lang/Long;

    return-void
.end method

.method public static c(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Long;Ljava/lang/Long;)V
    .locals 3

    const-string v0, "BACKGROUND_EXECUTION_EXCEPTION"

    const-string v1, "BackgroundExecutor"

    :try_start_0
    sget-object v2, Lu8/a;->h:Ljava/lang/Class;

    if-eqz v2, :cond_3

    sget-object v2, Lu8/a;->g:Lu8/a;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lu8/a;->a()Z

    move-result v2

    if-eqz v2, :cond_1

    :cond_0
    sget-object v2, Lu8/a;->h:Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lu8/a;

    sput-object v2, Lu8/a;->g:Lu8/a;

    iput-object p2, v2, Lu8/a;->e:Ljava/lang/Long;

    iput-object p3, v2, Lu8/a;->f:Ljava/lang/Long;

    :cond_1
    sget-object p2, Lu8/a;->g:Lu8/a;

    invoke-virtual {p2, p0, p1}, Lu8/a;->b(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result p0

    if-eqz p0, :cond_2

    return-void

    :cond_2
    const/4 p0, 0x0

    sput-object p0, Lu8/a;->g:Lu8/a;

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p0

    const-string p1, "The background executor could not be started."

    const-string p2, "insufficientRequirements.backgroundExecutor.run"

    invoke-virtual {p0, v1, v0, p1, p2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p0

    throw p0

    :cond_3
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p0

    const-string p1, "INITIALIZATION_EXCEPTION"

    const-string p2, "There is no valid background executor available to run."

    const-string p3, "insufficientRequirements.backgroundExecutorClass"

    invoke-virtual {p0, v1, p1, p2, p3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p0

    throw p0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    :goto_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const/4 p2, 0x1

    new-array p2, p2, [Ljava/lang/Object;

    const/4 p3, 0x0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v2

    aput-object v2, p2, p3

    const-string p3, "%s"

    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, v1, v0, p2, p0}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object p0

    throw p0
.end method

.method public static d(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lu8/a;",
            ">;)V"
        }
    .end annotation

    sput-object p0, Lu8/a;->h:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public abstract a()Z
.end method

.method public abstract b(Landroid/content/Context;Landroid/content/Intent;)Z
.end method
