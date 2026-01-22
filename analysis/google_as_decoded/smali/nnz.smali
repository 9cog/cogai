.class final Lnnz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:I

.field final synthetic b:Lnoa;


# direct methods
.method public constructor <init>(Lnoa;I)V
    .locals 0

    .line 1
    iput p2, p0, Lnnz;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lnnz;->b:Lnoa;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    :try_start_0
    sget v0, Lobq;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 2
    .line 3
    :try_start_1
    iget-object v0, p0, Lnnz;->b:Lnoa;

    .line 4
    .line 5
    iget-object v0, v0, Lnoa;->p:Lntx;

    .line 6
    .line 7
    iget v1, p0, Lnnz;->a:I

    .line 8
    .line 9
    const-string v2, "numMessages must be > 0"

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-static {v3, v2}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lntx;->b()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-wide v2, v0, Lntx;->e:J

    .line 23
    .line 24
    int-to-long v4, v1

    .line 25
    add-long/2addr v2, v4

    .line 26
    iput-wide v2, v0, Lntx;->e:J

    .line 27
    .line 28
    invoke-virtual {v0}, Lntx;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 34
    :catchall_1
    move-exception v0

    .line 35
    iget-object p0, p0, Lnnz;->b:Lnoa;

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lnoa;->n(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    return-void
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
