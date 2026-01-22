.class public final Lavw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lavu;


# instance fields
.field private final a:Lagp;

.field private final b:Lafs;


# direct methods
.method public constructor <init>(Lagp;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lavw;->a:Lagp;

    .line 5
    .line 6
    new-instance v0, Lavv;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lavv;-><init>(Lagp;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lavw;->b:Lafs;

    .line 12
    .line 13
    return-void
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
.method public final a(Ljava/lang/String;)Ljava/lang/Long;
    .locals 3

    .line 1
    const-string v0, "SELECT long_value FROM Preference where `key`=?"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lagx;->a(Ljava/lang/String;I)Lagx;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Lagx;->g(ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lavw;->a:Lagp;

    .line 12
    .line 13
    invoke-virtual {p1}, Lagp;->o()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lavw;->a:Lagp;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-static {p0, v0, p1}, Lwl;->p(Lagp;Lajt;Z)Landroid/database/Cursor;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-interface {p0, p1}, Landroid/database/Cursor;->isNull(I)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    :cond_1
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lagx;->j()V

    .line 49
    .line 50
    .line 51
    return-object v2

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lagx;->j()V

    .line 57
    .line 58
    .line 59
    throw p1
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final b(Lavt;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lavw;->a:Lagp;

    .line 2
    .line 3
    invoke-virtual {v0}, Lagp;->o()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lavw;->a:Lagp;

    .line 7
    .line 8
    invoke-virtual {v0}, Lagp;->p()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, Lavw;->b:Lafs;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lafs;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lavw;->a:Lagp;

    .line 17
    .line 18
    invoke-virtual {p1}, Lagp;->s()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lavw;->a:Lagp;

    .line 22
    .line 23
    invoke-virtual {p0}, Lagp;->q()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object p0, p0, Lavw;->a:Lagp;

    .line 29
    .line 30
    invoke-virtual {p0}, Lagp;->q()V

    .line 31
    .line 32
    .line 33
    throw p1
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
