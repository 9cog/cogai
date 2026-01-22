.class public Lio/flutter/plugins/inapppurchase/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/flutter/plugins/inapppurchase/e$a;,
        Lio/flutter/plugins/inapppurchase/e$d;,
        Lio/flutter/plugins/inapppurchase/e$e;,
        Lio/flutter/plugins/inapppurchase/e$b;,
        Lio/flutter/plugins/inapppurchase/e$c;,
        Lio/flutter/plugins/inapppurchase/e$b0;,
        Lio/flutter/plugins/inapppurchase/e$a0;,
        Lio/flutter/plugins/inapppurchase/e$z;,
        Lio/flutter/plugins/inapppurchase/e$y;,
        Lio/flutter/plugins/inapppurchase/e$x;,
        Lio/flutter/plugins/inapppurchase/e$u;,
        Lio/flutter/plugins/inapppurchase/e$s;,
        Lio/flutter/plugins/inapppurchase/e$r;,
        Lio/flutter/plugins/inapppurchase/e$q;,
        Lio/flutter/plugins/inapppurchase/e$m;,
        Lio/flutter/plugins/inapppurchase/e$j;,
        Lio/flutter/plugins/inapppurchase/e$i;,
        Lio/flutter/plugins/inapppurchase/e$g;,
        Lio/flutter/plugins/inapppurchase/e$o;,
        Lio/flutter/plugins/inapppurchase/e$n;,
        Lio/flutter/plugins/inapppurchase/e$l;,
        Lio/flutter/plugins/inapppurchase/e$k;,
        Lio/flutter/plugins/inapppurchase/e$f;,
        Lio/flutter/plugins/inapppurchase/e$v;,
        Lio/flutter/plugins/inapppurchase/e$w;,
        Lio/flutter/plugins/inapppurchase/e$t;,
        Lio/flutter/plugins/inapppurchase/e$h;,
        Lio/flutter/plugins/inapppurchase/e$p;
    }
.end annotation


# direct methods
.method protected static a(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$a;
    .locals 3

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unable to establish connection on channel: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "."

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "channel-error"

    const-string v2, ""

    invoke-direct {v0, v1, p0, v2}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method protected static b(Ljava/lang/Throwable;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    instance-of v1, p0, Lio/flutter/plugins/inapppurchase/e$a;

    if-eqz v1, :cond_0

    check-cast p0, Lio/flutter/plugins/inapppurchase/e$a;

    iget-object v1, p0, Lio/flutter/plugins/inapppurchase/e$a;->e:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p0, p0, Lio/flutter/plugins/inapppurchase/e$a;->f:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cause: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", Stacktrace: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_0
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0
.end method
