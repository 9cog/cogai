.class final Lf1/m$d;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf1/m;-><init>(Ly7/a;Lf1/k;Ljava/util/List;Lf1/b;Li8/j0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/l<",
        "Ljava/lang/Throwable;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Lf1/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf1/m<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lf1/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf1/m<",
            "TT;>;)V"
        }
    .end annotation

    iput-object p1, p0, Lf1/m$d;->e:Lf1/m;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lf1/m$d;->e:Lf1/m;

    invoke-static {v0}, Lf1/m;->e(Lf1/m;)Ll8/j;

    move-result-object v0

    new-instance v1, Lf1/h;

    invoke-direct {v1, p1}, Lf1/h;-><init>(Ljava/lang/Throwable;)V

    invoke-interface {v0, v1}, Ll8/j;->setValue(Ljava/lang/Object;)V

    :goto_0
    sget-object p1, Lf1/m;->k:Lf1/m$a;

    invoke-virtual {p1}, Lf1/m$a;->b()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lf1/m$d;->e:Lf1/m;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p1}, Lf1/m$a;->a()Ljava/util/Set;

    move-result-object p1

    invoke-static {v1}, Lf1/m;->f(Lf1/m;)Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    sget-object p1, Lo7/r;->a:Lo7/r;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lf1/m$d;->a(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
