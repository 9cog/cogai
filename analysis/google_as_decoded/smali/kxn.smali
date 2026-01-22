.class public final Lkxn;
.super Lkxo;
.source "PG"


# instance fields
.field public final a:Lmbc;

.field public final b:Ljava/util/concurrent/atomic/AtomicReference;

.field final synthetic c:Lpar;


# direct methods
.method public constructor <init>(Lpar;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lkxn;->c:Lpar;

    .line 2
    .line 3
    invoke-direct {p0}, Lkxo;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lmbc;

    .line 7
    .line 8
    invoke-direct {p1}, Lmbc;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lkxn;->a:Lmbc;

    .line 12
    .line 13
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    sget-object v0, Lkxm;->a:Lkxm;

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lkxn;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()Lman;
    .locals 0

    .line 1
    iget-object p0, p0, Lkxn;->a:Lmbc;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lkxn;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    sget-object v1, Lkxm;->a:Lkxm;

    .line 4
    .line 5
    sget-object v2, Lkxm;->c:Lkxm;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, La;->s(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    xor-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    iget-object v1, p0, Lkxn;->c:Lpar;

    .line 14
    .line 15
    invoke-virtual {v1, v0, p0}, Lpar;->n(ILkxo;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
