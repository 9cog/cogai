.class public final synthetic Lfhh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lfhi;

.field public final synthetic b:Lgca;


# direct methods
.method public synthetic constructor <init>(Lfhi;Lgca;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfhh;->a:Lfhi;

    .line 5
    .line 6
    iput-object p2, p0, Lfhh;->b:Lgca;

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
    .locals 5

    .line 1
    new-instance v0, Lfhf;

    .line 2
    .line 3
    iget-object v1, p0, Lfhh;->b:Lgca;

    .line 4
    .line 5
    iget-object v2, v1, Lgca;->n:Landroid/os/UserHandle;

    .line 6
    .line 7
    iget-object v3, v1, Lgca;->f:Landroid/net/Uri;

    .line 8
    .line 9
    iget-object v1, v1, Lgca;->i:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/os/UserHandle;->getIdentifier()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-direct {v0, v3, v1, v2, v4}, Lfhf;-><init>(Landroid/net/Uri;Ljava/lang/String;ILj$/time/Instant;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lfhh;->a:Lfhi;

    .line 23
    .line 24
    iget-object p0, p0, Lfhi;->a:Leyu;

    .line 25
    .line 26
    invoke-interface {p0, v0}, Leyu;->e(Lewl;)V

    .line 27
    .line 28
    .line 29
    return-void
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
