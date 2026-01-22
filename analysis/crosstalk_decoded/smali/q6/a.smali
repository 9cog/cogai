.class public Lq6/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx6/a;


# instance fields
.field private e:Lf7/k;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAttachedToEngine(Lx6/a$b;)V
    .locals 2

    new-instance v0, Lf7/k;

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object p1

    const-string v1, "sqlite3_flutter_libs"

    invoke-direct {v0, p1, v1}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object v0, p0, Lq6/a;->e:Lf7/k;

    new-instance p1, Lq6/a$a;

    invoke-direct {p1, p0}, Lq6/a$a;-><init>(Lq6/a;)V

    invoke-virtual {v0, p1}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method

.method public onDetachedFromEngine(Lx6/a$b;)V
    .locals 1

    iget-object p1, p0, Lq6/a;->e:Lf7/k;

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lf7/k;->e(Lf7/k$c;)V

    iput-object v0, p0, Lq6/a;->e:Lf7/k;

    :cond_0
    return-void
.end method
