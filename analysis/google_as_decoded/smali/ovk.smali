.class final Lovk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lozg;


# instance fields
.field final synthetic a:Lovm;

.field private final b:Loyp;

.field private c:Z


# direct methods
.method public constructor <init>(Lovm;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lovk;->a:Lovm;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Loyp;

    .line 7
    .line 8
    iget-object p1, p1, Lovm;->d:Loyk;

    .line 9
    .line 10
    invoke-interface {p1}, Loyk;->a()Lozk;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, p1}, Loyp;-><init>(Lozk;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lovk;->b:Loyp;

    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()Lozk;
    .locals 0

    .line 1
    iget-object p0, p0, Lovk;->b:Loyp;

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

.method public final bV(Loyj;J)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lovk;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, Loyj;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1, p2, p3}, Loty;->B(JJ)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lovk;->a:Lovm;

    .line 11
    .line 12
    iget-object p0, p0, Lovm;->d:Loyk;

    .line 13
    .line 14
    invoke-interface {p0, p1, p2, p3}, Loyk;->bV(Loyj;J)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "closed"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lovk;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lovk;->c:Z

    .line 8
    .line 9
    iget-object v0, p0, Lovk;->b:Loyp;

    .line 10
    .line 11
    invoke-static {v0}, Lovm;->l(Loyp;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lovk;->a:Lovm;

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    iput v0, p0, Lovm;->e:I

    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final flush()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lovk;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p0, p0, Lovk;->a:Lovm;

    .line 7
    .line 8
    iget-object p0, p0, Lovm;->d:Loyk;

    .line 9
    .line 10
    invoke-interface {p0}, Loyk;->flush()V

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
