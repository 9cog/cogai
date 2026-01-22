.class Ls8/b$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly8/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls8/b;->x(Lf7/j;Lf7/k$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lf7/k$d;

.field final synthetic b:Ls8/b;


# direct methods
.method constructor <init>(Ls8/b;Lf7/k$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Ls8/b$d;->b:Ls8/b;

    iput-object p2, p0, Ls8/b$d;->a:Lf7/k$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a([BLb9/a;)V
    .locals 2

    if-eqz p2, :cond_0

    iget-object p1, p0, Ls8/b$d;->a:Lf7/k$d;

    invoke-virtual {p2}, Lb9/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2}, Lb9/a;->b()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, v1, p2}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object p2, p0, Ls8/b$d;->a:Lf7/k$d;

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
