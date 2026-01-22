.class public final synthetic Ln6/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Ljava/lang/Exception;

.field public final synthetic f:Lf7/k$d;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Exception;Lf7/k$d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/y;->e:Ljava/lang/Exception;

    iput-object p2, p0, Ln6/y;->f:Lf7/k$d;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Ln6/y;->e:Ljava/lang/Exception;

    iget-object v1, p0, Ln6/y;->f:Lf7/k$d;

    invoke-static {v0, v1}, Ln6/v$g;->a(Ljava/lang/Exception;Lf7/k$d;)V

    return-void
.end method
