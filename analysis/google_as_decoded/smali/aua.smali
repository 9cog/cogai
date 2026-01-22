.class public final Laua;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "PG"


# instance fields
.field final synthetic a:Lolm;

.field final synthetic b:Lonn;


# direct methods
.method public constructor <init>(Lolm;Lonn;)V
    .locals 0

    .line 1
    iput-object p1, p0, Laua;->a:Lolm;

    .line 2
    .line 3
    iput-object p2, p0, Laua;->b:Lonn;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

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
.method public final onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V
    .locals 1

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "networkCapabilities"

    .line 7
    .line 8
    invoke-static {p2, p1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Laua;->a:Lolm;

    .line 12
    .line 13
    invoke-static {p1}, Lokl;->o(Lolm;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lapt;->b()V

    .line 17
    .line 18
    .line 19
    sget-wide p1, Laul;->a:J

    .line 20
    .line 21
    iget-object p0, p0, Laua;->b:Lonn;

    .line 22
    .line 23
    sget-object p1, Latw;->a:Latw;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lone;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final onLost(Landroid/net/Network;)V
    .locals 2

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Laua;->a:Lolm;

    .line 7
    .line 8
    invoke-static {p1}, Lokl;->o(Lolm;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lapt;->b()V

    .line 12
    .line 13
    .line 14
    sget-wide v0, Laul;->a:J

    .line 15
    .line 16
    new-instance p1, Latx;

    .line 17
    .line 18
    const/4 v0, 0x7

    .line 19
    invoke-direct {p1, v0}, Latx;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Laua;->b:Lonn;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lone;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-void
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
