.class final Lnsv;
.super Lnro;
.source "PG"


# instance fields
.field final synthetic a:Lntg;


# direct methods
.method public constructor <init>(Lntg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnsv;->a:Lntg;

    .line 2
    .line 3
    invoke-direct {p0}, Lnro;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method protected final a()V
    .locals 0

    .line 1
    iget-object p0, p0, Lnsv;->a:Lntg;

    .line 2
    .line 3
    invoke-virtual {p0}, Lntg;->g()V

    .line 4
    .line 5
    .line 6
    return-void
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

.method protected final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lnsv;->a:Lntg;

    .line 2
    .line 3
    iget-object v0, v0, Lntg;->z:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p0, p0, Lnsv;->a:Lntg;

    .line 13
    .line 14
    invoke-virtual {p0}, Lntg;->i()V

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
.end method
