.class public final synthetic Lf3/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La3/i;


# instance fields
.field public final synthetic a:Lf3/v;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:Le3/a;

.field public final synthetic d:Lf3/a;

.field public final synthetic e:Lf3/d;


# direct methods
.method public synthetic constructor <init>(Lf3/v;Ljava/util/concurrent/atomic/AtomicReference;Le3/a;Lf3/a;Lf3/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf3/l;->a:Lf3/v;

    iput-object p2, p0, Lf3/l;->b:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p3, p0, Lf3/l;->c:Le3/a;

    iput-object p4, p0, Lf3/l;->d:Lf3/a;

    iput-object p5, p0, Lf3/l;->e:Lf3/d;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    check-cast p1, Lf3/w;

    check-cast p2, Lw3/m;

    new-instance v0, Lf3/t;

    iget-object v1, p0, Lf3/l;->a:Lf3/v;

    iget-object v2, p0, Lf3/l;->b:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v3, p0, Lf3/l;->c:Le3/a;

    invoke-direct {v0, v1, v2, p2, v3}, Lf3/t;-><init>(Lf3/v;Ljava/util/concurrent/atomic/AtomicReference;Lw3/m;Le3/a;)V

    invoke-virtual {p1}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lf3/i;

    iget-object p2, p0, Lf3/l;->d:Lf3/a;

    iget-object v1, p0, Lf3/l;->e:Lf3/d;

    invoke-virtual {p1, v0, p2, v1}, Lf3/i;->H1(Lf3/h;Lf3/a;Lf3/k;)V

    return-void
.end method
