.class public Lb3/c$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb3/c$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4
    name = "d"
.end annotation


# instance fields
.field final synthetic a:Lb3/c;


# direct methods
.method public constructor <init>(Lb3/c;)V
    .locals 0

    iput-object p1, p0, Lb3/c$d;->a:Lb3/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ly2/a;)V
    .locals 2

    invoke-virtual {p1}, Ly2/a;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    iget-object v0, p0, Lb3/c$d;->a:Lb3/c;

    invoke-virtual {v0}, Lb3/c;->B()Ljava/util/Set;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lb3/c;->i(Lb3/k;Ljava/util/Set;)V

    return-void

    :cond_0
    iget-object v0, p0, Lb3/c$d;->a:Lb3/c;

    invoke-static {v0}, Lb3/c;->T(Lb3/c;)Lb3/c$b;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lb3/c$d;->a:Lb3/c;

    invoke-static {v0}, Lb3/c;->T(Lb3/c;)Lb3/c$b;

    move-result-object v0

    invoke-interface {v0, p1}, Lb3/c$b;->g(Ly2/a;)V

    :cond_1
    return-void
.end method
